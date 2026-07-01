package com.example.exam.controller;

import com.example.exam.clientsResponse.ResponseError;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import com.example.exam.service.ServiceExam;
import com.example.exam.request.ExamRequestPet;
import com.example.exam.response.ExamResponse;
import com.example.exam.response.ExamResponsePet;

import jakarta.websocket.server.PathParam;

@RestController


@RequestMapping("/api/")
public class ExamController {

	@Autowired
	private ServiceExam service;

	@GetMapping("pet/{petId}")

	public ResponseEntity<ExamResponse> api(@PathVariable(value = "petId") Integer petId) throws ResponseError {

		System.out.println("PetId recibido: " + petId);
		ResponseEntity<ExamResponse> response = (ResponseEntity<ExamResponse>) service.api(petId);
		return response;

	}

	@PostMapping("pet/")

	public ResponseEntity<ExamResponsePet> pet(@RequestBody ExamRequestPet requestPet) {

		ExamResponsePet response = service.pet(requestPet);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
