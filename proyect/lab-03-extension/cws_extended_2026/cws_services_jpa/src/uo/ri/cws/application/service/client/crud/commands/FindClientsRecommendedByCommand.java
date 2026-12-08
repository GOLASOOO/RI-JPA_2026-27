package uo.ri.cws.application.service.client.crud.commands;

import java.util.List;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.service.client.ClientCrudService.ClientDto;
import uo.ri.cws.application.service.client.crud.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.types.Nif;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessException;

public class FindClientsRecommendedByCommand implements Command<List<ClientDto>> {

	private String recommenderNif;
	private ClientRepository repo = Factories.repository.forClient();
	
	public FindClientsRecommendedByCommand(String recommenderNif) {
		ArgumentChecks.isNotBlank(recommenderNif, "The recommender nif is empty");
		
		this.recommenderNif = recommenderNif;
		
	}

	@Override
	public List<ClientDto> execute() throws BusinessException {
		Nif nif = new Nif(this.recommenderNif);
		
		List<Client> clients = repo.findRecommendedBy(nif);
		
		return DtoAssembler.toClientDtoList(clients);
	}

}
