package uo.ri.cws.application.service.client.crud.commands;

import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.types.Nif;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class DeleteClientByNifCommand implements Command<Void> {

	private String nif;
	private ClientRepository repo = Factories.repository.forClient();
	
	public DeleteClientByNifCommand(String nif) {
		ArgumentChecks.isNotBlank(nif, "The client nif is empty");
		this.nif = nif;
		
	}

	@Override
	public Void execute() throws BusinessException {
		Nif nif = new Nif(this.nif);
		Optional<Client> oc = repo.findByNif(nif);
		BusinessChecks.exists(oc, "The client does not exist");
		
		repo.remove(oc.get());
		
		return null;
	}

}
