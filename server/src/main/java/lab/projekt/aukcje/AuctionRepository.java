package lab.projekt.aukcje;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface AuctionRepository extends JpaRepository<Auction, Long> {

    // 1. Przeglądanie i filtrowanie (wszystkie parametry opcjonalne)
    @Query("""
        SELECT a FROM Auction a
        WHERE (:categoryId IS NULL OR a.category.id = :categoryId)
          AND (:minPrice IS NULL OR a.currentPrice >= :minPrice)
          AND (:maxPrice IS NULL OR a.currentPrice <= :maxPrice)
          AND (:status IS NULL OR a.status = :status)
        ORDER BY a.createdAt DESC
    """)
    List<Auction> filterAuctions(
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("status") AuctionStatus status
    );

    // 2. Panel użytkownika: moje aukcje i moje wygrane
    List<Auction> findBySellerUsernameOrderByCreatedAtDesc(String username);
    List<Auction> findByWinnerUsernameOrderByEndTimeDesc(String username);

    // 3. Do automatycznego zamykania wygasłych aukcji (@Scheduled)
    List<Auction> findByStatusAndEndTimeBefore(AuctionStatus status, LocalDateTime now);

    // 4. Raport admina #1: liczba i wartość zakończonych aukcji wg kategorii
    @Query("""
        SELECT new lab.projekt.aukcje.CategoryReportDto(
            a.category.name,
            COUNT(a),
            COALESCE(SUM(a.currentPrice), 0)
        )
        FROM Auction a
        WHERE a.status = lab.projekt.aukcje.AuctionStatus.CLOSED
        GROUP BY a.category.name
        ORDER BY SUM(a.currentPrice) DESC
    """)
    List<CategoryReportDto> getClosedAuctionsReportByCategory();

    // 5. Raport admina #2: 5 najdroższych zakończonych aukcji
    List<Auction> findTop5ByStatusOrderByCurrentPriceDesc(AuctionStatus status);
}