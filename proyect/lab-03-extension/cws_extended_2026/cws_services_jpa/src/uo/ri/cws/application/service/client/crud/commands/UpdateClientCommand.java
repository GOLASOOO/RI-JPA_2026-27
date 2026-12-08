package uo.ri.cws.application.service.client.crud.commands;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.service.client.ClientCrudService.ClientDto;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.types.Nif;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class UpdateClientCommand implements Command<Void> {

	private ClientDto client;
	private ClientRepository repo = Factories.repository.forClient();
	
	public UpdateClientCommand(ClientDto client) {
		ArgumentChecks.isNotNull(client, "The client dto is null");
		ArgumentChecks.isNotBlank(client.id, "The client id is null");
		ArgumentChecks.isNotBlank(client.nif, "The client nif is empty");
		ArgumentChecks.isNotBlank(client.name, "The client name is empty");
		ArgumentChecks.isNotBlank(client.surname, "The client surname is empty");
		
		this.client = client;
	}

	@Override
	public Void execute() throws BusinessException {
		Nif nif = new Nif(client.nif);
		BusinessChecks.exists(repo.findByNif(nif), "The client does not exist");
		
//		repo.update(client);
		
		return null;
	}

}
