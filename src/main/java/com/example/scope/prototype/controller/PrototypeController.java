package com.example.scope.prototype.controller;

import com.example.scope.prototype.entity.Student;
import com.example.scope.singleton.entity.UserEntity;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class PrototypeController {

    @Autowired
    UserEntity user;

    @Autowired
    Student student;

    PrototypeController() {
        System.out.println("prototype Controller has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, prototype controller hash : "+ this.hashCode() +" Student hash: "+student.hashCode() +" user hash: "+user.hashCode());
    }

    @GetMapping("/prototype-fetch")
    public ResponseEntity<String> fetchData() {
        System.out.println("received request");
        return ResponseEntity.ok("Data Fetched Successfully");
    }
}
