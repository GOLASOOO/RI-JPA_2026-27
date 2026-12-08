package uo.ri.cws.application.service.client.crud;

import java.util.List;
import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.service.client.ClientCrudService;
import uo.ri.cws.application.service.client.crud.commands.AddClientCommand;
import uo.ri.cws.application.service.client.crud.commands.DeleteClientByNifCommand;
import uo.ri.cws.application.service.client.crud.commands.FindAllClientsCommand;
import uo.ri.cws.application.service.client.crud.commands.FindClientByNifCommand;
import uo.ri.cws.application.service.client.crud.commands.FindClientsRecommendedByCommand;
import uo.ri.cws.application.service.client.crud.commands.UpdateClientCommand;
import uo.ri.cws.application.util.command.CommandExecutor;
import uo.ri.util.exception.BusinessException;

public class ClientCrudServiceImpl implements ClientCrudService {

	private CommandExecutor ce = Factories.executor.forExecutor();

	@Override
	public ClientDto addClient(ClientDto client, String recommenderNif) throws BusinessException {
		return ce.execute(new AddClientCommand(client, recommenderNif));
	}

	@Override
	public void deleteClientByNif(String nif) throws BusinessException {
		ce.execute(new DeleteClientByNifCommand(nif));

	}

	@Override
	public void updateClient(ClientDto client) throws BusinessException {
		ce.execute(new UpdateClientCommand(client));
	}

	@Override
	public List<ClientDto> findAllClients() throws BusinessException {
		return ce.execute(new FindAllClientsCommand());
	}

	@Override
	public Optional<ClientDto> findClientByNif(String nif) throws BusinessException {
		return ce.execute(new FindClientByNifCommand(nif));
	}

	@Override
	public List<ClientDto> findClientsRecommendedBy(String recommenderNif) throws BusinessException {
		return ce.execute(new FindClientsRecommendedByCommand(recommenderNif));
	}

}
