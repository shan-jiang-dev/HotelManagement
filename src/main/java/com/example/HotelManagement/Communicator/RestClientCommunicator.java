package com.example.HotelManagement.Communicator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class RestClientCommunicator {

	
	private final RestClient restClient;
	
	public RestClientCommunicator() {
		this.restClient = RestClient.create(); // create a HTTP Client, so hotel service can send HTTP Request to Rating Service
	}
	
	public Float getActualHotelRating(Long hotelId) {
		
		String url = "http://localhost:8084/rating/getratingbyhotelid/" + hotelId;
		ResponseEntity<Float> hotelRating = restClient.get().uri(url).retrieve().toEntity(Float.class);
		
		return hotelRating.getBody();
		
	}
	
	
}
