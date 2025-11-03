package com.eduardoSantiag0.Shorrrt;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/shorrrt")
public class ShorrrtController {


    private final ShorrtService service;

    public ShorrrtController(ShorrtService service) {
        this.service = service;
    }

    @PostMapping("/create-url")
    public ResponseEntity<String> createShortUrl(@RequestBody UrlRequest urlRequest) {

        String shortUrl = service.createShortUrl(urlRequest.longUrl());
        return ResponseEntity.status(HttpStatus.CREATED).body(shortUrl);
    }

    @GetMapping("/{shortUrl}")
    @Cacheable(value = "urlsCache", key = "#shortUrl", condition = "#click")
    public ResponseEntity<Void> getOriginalUrl(@PathVariable String shortUrl) {
        String originalUrl = service.getOriginalUrl(shortUrl);

        if (originalUrl == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.PERMANENT_REDIRECT)
                .location(URI.create(originalUrl))
                .build();
    }

    @GetMapping("/all")
    public ResponseEntity<Map<String, String>> getAllUrls () {
        Map<String, String> result = service.getAll();

        return ResponseEntity.ok(result);

    }

}
