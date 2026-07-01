package com.example.exam.service;

import com.example.exam.clientsResponse.ResponseError;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.exam.clients.Clients;
import com.example.exam.clientsResponse.ResponseClients;
import com.example.exam.clientsResponse.ResponseClientsPet;
import com.example.exam.request.ExamRequestPet;
import com.example.exam.response.ExamResponse;
import com.example.exam.response.ExamResponsePet;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@org.springframework.stereotype.Service
public class ServiceExam implements IServiceExam {
	private static final Logger log = LoggerFactory.getLogger(Clients.class);

	@Override
	public ResponseEntity<?> api(Integer petId) throws ResponseError {

		Clients clients = new Clients();

		try {
			ResponseClients responseClients = clients.petStore(petId);

			ExamResponse response2 = new ExamResponse();
			response2.setId(responseClients.getId());
			response2.setName(responseClients.getName());
			response2.setStatus(responseClients.getStatus());

			return ResponseEntity.ok(response2);

		} catch (ResponseError e) {
			Map<String, Object> errorBody = new HashMap<>();
			errorBody.put("codigoError", e.getCodigoError());
			errorBody.put("notificacionError", e.getNotificacionError());
			errorBody.put("tiempo", e.getTiempo());

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorBody);
		}
	}

	@Override
	public ExamResponsePet pet(ExamRequestPet requestPet) {
		ExamResponsePet responsePet = new ExamResponsePet();
		ResponseClientsPet responseClientsPet = new ResponseClientsPet();
		Clients clients = new Clients();

		responseClientsPet = clients.pet(requestPet);
		responsePet.setTransactionId(UUID.randomUUID().toString());

		responsePet.setDateCreated(OffsetDateTime.now().toString());
		responsePet.setStatus(responseClientsPet.getStatus());
		responsePet.setName(responseClientsPet.getName());
		return responsePet;
	}

}
