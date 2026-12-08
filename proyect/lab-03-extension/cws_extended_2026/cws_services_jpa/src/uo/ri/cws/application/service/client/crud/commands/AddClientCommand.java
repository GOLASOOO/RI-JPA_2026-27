package uo.ri.cws.application.service.client.crud.commands;

import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.repository.PaymentMeanRepository;
import uo.ri.cws.application.repository.RecommendationRepository;
import uo.ri.cws.application.service.client.ClientCrudService.ClientDto;
import uo.ri.cws.application.service.client.crud.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Cash;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.Recommendation;
import uo.ri.cws.domain.types.Address;
import uo.ri.cws.domain.types.Email;
import uo.ri.cws.domain.types.FullName;
import uo.ri.cws.domain.types.Nif;
import uo.ri.cws.domain.types.PhoneNumber;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class AddClientCommand implements Command<ClientDto> {

	private ClientDto dto;
	private String recommenderNif;

	private ClientRepository clientRepo = Factories.repository.forClient();
	private PaymentMeanRepository paymentMeanRepo = Factories.repository.forPaymentMean();
	private RecommendationRepository recommendationRepo = Factories.repository.forRecommendation();

	public AddClientCommand(ClientDto dto, String recommenderNif) {
		ArgumentChecks.isNotNull(dto, "The client dto is null");
		ArgumentChecks.isNotBlank(dto.nif, "The client nif is empty");
		ArgumentChecks.isNotBlank(dto.name, "The client name is empty");
		ArgumentChecks.isNotBlank(dto.surname, "The client surname is empty");
		ArgumentChecks.isNotBlank(dto.addressStreet, "The client address street is empty");
		ArgumentChecks.isNotBlank(dto.addressCity, "The client address city is empty");
		ArgumentChecks.isNotBlank(dto.addressCountry, "The client address country is empty");
		ArgumentChecks.isNotBlank(dto.addressZipcode, "The client address zipcode is empty");
		ArgumentChecks.isNotBlank(dto.phone, "The client phone is empty");
		ArgumentChecks.isNotBlank(dto.email, "The client email is empty");
		ArgumentChecks.isTrue(recommenderNif == null || !recommenderNif.isBlank(),
				"The recommender nif cannot be blank");

		this.dto = dto;
		this.recommenderNif = recommenderNif;
	}

	@Override
	public ClientDto execute() throws BusinessException {
		Nif nif = new Nif(dto.nif);
		BusinessChecks.doesNotExist(clientRepo.findByNif(nif), "There is another client with the same nif");

		FullName name = new FullName(dto.name, dto.surname);
		Email email = new Email(dto.email);
		PhoneNumber phone = new PhoneNumber(dto.phone);
		Address address = new Address(dto.addressStreet, dto.addressCity, dto.addressCountry, dto.addressZipcode);

		Client client = new Client(nif, name, email, phone, address);
		clientRepo.add(client);

		Cash cash = new Cash(client);
		paymentMeanRepo.add(cash);

		if (recommenderNif != null) {
			Nif recommenderNifValue = new Nif(recommenderNif);
			BusinessChecks.isFalse(recommenderNifValue.equals(nif), "A client cannot recommend itself");

			Optional<Client> oRecommender = clientRepo.findByNif(recommenderNifValue);
			BusinessChecks.exists(oRecommender, "There is no client with the recommender nif");

			Recommendation recommendation = new Recommendation(oRecommender.get(), client);
			recommendationRepo.add(recommendation);
		}

		return DtoAssembler.toDto(client);
	}

}
