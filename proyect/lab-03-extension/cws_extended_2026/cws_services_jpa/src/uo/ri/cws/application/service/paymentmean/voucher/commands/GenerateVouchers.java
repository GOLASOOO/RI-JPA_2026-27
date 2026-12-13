package uo.ri.cws.application.service.paymentmean.voucher.commands;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.repository.InvoiceRepository;
import uo.ri.cws.application.repository.PaymentMeanRepository;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Associations;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.Invoice;
import uo.ri.cws.domain.Voucher;
import uo.ri.cws.domain.WorkOrder;
import uo.ri.cws.domain.types.Money;
import uo.ri.cws.domain.types.VoucherCode;

public class GenerateVouchers implements Command<int[]> {

	private static final Money VOUCHER_FOR_WORKORDERS = Money.of("20.00");
	private static final Money VOUCHER_FOR_RECOMMENDATIONS = Money.of("25.00");
	private static final Money VOUCHER_FOR_INVOICE = Money.of("30.00");
	private static final Money INVOICE_THRESHOLD = Money.of("500.00");

	private ClientRepository clientRepo = Factories.repository.forClient();
	private InvoiceRepository invoiceRepo = Factories.repository.forInvoice();
	private PaymentMeanRepository paymentMeanRepo = Factories.repository.forPaymentMean();

	private static final int MINIMUM_WORK_ORDERS = 3;
	private static final int MINIMUM_RECOMMENDATIONS = 3;

	@Override
	public int[] execute() {
		int workOrderVouchers = 0;
		int recommendationVouchers = 0;
		int invoiceVouchers = 0;

		for (Client client : clientRepo.findWithWorkOrdersUnusedForVoucher(MINIMUM_WORK_ORDERS)) {
			while (client.getWorkOrdersAvailableForVoucher20().size() >= MINIMUM_WORK_ORDERS) {
				client.markThreeWorkOrdersAsUsedForVoucher20();
				createVoucherFor(client, "Por tres órdenes de trabajo", VOUCHER_FOR_WORKORDERS);
				workOrderVouchers++;
			}
		}

		for (Client client : clientRepo.findWithRecommendationsUnusedForVoucher(MINIMUM_RECOMMENDATIONS)) {
			while (client.isEligibleForVoucher25()) {
				client.markThreeRecommendationsAsUsedForVoucher25();
				createVoucherFor(client, "Por recomendación", VOUCHER_FOR_RECOMMENDATIONS);
				recommendationVouchers++;
			}
		}

		for (Invoice invoice : invoiceRepo.findOverAmountUnusedForVoucher(INVOICE_THRESHOLD)) {
			if (invoice.canGenerateVoucher30()) {
				invoice.markAsUsedForVoucher();
				createVoucherFor(clientOf(invoice), "Por factura de más de 500", VOUCHER_FOR_INVOICE);
				invoiceVouchers++;
			}
		}

		return new int[] { workOrderVouchers, recommendationVouchers, invoiceVouchers };
	}

	private void createVoucherFor(Client client, String description, Money amount) {
		Voucher voucher = new Voucher(VoucherCode.generate(), description, amount);
		Associations.Holds.link(client, voucher);
		paymentMeanRepo.add(voucher);
	}

	private Client clientOf(Invoice invoice) {
		WorkOrder anyWorkOrder = invoice.getWorkOrders().iterator().next();
		return anyWorkOrder.getVehicle().getClient();
	}

}
