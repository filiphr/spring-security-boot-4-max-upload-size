package com.example.demo;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Filip Hrisafov
 */
@RestController
public class UploadController {

	protected final Logger logger = LoggerFactory.getLogger(getClass());

	@PostMapping(value = "/upload", produces = MediaType.APPLICATION_JSON_VALUE)
	public Map<String, Object> upload(UploadRequest request) {

		logger.info("Received request to upload media: {}", request.getMedia());
		return Map.of();
	}
}
