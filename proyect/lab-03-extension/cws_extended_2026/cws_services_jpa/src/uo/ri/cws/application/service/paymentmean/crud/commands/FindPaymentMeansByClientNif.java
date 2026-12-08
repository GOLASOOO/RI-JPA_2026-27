package uo.ri.cws.application.service.paymentmean.crud.commands;

import java.util.List;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.PaymentMeanRepository;
import uo.ri.cws.application.service.paymentmean.PaymentMeanCrudService.PaymentMeanDto;
import uo.ri.cws.application.service.paymentmean.crud.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.types.Nif;
import uo.ri.util.assertion.ArgumentChecks;

public class FindPaymentMeansByClientNif implements Command<List<PaymentMeanDto>> {

	private Nif nif;
	private PaymentMeanRepository paymentMeanRepo = Factories.repository.forPaymentMean();

	public FindPaymentMeansByClientNif(String nif) {
		ArgumentChecks.isNotBlank(nif, "The nif cannot be null or blank");

		this.nif = new Nif(nif);
	}

	@Override
	public List<PaymentMeanDto> execute() {
		return DtoAssembler.toDtoList(paymentMeanRepo.findPaymentMeansByClientNif(nif));
	}

}
