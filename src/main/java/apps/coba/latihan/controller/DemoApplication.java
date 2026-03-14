package apps.coba.latihan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoApplication {
    @GetMapping("/")
    public String hello() {
      return String.format("Hello file ini ada di folder src/main/java/apps/coba/latihan/controller");
    }
}
