package com.mbb.test.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

  private final ApplicationProperties applicationProperties;

  @Bean
  public RestClient dummyJsonRestClient() {
    return RestClient.builder()
        .baseUrl(applicationProperties.getExternalApi().getIpAddress())
        .build();
  }
}
