package com.guilherme.url_shortener.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "urls")
@Getter
@Setter
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String urlOriginal;

    @Column(nullable = false, unique = false)
    private String urlCurta;

    private LocalDateTime dataCriacao;

    public Url() {
        this.dataCriacao = LocalDateTime.now();
    }

    public Url(String urlOriginal, String urlCurta) {
        this.urlOriginal = urlOriginal;
        this.urlCurta = urlCurta;
        this.dataCriacao = LocalDateTime.now();
    }
}
