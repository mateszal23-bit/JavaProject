package lab.projekt.aukcje;

import java.math.BigDecimal;

public record CategoryReportDto(
        String categoryName,
        long closedAuctionsCount,
        BigDecimal totalValue
) {}