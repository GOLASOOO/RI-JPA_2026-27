package uo.ri.cws.application.service.paymentmean.crud.commands;

import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.query.PaymentMeanQueries;
import uo.ri.cws.application.repository.PaymentMeanRepository;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Cash;
import uo.ri.cws.domain.PaymentMean;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class DeletePaymentMean implements Command<Void> {

	private String paymentMeanId;

	private PaymentMeanRepository paymentMeanRepo = Factories.repository.forPaymentMean();
	private PaymentMeanQueries paymentMeanQueries = Factories.query.forPaymentMean();

	public DeletePaymentMean(String paymentMeanId) {
		ArgumentChecks.isNotBlank(paymentMeanId, "The payment mean id cannot be null or blank");

		this.paymentMeanId = paymentMeanId;
	}

	@Override
	public Void execute() throws BusinessException {
		Optional<PaymentMean> oPaymentMean = paymentMeanRepo.findById(paymentMeanId);
		BusinessChecks.exists(oPaymentMean, "There is no payment mean with such id");

		PaymentMean paymentMean = oPaymentMean.get();
		BusinessChecks.isFalse(paymentMean instanceof Cash, "Cash cannot be removed");
		BusinessChecks.isFalse(paymentMeanQueries.hasCharges(paymentMeanId),
				"Cannot remove a payment mean that has charges");

		paymentMeanRepo.remove(paymentMean);
		return null;
	}

}
