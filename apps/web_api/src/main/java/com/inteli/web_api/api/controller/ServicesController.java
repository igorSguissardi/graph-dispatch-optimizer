package com.inteli.web_api.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServicesController {
    @GetMapping("/bestAllocations")
    public String getBestServiceAllocations() {
        return "[[0, 1], [2, 3], [3, 4]]";
    }
}
