package com.victor.contas.controllers;

import com.victor.contas.domains.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.victor.contas.services.HelloWordService;

@RestController
@RequestMapping("hello-word")
public class HelloWordController {

  @Autowired
  private HelloWordService helloWordService;

  // public HelloWordController(HelloWordService helloWordService) {
  //     this.helloWordService = helloWordService;
  // }
  @GetMapping
    public String helloWord() {
      return helloWordService.helloWord("Victor");
    } 

    @PostMapping("/{id}")
    public String HelloWordPost(@RequestParam(value = "filter", defaultValue = "any") String filter, @PathVariable("id") String id, @RequestBody User body) {
      return "Hello Word" + body.getName() + id + filter;
    }
}
