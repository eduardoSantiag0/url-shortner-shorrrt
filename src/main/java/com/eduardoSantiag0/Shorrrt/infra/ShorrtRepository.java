package com.eduardoSantiag0.Shorrrt.infra;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ShorrtRepository extends JpaRepository<UrlEntity, Long> {
    boolean existsByLongUrl(String longUrl);

    Optional<UrlEntity> findByLongUrl(String longUrl);

    Optional<UrlEntity>  findByShortUrl(String shortUrl);

    Optional<List<UrlEntity>> findTopByOrderByClickCountDesc();

}
