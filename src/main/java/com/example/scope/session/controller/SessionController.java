package com.example.scope.session.controller;
import com.example.scope.session.entity.SessionUserEntity;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Scope("session")
public class SessionController {

    @Autowired
    SessionUserEntity sessionUserEntity;

    SessionController() {
        System.out.println("Session Controller has been initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("post construct, Session controller hash : "+ this.hashCode() +" Session user hash: "+sessionUserEntity.hashCode());
    }

    @GetMapping("/session-fetch")
    public ResponseEntity<String> fetchData() {
        System.out.println("received request for session scope");
        return ResponseEntity.ok("Data Fetched Successfully");
    }

    @GetMapping("/session-logout")
    public ResponseEntity<String> logout(HttpServletRequest httpServletRequest) {
          System.out.println("Ending session ");
          HttpSession session = httpServletRequest.getSession();
          session.invalidate();
          return ResponseEntity.ok("Session has been ended");
    }
}
