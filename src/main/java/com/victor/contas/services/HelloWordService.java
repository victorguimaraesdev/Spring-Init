package com.victor.contas.services;

import org.springframework.stereotype.Service;

@Service
public class HelloWordService {
    public String helloWord(String name) {
        return "Hello Word" + name;
    }
}
