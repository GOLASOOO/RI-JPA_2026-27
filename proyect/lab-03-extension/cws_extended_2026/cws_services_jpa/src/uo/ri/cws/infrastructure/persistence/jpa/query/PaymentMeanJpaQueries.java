package uo.ri.cws.infrastructure.persistence.jpa.query;

import java.math.BigDecimal;
import java.util.List;

import uo.ri.cws.application.query.PaymentMeanQueries;
import uo.ri.cws.application.service.paymentmean.VoucherGenerationService.VoucherSummaryDto;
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
		return Jpa.getManager()
			.createNamedQuery("PaymentMean.getSummary", Object[].class)
			.getResultList()
			.stream()
			.map(this::toSummary)
			.toList();
	}

	private VoucherSummaryDto toSummary(Object[] row) {
		String nif = (String) row[0];
		String name = (String) row[1];
		String surname = (String) row[2];
		long issuedQty = (Long) row[3];
		BigDecimal available = (BigDecimal) row[4];
		BigDecimal consumed = (BigDecimal) row[5];

		return new VoucherSummaryDto(nif, name, surname, issuedQty, available.add(consumed), available, consumed);
	}

}
