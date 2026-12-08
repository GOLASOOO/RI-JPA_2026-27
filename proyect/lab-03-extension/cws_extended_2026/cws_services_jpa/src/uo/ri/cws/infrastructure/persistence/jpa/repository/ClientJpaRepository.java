package uo.ri.cws.infrastructure.persistence.jpa.repository;

import java.util.List;
import java.util.Optional;

import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.types.Nif;

public class ClientJpaRepository implements ClientRepository {

	@Override
	public void add(Client t) {
		// TODO Auto-generated method stub

	}

	@Override
	public void remove(Client t) {
		// TODO Auto-generated method stub

	}

	@Override
	public Optional<Client> findById(String id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Client> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Client> findByNif(Nif nif) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Client> findRecommendedBy(Nif recommenderNif) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Client> findWithWorkOrdersUnusedForVoucher(int minimumWorkOrders) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Client> findWithRecommendationsUnusedForVoucher(int minimumRecommendations) {
		// TODO Auto-generated method stub
		return null;
	}

}
