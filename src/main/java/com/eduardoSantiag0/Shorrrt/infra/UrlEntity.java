package com.eduardoSantiag0.Shorrrt.infra;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "urls")
public class UrlEntity {

    @Id
    @Column(name = "short_url")
    private String shortUrl;

    @Column(name = "long_url", nullable = false, unique = true)
    private String longUrl;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "click_count", nullable = false)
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
