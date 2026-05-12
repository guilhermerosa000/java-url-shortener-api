package com.guilherme.url_shortener.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url, Long> {

    Optional<Url> findByUrlCurta(String urlCurta);
}
