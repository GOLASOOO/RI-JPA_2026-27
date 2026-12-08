package uo.ri.cws.application.service.client.crud.commands;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.service.client.ClientCrudService.ClientDto;
import uo.ri.cws.application.service.client.crud.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.types.FullName;
import uo.ri.cws.domain.types.Nif;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class AddClientCommand implements Command<ClientDto> {
	
	private ClientDto dto;
	private String recommenderNif;
	private ClientRepository repo = Factories.repository.forClient();

	public AddClientCommand(ClientDto dto, String recommenderNif) {
		ArgumentChecks.isNotNull(dto, "The client dto is null");
		ArgumentChecks.isNotBlank(dto.nif, "The client nif is empty");
		ArgumentChecks.isNotBlank(dto.name, "The client name is empty");
		ArgumentChecks.isNotBlank(dto.surname, "The client surname is empty");
		
		ArgumentChecks.isNotBlank(recommenderNif, "The recommender nif is empty");

		this.dto = dto;
		this.recommenderNif = recommenderNif;
	}

	@Override
	public ClientDto execute() throws BusinessException {
		Nif nif = new Nif(dto.nif);
		FullName name = new FullName(dto.name, dto.surname);
		Client c = new Client(nif, name);
		
		
		// Check if there is another mechanic with the same nif
		BusinessChecks.doesNotExist(repo.findByNif(nif), "The client does exist");
		
		// PErsist the new mechanic in the mapper (Transient -> Persistent)
//		EntityManagerFactory emf = Persistence.createEntityManagerFactory("carworkshop"); // persistence unit name (carworkshop) can be found inside cws_services_jpa/.../persistence.xml
//		EntityManager mapper = emf.createEntityManager();
//		EntityManager mapper = Jpa.getManager();
////		EntityTransaction tx = mapper.getTransaction();
//		mapper.persist(m);
		
//		tx.commit();
//		mapper.close();
//		emf.close();
		
		repo.add(c);
		return DtoAssembler.toDto(c);
	}

}
