package com.code.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.code.model.CodeRequest;
import com.code.service.CodeExecutionService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class CodeController {

    private final CodeExecutionService service;

    public CodeController(CodeExecutionService service) {
        this.service = service;
    }

    @PostMapping("/run")
    public String runCode(@RequestBody CodeRequest request) {
        return service.execute(request.getCode());
    }
    
    @PostMapping("/hint")
    public String getHint(@RequestBody CodeRequest request) {
        return service.getHint(request.getCode());
    }
}