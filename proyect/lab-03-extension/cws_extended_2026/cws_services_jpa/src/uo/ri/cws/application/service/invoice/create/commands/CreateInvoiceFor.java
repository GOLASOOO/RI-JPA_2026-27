package uo.ri.cws.application.service.invoice.create.commands;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.InvoiceRepository;
import uo.ri.cws.application.repository.WorkOrderRepository;
import uo.ri.cws.application.service.invoice.InvoicingService.InvoiceDto;
import uo.ri.cws.application.service.invoice.create.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Invoice;
import uo.ri.cws.domain.WorkOrder;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class CreateInvoiceFor implements Command<InvoiceDto>{

	private List<String> workOrderIds;

	private WorkOrderRepository workOrderRepo = Factories.repository.forWorkOrder();
	private InvoiceRepository invoiceRepo = Factories.repository.forInvoice();

	public CreateInvoiceFor(List<String> workOrderIds) {
		ArgumentChecks.isNotNull( workOrderIds );
		ArgumentChecks.isFalse( workOrderIds.isEmpty() );
		ArgumentChecks.isFalse(workOrderIds.stream().anyMatch(i -> i == null));

		this.workOrderIds = workOrderIds;
	}

	@Override
	public InvoiceDto execute() throws BusinessException {
		List<WorkOrder> found = workOrderRepo.findByIds(workOrderIds);
		Map<String, WorkOrder> byId = new HashMap<>();
		for (WorkOrder workOrder : found) {
			byId.put(workOrder.getId(), workOrder);
		}

		List<WorkOrder> workOrders = new ArrayList<>();
		for (String workOrderId : workOrderIds) {
			BusinessChecks.isTrue(byId.containsKey(workOrderId), "There is no work order for the given id");
			workOrders.add(byId.get(workOrderId));
		}

		Long number = Factories.query.forInvoice().getNextInvoiceNumber();

		Invoice invoice;
		try {
			invoice = new Invoice(number, workOrders);
		} catch (IllegalStateException ex) {
			throw new BusinessException(ex.getMessage());
		}

		invoiceRepo.add(invoice);

		return DtoAssembler.toDto(invoice);
	}

}
