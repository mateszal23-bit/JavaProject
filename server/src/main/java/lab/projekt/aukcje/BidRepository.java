package lab.projekt.aukcje;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BidRepository extends JpaRepository<Bid, Long> {

    // Historia ofert dla konkretnej aukcji
    List<Bid> findByAuctionIdOrderByAmountDescCreatedAtAsc(Long auctionId);

    // Najwyższa oferta (do wyłonienia zwycięzcy przy zamykaniu aukcji)
    Optional<Bid> findTopByAuctionIdOrderByAmountDescCreatedAtAsc(Long auctionId);

    // Panel użytkownika: moje oferty
    List<Bid> findByBidderUsernameOrderByCreatedAtDesc(String username);
}