package com.example.consumingwebservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

import com.example.consumingwebservice.wsdl.IdCountryRequest;
import com.example.consumingwebservice.wsdl.CountryResponse;
import com.example.consumingwebservice.wsdl.PageCountryRequest;
import com.example.consumingwebservice.wsdl.CountriesResponse;

@Component
public class CountryClient extends WebServiceGatewaySupport {

	private static final Logger log = LoggerFactory.getLogger(CountryClient.class);

	@Value("${countries.base-uri:http://localhost:8383}")
	private String baseUri;

	public CountryResponse getCountryById(String id) {
		IdCountryRequest request = new IdCountryRequest();
		request.setId(id);

		log.info("Requesting country with id: {}", id);

		CountryResponse response = (CountryResponse) getWebServiceTemplate()
				.marshalSendAndReceive(baseUri + "/ws", request);

		return response;
	}

	public CountriesResponse getCountries(int page, int size) {
		PageCountryRequest request = new PageCountryRequest();
		request.setPage(page);
		request.setSize(size);

		log.info("Requesting countries page: {}, size: {}", page, size);

		CountriesResponse response = (CountriesResponse) getWebServiceTemplate()
				.marshalSendAndReceive(baseUri + "/ws", request);

		return response;
	}
}