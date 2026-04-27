package com.app.ecom.Controller;

import com.app.ecom.Activity.Dev;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


    private final Dev dev;

    public HomeController(Dev dev) {
        this.dev = dev;
    }

    @GetMapping("/")
    public String home() {
        return dev.displayLaptop();
    }

    @GetMapping("/desk")
    public String link() {
        return dev.displayDesktop();
    }
}