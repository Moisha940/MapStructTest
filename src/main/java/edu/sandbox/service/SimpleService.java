package edu.sandbox.service;

import org.springframework.stereotype.Service;

@Service
public class SimpleService {

    public String enrichName(String name) {
        return "Hello from SimpleService " + name;
    }
}
