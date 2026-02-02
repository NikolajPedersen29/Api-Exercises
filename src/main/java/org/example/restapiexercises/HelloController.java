package org.example.restapiexercises;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/hello")
public class HelloController {

    @GetMapping
    public Map<String, Object> hello() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello, World");
        response.put("timestamp", LocalDateTime.now());
        return response;
    }

    @GetMapping("/{name}")
    public Map<String, Object> helloName(@PathVariable String name) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Hello " + name);
        response.put("timestamp", LocalDateTime.now());

        return response;
    }

    @GetMapping("/echo")
    public Map<String, Object> echoText(@RequestParam String text) {
        Map<String, Object> response = new HashMap<>();
        response.put("echo", text);
        response.put("timestamp", LocalDateTime.now());
        return response;
    }
}
