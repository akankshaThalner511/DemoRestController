package com.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GetMessageController {

    // Root path "/" par ye method message return karega
    @GetMapping("/")
    public String getMessage() {
        return "Good Morning Akanksha";
    }
}
