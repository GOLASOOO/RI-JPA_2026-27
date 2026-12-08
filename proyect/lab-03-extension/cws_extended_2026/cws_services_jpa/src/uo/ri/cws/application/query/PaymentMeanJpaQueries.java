package uo.ri.cws.application.query;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import uo.ri.cws.application.service.paymentmean.VoucherGenerationService.VoucherSummaryDto;
import uo.ri.cws.domain.Client;
import uo.ri.cws.domain.Voucher;
import uo.ri.cws.infrastructure.persistence.jpa.util.Jpa;

public class PaymentMeanJpaQueries implements PaymentMeanQueries {

	@Override
	public boolean hasCharges(String paymentMeanId) {
		Long count = Jpa.getManager()
			.createNamedQuery("PaymentMean.countCharges", Long.class)
			.setParameter(1, paymentMeanId)
			.getSingleResult();
		return count > 0;
	}

	@Override
	public List<VoucherSummaryDto> getVouchersSummary() {
		List<Voucher> vouchers = Jpa.getManager()
			.createNamedQuery("Voucher.findAll", Voucher.class)
			.getResultList();

		Map<Client, List<Voucher>> byClient = new LinkedHashMap<>();
		for (Voucher voucher : vouchers) {
			byClient.computeIfAbsent(voucher.getClient(), c -> new ArrayList<>()).add(voucher);
		}

		List<VoucherSummaryDto> summaries = new ArrayList<>();
		for (Map.Entry<Client, List<Voucher>> entry : byClient.entrySet()) {
			Client client = entry.getKey();
			List<Voucher> clientVouchers = entry.getValue();

			BigDecimal available = BigDecimal.ZERO;
			BigDecimal consumed = BigDecimal.ZERO;
			for (Voucher voucher : clientVouchers) {
				available = available.add(voucher.getAvailableAmount().amount());
				consumed = consumed.add(voucher.getAccumulated().amount());
			}

			summaries.add(new VoucherSummaryDto(
					client.getNif().nif(),
					client.getFullName().name(),
					client.getFullName().surname(),
					clientVouchers.size(),
					available.add(consumed),
					available,
					consumed));
		}

		summaries.sort(Comparator.comparing(VoucherSummaryDto::availableAmount).reversed());
		return summaries;
	}

}
