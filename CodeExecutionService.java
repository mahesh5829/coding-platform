package com.code.service;

import org.springframework.stereotype.Service;

import com.code.compiler.JavaCompilerRunner;

@Service
public class CodeExecutionService {

    public String execute(String code) {
        return JavaCompilerRunner.runCode(code);
    }
    public String getHint(String code) {

        if(code.contains("for")) {
            return "Hint: Check loop condition and boundary carefully.";
        }

        if(code.contains("array")) {
            return "Hint: Make sure you are not going out of bounds.";
        }

        if(code.contains("null")) {
            return "Hint: Add null checks before using object.";
        }

        return "Hint: Break the problem into smaller steps.";
    }
}