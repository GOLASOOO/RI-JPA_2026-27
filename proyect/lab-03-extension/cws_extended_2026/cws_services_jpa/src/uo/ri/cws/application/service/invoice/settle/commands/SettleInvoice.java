package uo.ri.cws.application.service.invoice.settle.commands;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.InvoiceRepository;
import uo.ri.cws.application.repository.PaymentMeanRepository;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Invoice;
import uo.ri.cws.domain.PaymentMean;
import uo.ri.cws.domain.types.Money;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class SettleInvoice implements Command<Void> {

	private String invoiceId;
	private Map<String, BigDecimal> charges;

	private InvoiceRepository invoiceRepo = Factories.repository.forInvoice();
	private PaymentMeanRepository paymentMeanRepo = Factories.repository.forPaymentMean();

	public SettleInvoice(String invoiceId, Map<String, BigDecimal> charges) {
		ArgumentChecks.isNotNull(invoiceId, "The invoice id cannot be null");
		ArgumentChecks.isNotNull(charges, "The charges map cannot be null");
		ArgumentChecks.isFalse(charges.isEmpty(), "The charges map cannot be empty");
		ArgumentChecks.isFalse(charges.keySet().stream().anyMatch(Objects::isNull),
				"A payment mean id cannot be null");
		ArgumentChecks.isFalse(charges.values().stream().anyMatch(Objects::isNull),
				"A charge amount cannot be null");

		this.invoiceId = invoiceId;
		this.charges = charges;
	}

	@Override
	public Void execute() throws BusinessException {
		Optional<Invoice> oInvoice = invoiceRepo.findById(invoiceId);
		BusinessChecks.exists(oInvoice, "There is no invoice for the given id");
		Invoice invoice = oInvoice.get();

		Map<PaymentMean, Money> requestedCharges = new HashMap<>();
		for (Map.Entry<String, BigDecimal> entry : charges.entrySet()) {
			Optional<PaymentMean> oPaymentMean = paymentMeanRepo.findById(entry.getKey());
			BusinessChecks.exists(oPaymentMean, "There is no payment mean for the given id");
			requestedCharges.put(oPaymentMean.get(), Money.of(entry.getValue()));
		}

		try {
			invoice.settle(requestedCharges);
		} catch (IllegalStateException ex) {
			throw new BusinessException(ex.getMessage());
		}

		return null;
	}

}
