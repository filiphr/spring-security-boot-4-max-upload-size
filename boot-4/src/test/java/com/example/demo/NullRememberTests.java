
package com.example.demo;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import static net.javacrumbs.jsonunit.assertj.JsonAssertions.assertThatJson;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
		"application.remember-me=null"
})
@AutoConfigureTestRestTemplate
class NullRememberTests {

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

		assertThat(response.getStatusCode()).as(response.toString()).isEqualTo(HttpStatus.CONTENT_TOO_LARGE);

		assertThatJson(response.getBody())
				.isEqualTo("""
						{
						  message: 'Payload Too Large',
						  exception: 'Maximum upload size exceeded'
						}
						""");

	}

}
