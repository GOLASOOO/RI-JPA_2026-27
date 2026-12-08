package uo.ri.cws.application.service.paymentmean.voucher.commands;

import java.util.List;

import uo.ri.conf.Factories;
import uo.ri.cws.application.service.paymentmean.VoucherGenerationService.VoucherSummaryDto;
import uo.ri.cws.application.util.command.Command;

public class GetVoucherSummary implements Command<List<VoucherSummaryDto>> {

	@Override
	public List<VoucherSummaryDto> execute() {
		return Factories.query.forPaymentMean().getVouchersSummary();
	}

}
