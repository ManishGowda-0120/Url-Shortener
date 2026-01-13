package com.example.urlshortener.controller;

import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    // POST - create short URL
    @PostMapping("/api/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody Map<String, String> request) {
        String originalUrl = request.get("url");
        if (originalUrl == null || originalUrl.isEmpty()) {
            return ResponseEntity.badRequest().body("URL is required");
        }
        UrlMapping url = service.shortenUrl(originalUrl);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("http://localhost:9090/" + url.getShortCode());
    }

    // GET - redirect to original URL
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {
        UrlMapping url = service.getOriginalUrl(shortCode);
        if (url == null || url.getOriginalUrl() == null || url.getOriginalUrl().isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        // 302 redirect to original URL
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url.getOriginalUrl()))
                .build();
    }

    // GET - analytics
    @GetMapping("/api/analytics/{shortCode}")
    public ResponseEntity<UrlMapping> analytics(@PathVariable String shortCode) {
        UrlMapping url = service.getOriginalUrl(shortCode);
        if (url == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(url);
    }
}
