package uo.ri.cws.infrastructure.persistence.jpa.repository;

import java.util.List;
import java.util.Optional;

import uo.ri.cws.application.repository.WorkOrderRepository;
import uo.ri.cws.domain.WorkOrder;
import uo.ri.cws.domain.types.Nif;

public class WorkOrderJpaRepository implements WorkOrderRepository {

	@Override
	public void add(WorkOrder t) {
		// TODO Auto-generated method stub

	}

	@Override
	public void remove(WorkOrder t) {
		// TODO Auto-generated method stub

	}

	@Override
	public Optional<WorkOrder> findById(String id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<WorkOrder> findByIds(List<String> workOrderIds) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<WorkOrder> findNotInvoicedByClientNif(Nif nif) {
		// TODO Auto-generated method stub
		return null;
	}

}
