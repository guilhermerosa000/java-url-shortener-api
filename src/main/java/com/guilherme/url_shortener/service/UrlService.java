package com.guilherme.url_shortener.service;
import com.guilherme.url_shortener.model.Url;

import com.guilherme.url_shortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

import java.util.Optional;
import java.util.Random;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    private String gerarCodigo() {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder codigo = new StringBuilder();
        Random random = new Random();
        for(int i = 0; i < 6; i++) {
            codigo.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }
        return codigo.toString();
    }

    public Url encurtarUrl(String urlOriginal) {
        String codigo = gerarCodigo();
        Url url = new Url(urlOriginal, codigo);
        return repository.save(url);
    }

    public Optional<Url> buscarPorCodigo(String codigo) {
        return repository.findByUrlCurta(codigo);
    }
}
