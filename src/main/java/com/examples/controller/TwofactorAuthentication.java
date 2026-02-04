package com.examples.controller;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@ConfigurationProperties(prefix = "feature.2fa")
public class TwofactorAuthentication {

	private boolean is2fa;
	private String provider;
}
