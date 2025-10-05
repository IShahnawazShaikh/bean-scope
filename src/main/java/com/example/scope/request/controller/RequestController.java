package com.example.scope.request.controller;

import com.example.scope.request.entity.RequestStudent;
import com.example.scope.request.entity.RequestUserEntity;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope("request")
public class RequestController {

    @Autowired
    RequestUserEntity requestUserEntity;

    @Autowired
    RequestStudent requestStudent;

    RequestController() {
        System.out.println("Request Controller has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, Request controller hash : "+ this.hashCode() +" Student hash: "+requestStudent.hashCode() +" user hash: "+requestUserEntity.hashCode());
    }

    @GetMapping("/request-fetch")
    public ResponseEntity<String> fetchData() {
        System.out.println("received request for request scope");
        return ResponseEntity.ok("Data Fetched Successfully");
    }
}
