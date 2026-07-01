package com.example.exam.clients;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

import com.example.exam.clientsResponse.ResponseError;
import com.example.exam.util.IdNoEncontradoException;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.exam.clientsResponse.ResponseClients;
import com.example.exam.clientsResponse.ResponseClientsPet;
import com.example.exam.request.ExamRequestPet;
import com.example.exam.util.Constantes;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Clients {
	//https://petstore.swagger.io/v2/pet/

	private final RestTemplate restTemplate = new RestTemplate();
	private static final Logger log = LoggerFactory.getLogger(Clients.class);

	public ResponseClients petStore(Integer petId) throws ResponseError {  // devuelve ResponseClients directo

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Collections.singletonList(MediaType.ALL));

		HttpEntity<Map<String, Object>> request = new HttpEntity<>(headers);

		try {
			ResponseEntity<ResponseClients> response = restTemplate.exchange(
					Constantes.api + petId, HttpMethod.GET, request,
					ResponseClients.class
			);

			log.info("id: " + response.getBody().getId()
					+ " name: " + response.getBody().getName()
					+ " status: " + response.getBody().getStatus());

			return response.getBody();   // devuelve solo el body

		} catch (HttpClientErrorException.NotFound e) {
			LocalTime ahora = LocalTime.now();
			DateTimeFormatter formateador = DateTimeFormatter.ofPattern("HH:mm:ss");
		String horaFormateada = ahora.format(formateador);


			throw new ResponseError(HttpStatus.NOT_FOUND, "id no encontrado", horaFormateada);
		}
	}







	///segndo 
	public ResponseClientsPet pet (ExamRequestPet request) {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(Collections.singletonList(MediaType.ALL));
		HttpEntity<ExamRequestPet> request2 = new HttpEntity<>(request, headers);
		try {
			ResponseEntity<ResponseClientsPet> response = restTemplate.exchange(
					Constantes.apiPet, HttpMethod.POST, request2,
					ResponseClientsPet.class);
			log.info( " "+"name: "+response.getBody().getName()+"status: "+response.getBody().getStatus());
			return response.getBody();

		} catch (RestClientException e) {
			
			return null;
		}
	}
	
}