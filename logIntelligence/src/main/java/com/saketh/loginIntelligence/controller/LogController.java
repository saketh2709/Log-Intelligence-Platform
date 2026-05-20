package com.saketh.loginIntelligence.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogController {

    @GetMapping("/logs")
    public String getLogs() {

        return "Protected Logs Accessed Successfully";
    }
}