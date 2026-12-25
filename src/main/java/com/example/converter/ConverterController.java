package com.example.converter;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api")
public class ConverterController {
    private final ConverterService service;

    public ConverterController(ConverterService service) {
        this.service = service;
    }

    @PostMapping(value = "/convert", produces = "text/plain;charset=UTF-8")
    public String convert(@RequestParam(required = false) MultipartFile file,
                          @RequestParam(required = false) String text,
                          @RequestParam String from,
                          @RequestParam String to) throws Exception {
        if (file != null && !file.isEmpty()) {
            text = new String(file.getBytes(), StandardCharsets.UTF_8);
        }
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Send a file or some text");
        }
        return service.convert(text, from, to);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String error(Exception e) {
        return "Error: " + e.getMessage();
    }
}
