package com.eduardoSantiag0.Shorrrt;


import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ShorrtService {

    private final ShorrtRepository repository;

    private final EncoderService encoder;

    private final short CLICKS_TO_CACHE = 3;

    public ShorrtService(ShorrtRepository repository, EncoderService encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

//
//    private boolean isPopular(UrlEntity entity) {
//        return entity.getClickCount() >= CLICKS_TO_CACHE;
//    }

    @CachePut(cacheNames = "urlsCache", key = "#result")
    public String createShortUrl(String longUrl) {

        System.out.println(longUrl);

        Optional<UrlEntity> registereedUrl = repository.findByLongUrl(longUrl);

        if (registereedUrl.isPresent()) {
            registereedUrl.get().incrementClick();
            repository.save(registereedUrl.get());
            return registereedUrl.get().getShortUrl();
        }

        String shortUrl = encoder.encode62(longUrl);
        UrlEntity entity = new UrlEntity(longUrl, shortUrl, Instant.now(), 0L);
        repository.save(entity);

        return shortUrl;
    }


    //    @Cacheable(value = "urlsCache", key = "#shortUrl", condition = "@shorrtService.isPopular(#shortUrl)")
    public String getOriginalUrl(String shortUrl) {

        Optional<UrlEntity> urlOptional = repository.findByShortUrl(shortUrl);

        if (urlOptional.isEmpty()) {
            return null;
        }

        UrlEntity entity = urlOptional.get();

        entity.incrementClick();

        repository.save(entity);

        return urlOptional.get().getLongUrl();

    }


    public Map<String, String> getAll() {

        List<UrlEntity> entities = repository.findAll();
        Map<String, String> map = new HashMap<>();

        for (UrlEntity e : entities) {
            map.put(e.getShortUrl(), e.getLongUrl());
        }

        return map;

    }
}
