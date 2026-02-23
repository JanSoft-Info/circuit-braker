package br.com.jansoft.circuitbraker.commons.configurations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClient;

import static br.com.jansoft.circuitbraker.commons.Constants.HTTP_CONTENT_TYPE;

@Configuration
public class RestClientConfiguration {
    @Value("${customer.service.url}") private String customerServiceUrl;

    @Bean
    public RestClient customerRestClient() {
        return RestClient.builder()
                .defaultHeader(HttpHeaders.CONTENT_TYPE, HTTP_CONTENT_TYPE)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer token_aqui")
                .baseUrl(customerServiceUrl)
                .build();
    }
}