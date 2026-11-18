package com.lucy.cinema_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // tells spring that this class handles web requests
public class HelloController {

    @GetMapping("/hello") // says that when a browser asks fofr /hello, run the method below it and send
                          // back whatever it returns
    public String hello() {
        return "Cinema API is running";
    }
}
