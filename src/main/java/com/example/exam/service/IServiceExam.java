package com.example.exam.service;

import com.example.exam.clientsResponse.ResponseError;
import org.springframework.http.ResponseEntity;

import com.example.exam.request.ExamRequestPet;
import com.example.exam.response.ExamResponse;
import com.example.exam.response.ExamResponsePet;

public interface IServiceExam {
public ResponseEntity<?> api(Integer petId ) throws ResponseError;
public ExamResponsePet pet (ExamRequestPet requestPet);
}
