package com.example.simplehome;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/simplehome"})
    public String home() {
        return "home";
    }
}
