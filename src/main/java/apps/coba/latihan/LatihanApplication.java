package apps.coba.latihan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class LatihanApplication {

	public static void main(String[] args) {
      SpringApplication.run(LatihanApplication.class, args);
    }
    @GetMapping("/hello1")
    public String hello1() {
      return String.format("Hello");
    }

}
