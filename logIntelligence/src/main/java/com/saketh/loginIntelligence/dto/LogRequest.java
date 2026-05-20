package com.saketh.loginIntelligence.dto;

import lombok.Data;

@Data
public class LogRequest {

    private String serviceName;

    private String level;

    private String message;
}