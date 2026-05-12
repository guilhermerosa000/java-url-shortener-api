package com.guilherme.url_shortener.controller;

import com.guilherme.url_shortener.model.Url; // DEVE SER ESTE
import com.guilherme.url_shortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/")
public class UrlController {

    @Autowired
    private UrlService service;

    @PostMapping("/encurtar")
    public ResponseEntity<Url> encurtar(@RequestBody String urlOriginal) {
        Url url = service.encurtarUrl(urlOriginal);
       return ResponseEntity.ok(url);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<Object> redirecionar(@PathVariable String codigo) {
        return service.buscarPorCodigo(codigo)
                .map(url -> ResponseEntity.status(HttpStatus.FOUND)
                        .location(URI.create(url.getUrlOriginal()))
                        .build())
                .orElse(ResponseEntity.notFound().build());
    }
}
