package com.example.helloworld.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "HelloWorld", description = "HelloWorld API endpoints")
public class HelloWorldController {

    @GetMapping("/")
    @Operation(summary = "Get Hello message", description = "Returns a simple hello world message")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved hello message")
    })
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/api/hello")
    @Operation(summary = "Get Hello API message", description = "Returns a hello world API message")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved hello API message")
    })
    public String helloApi() {
        return "Hello World API";
    }
}
