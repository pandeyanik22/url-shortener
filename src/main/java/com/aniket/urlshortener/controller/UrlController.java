package com.aniket.urlshortener.controller;

import com.aniket.urlshortener.dto.UrlRequest;
import com.aniket.urlshortener.dto.UrlResponse;
import com.aniket.urlshortener.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public UrlResponse shorten(@RequestBody UrlRequest request){
        return urlService.createShortUrl(request);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode){

        String originalUrl = urlService.getOriginalUrl(shortCode);

        return ResponseEntity
                .status(302)
                .location(URI.create(originalUrl))
                .build();
    }

    @GetMapping("/analytics/{shortCode}")
    public Long analytics(@PathVariable String shortCode){
        return urlService.getClickCount(shortCode);
    }
}