package uo.ri.cws.application.service.client.crud.commands;

import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.service.client.ClientCrudService.ClientDto;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.types.Address;
import uo.ri.cws.domain.types.Email;
import uo.ri.cws.domain.types.FullName;
import uo.ri.cws.domain.types.Nif;
import uo.ri.cws.domain.types.PhoneNumber;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class UpdateClientCommand implements Command<Void> {

	private ClientDto dto;
	private ClientRepository repo = Factories.repository.forClient();

	public UpdateClientCommand(ClientDto dto) {
		ArgumentChecks.isNotNull(dto, "The client dto is null");
		ArgumentChecks.isNotBlank(dto.id, "The client id is empty");
		ArgumentChecks.isNotBlank(dto.nif, "The client nif is empty");
		ArgumentChecks.isNotBlank(dto.name, "The client name is empty");
		ArgumentChecks.isNotBlank(dto.surname, "The client surname is empty");
		ArgumentChecks.isNotBlank(dto.addressStreet, "The client address street is empty");
		ArgumentChecks.isNotBlank(dto.addressCity, "The client address city is empty");
		ArgumentChecks.isNotBlank(dto.addressCountry, "The client address country is empty");
		ArgumentChecks.isNotBlank(dto.addressZipcode, "The client address zipcode is empty");
		ArgumentChecks.isNotBlank(dto.phone, "The client phone is empty");
		ArgumentChecks.isNotBlank(dto.email, "The client email is empty");

		this.dto = dto;
	}

	@Override
	public Void execute() throws BusinessException {
		Optional<Client> oClient = repo.findById(dto.id);
		BusinessChecks.exists(oClient, "The client does not exist");
		Client client = oClient.get();

		BusinessChecks.isTrue(dto.version == client.getVersion(),
				"The client has been modified by another transaction");

		Nif newNif = new Nif(dto.nif);
		if (!client.getNif().equals(newNif)) {
			BusinessChecks.doesNotExist(repo.findByNif(newNif), "There is another client with the same nif");
		}

		client.setNif(newNif);
		client.setFullName(new FullName(dto.name, dto.surname));
		client.setEmail(new Email(dto.email));
		client.setPhone(new PhoneNumber(dto.phone));
		client.setAddress(new Address(dto.addressStreet, dto.addressCity, dto.addressCountry, dto.addressZipcode));
		client.updatedNow();

		return null;
	}

}
