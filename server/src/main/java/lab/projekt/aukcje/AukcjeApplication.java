package lab.projekt.aukcje;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class AukcjeApplication {

	public static void main(String[] args) {
		SpringApplication.run(AukcjeApplication.class, args);
	}

	@GetMapping("/getUserName")
	public Map<String, String> get() {
		HashMap<String, String> map = new HashMap<>();
        map.put("UserName","Adam Małysz");

		return map;
	}

}