package com.fdmgroup.SpringBootBankApp.service;

import com.fdmgroup.SpringBootBankApp.dto.GeocoderResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class GeocoderService {

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://geocoder.ca")
            .build();

    public String[] getCityAndProvince(String postalCode) {
        String cleanedPostalCode = postalCode.replace(" ", "");

        GeocoderResponse response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/")
                        .queryParam("postal", cleanedPostalCode)
                        .queryParam("json", "1")
                        .build())
                .retrieve()
                .bodyToMono(GeocoderResponse.class)
                .block();

        if (response == null || response.getStandard() == null
                || response.getStandard().getCity() == null
                || response.getStandard().getProv() == null) {
            throw new RuntimeException("Could not fetch city and province from geocoder.ca for postal code: " + postalCode);
        }

        return new String[]{
                response.getStandard().getCity(),
                response.getStandard().getProv()
        };
    }

}
