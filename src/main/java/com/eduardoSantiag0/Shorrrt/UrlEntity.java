package com.eduardoSantiag0.Shorrrt;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "short-urls")
public class UrlEntity {

    @Id
    @Column(name = "short-url")
    private String shortUrl;

    @Column(name = "long-url", nullable = false, unique = true)
    private String longUrl;

    @Column(name = "created-at", nullable = false)
    private Instant createdAt;

    @Column(name = "click-count", nullable = false)
    private Long clickCount;


    public UrlEntity(String longUrl, String shortUrl, Instant createdAt, Long clickCount) {
        this.longUrl = longUrl;
        this.shortUrl = shortUrl;
        this.createdAt = createdAt;
        this.clickCount = clickCount;
    }

    public UrlEntity() {
    }

    public void incrementClick() {
        this.clickCount += 1;
    }


    public String getLongUrl() {
        return longUrl;
    }

    public String getShortUrl() {
        return shortUrl;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Long getClickCount() {
        return clickCount;
    }
}
