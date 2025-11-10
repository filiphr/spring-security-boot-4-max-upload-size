/*
 * Copyright 2025, Flowable Licences AG.
 * This license is based on the software license agreement and terms and conditions in effect between the parties
 * at the time of purchase of the Flowable software product.
 * Your agreement to these terms and conditions is required to install or use the Flowable software product and/or this file.
 * Flowable is a trademark of Flowable AG registered in several countries.
 */
package com.example.demo;

import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

/**
 * @author Filip Hrisafov
 */
@ControllerAdvice
public class ExceptionHandlerAdvice {

	protected final Logger logger = LoggerFactory.getLogger(getClass());

	@ResponseStatus(HttpStatus.PAYLOAD_TOO_LARGE) // 413
	@ExceptionHandler(MaxUploadSizeExceededException.class)
	@ResponseBody
	public Map<String, Object> handleMaxUploadSize(MaxUploadSizeExceededException e, HttpServletRequest request) {
		if (logger.isDebugEnabled()) {
			logger.debug("Payload too large. Message: {}, Request: {} {}", e.getMessage(), request.getMethod(), request.getRequestURI());
		}
		long maxUploadSize = e.getMaxUploadSize();
		return Map.of(
				"message", "Payload Too Large",
				"exception", "Maximum upload size " + (maxUploadSize >= 0 ? "of " + maxUploadSize + " bytes " : "") + "exceeded"
		);
	}

}
