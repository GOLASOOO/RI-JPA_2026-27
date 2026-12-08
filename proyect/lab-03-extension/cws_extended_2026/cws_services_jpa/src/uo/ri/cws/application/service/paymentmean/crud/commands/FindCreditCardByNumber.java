package uo.ri.cws.application.service.paymentmean.crud.commands;

import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.PaymentMeanRepository;
import uo.ri.cws.application.service.paymentmean.PaymentMeanCrudService.CardDto;
import uo.ri.cws.application.service.paymentmean.crud.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.types.CreditCardNumber;
import uo.ri.util.assertion.ArgumentChecks;

public class FindCreditCardByNumber implements Command<Optional<CardDto>> {

	private CreditCardNumber number;
	private PaymentMeanRepository paymentMeanRepo = Factories.repository.forPaymentMean();

	public FindCreditCardByNumber(String number) {
		ArgumentChecks.isNotBlank(number, "The card number cannot be null or blank");

		this.number = new CreditCardNumber(number);
	}

	@Override
	public Optional<CardDto> execute() {
		return paymentMeanRepo.findCreditCardByNumber(number).map(DtoAssembler::toDto);
	}

}
