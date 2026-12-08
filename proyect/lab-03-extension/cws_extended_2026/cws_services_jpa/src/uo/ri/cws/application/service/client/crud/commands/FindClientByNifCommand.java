package uo.ri.cws.application.service.client.crud.commands;

import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.service.client.ClientCrudService.ClientDto;
import uo.ri.cws.application.service.client.crud.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.types.Nif;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class FindClientByNifCommand implements Command<Optional<ClientDto>> {

	private String nif;
	private ClientRepository repo = Factories.repository.forClient();
	
	public FindClientByNifCommand(String nif) {
		ArgumentChecks.isNotBlank(nif, "The client nif is empty");
		
		this.nif = nif;
		
	}

	@Override
	public Optional<ClientDto> execute() throws BusinessException {
		Nif nif = new Nif(this.nif);
		
		Optional<Client> oc = repo.findByNif(nif);
		BusinessChecks.exists(oc, "The client does not exist");
		
		return Optional.of(DtoAssembler.toDto(oc.get()));
	}

}
