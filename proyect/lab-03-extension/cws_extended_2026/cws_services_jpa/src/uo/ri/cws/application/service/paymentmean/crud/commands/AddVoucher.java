package uo.ri.cws.application.service.paymentmean.crud.commands;

import java.util.Optional;

import uo.ri.conf.Factories;
import uo.ri.cws.application.repository.ClientRepository;
import uo.ri.cws.application.repository.PaymentMeanRepository;
import uo.ri.cws.application.service.paymentmean.PaymentMeanCrudService.VoucherDto;
import uo.ri.cws.application.service.paymentmean.crud.DtoAssembler;
import uo.ri.cws.application.util.command.Command;
import uo.ri.cws.domain.Associations;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.Voucher;
import uo.ri.cws.domain.types.Money;
import uo.ri.cws.domain.types.VoucherCode;
import uo.ri.util.assertion.ArgumentChecks;
import uo.ri.util.exception.BusinessChecks;
import uo.ri.util.exception.BusinessException;

public class AddVoucher implements Command<VoucherDto> {

	private VoucherDto dto;

	private ClientRepository clientRepo = Factories.repository.forClient();
	private PaymentMeanRepository paymentMeanRepo = Factories.repository.forPaymentMean();

	public AddVoucher(VoucherDto dto) {
		ArgumentChecks.isNotNull(dto, "The voucher dto cannot be null");
		ArgumentChecks.isNotBlank(dto.clientId, "The client id cannot be null or blank");
		ArgumentChecks.isNotBlank(dto.code, "The voucher code cannot be null or blank");
		ArgumentChecks.isNotBlank(dto.description, "The voucher description cannot be null or blank");
		ArgumentChecks.isNotNull(dto.availableAmount, "The available amount cannot be null");
		ArgumentChecks.isFalse(dto.availableAmount.signum() < 0, "The available amount cannot be negative");

		this.dto = dto;
	}

	@Override
	public VoucherDto execute() throws BusinessException {
		Optional<Client> oClient = clientRepo.findById(dto.clientId);
		BusinessChecks.exists(oClient, "The client does not exist");

		VoucherCode code = new VoucherCode(dto.code);
		BusinessChecks.doesNotExist(paymentMeanRepo.findVoucherByCode(code),
				"There is another voucher with the same code");

		Voucher voucher = new Voucher(code, dto.description, Money.of(dto.availableAmount));
		Associations.Holds.link(oClient.get(), voucher);
		paymentMeanRepo.add(voucher);

		return DtoAssembler.toDto(voucher);
	}

}
