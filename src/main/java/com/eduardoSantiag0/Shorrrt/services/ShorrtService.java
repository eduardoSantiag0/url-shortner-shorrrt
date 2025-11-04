package com.eduardoSantiag0.Shorrrt.services;


import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.eduardoSantiag0.Shorrrt.infra.ShorrtRepository;
import com.eduardoSantiag0.Shorrrt.infra.UrlEntity;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ShorrtService {

    private final ShorrtRepository repository;

    private final EncoderService encoder;

    private final StringRedisTemplate redisStringTemplate;

    private final short CLICKS_TO_CACHE = 3;

    public ShorrtService(ShorrtRepository repository, EncoderService encoder,
            StringRedisTemplate redisStringTemplate) {
        this.repository = repository;
        this.encoder = encoder;
        this.redisStringTemplate = redisStringTemplate;
    }


    private boolean isPopular(UrlEntity entity) {
        return entity.getClickCount() >= CLICKS_TO_CACHE;
    }

    public String createShortUrl(String longUrl) {

        System.out.println(longUrl);

        Optional<UrlEntity> registereedUrl = repository.findByLongUrl(longUrl);

        if (registereedUrl.isPresent()) {
            registereedUrl.get().incrementClick();
            repository.save(registereedUrl.get());
            if (this.isPopular(registereedUrl.get())) {
                redisStringTemplate.opsForValue()
                        .set(registereedUrl.get().getShortUrl(), registereedUrl.get().getLongUrl(), Duration.ofMinutes(30));
            }
            return registereedUrl.get().getShortUrl();
        }

        String shortUrl = encoder.encode62(longUrl);
        UrlEntity entity = new UrlEntity(longUrl, shortUrl, Instant.now(), 0L);
        repository.save(entity);

        return shortUrl;
    }


    public String getOriginalUrl(String shortUrl) {

        String cachedUrl = redisStringTemplate.opsForValue().get(shortUrl);

        if (cachedUrl != null && !cachedUrl.isBlank()) {
            System.out.println("\nCACHE HIT");
            return cachedUrl;
        }


        Optional<UrlEntity> urlOptional = repository.findByShortUrl(shortUrl);
        if (urlOptional.isEmpty()) {
            return null;
        }

        UrlEntity entity = urlOptional.get();
        entity.incrementClick();
        repository.save(entity);

        if (this.isPopular(entity)) {
            redisStringTemplate.opsForValue()
                    .set(entity.getShortUrl(), entity.getLongUrl(), Duration.ofMinutes(30));
        }


        return entity.getLongUrl();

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
