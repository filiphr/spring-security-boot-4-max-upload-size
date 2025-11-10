package com.example.demo;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import static net.javacrumbs.jsonunit.assertj.JsonAssertions.assertThatJson;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DemoApplicationTests {

	@Autowired
	protected TestRestTemplate restTemplate;

	@Test
	void contextLoads() {

		MultiValueMap<String, Object> request = new LinkedMultiValueMap<>();
		request.add("mainContent", "1MB media");
		request.add("media", new ClassPathResource("SamplePNGImage_1mbmb.png"));
		ResponseEntity<JsonNode> response = restTemplate
				.withBasicAuth("admin", "test")
				.postForEntity("/upload", request, JsonNode.class);

		assertThat(response.getStatusCode()).as(response.toString()).isEqualTo(HttpStatus.PAYLOAD_TOO_LARGE);

		assertThatJson(response.getBody())
				.isEqualTo("""
						{
						  message: 'Payload Too Large',
						  exception: 'Maximum upload size exceeded'
						}
						""");

	}

}
