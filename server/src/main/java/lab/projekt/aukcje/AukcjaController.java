package lab.projekt.aukcje;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/aukcje")
public class AukcjaController {

    private final AukcjaRepository aukcjaRepository;

    public AukcjaController(AukcjaRepository aukcjaRepository) {
        this.aukcjaRepository = aukcjaRepository;
    }

    @GetMapping
    public ResponseEntity<List<Aukcja>> getAukcje() {
        if (SecurityUtils.isInRole("Admin")) {
            return ResponseEntity.ok(aukcjaRepository.findAll());
        }

        String username = SecurityUtils.getUsername();
        return ResponseEntity.ok(aukcjaRepository.findByOwnerUsername(username));
    }
}