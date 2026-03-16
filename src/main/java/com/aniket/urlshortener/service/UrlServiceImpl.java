package com.aniket.urlshortener.service;

import com.aniket.urlshortener.dto.UrlRequest;
import com.aniket.urlshortener.dto.UrlResponse;
import com.aniket.urlshortener.model.Url;
import com.aniket.urlshortener.repository.UrlRepository;
import com.aniket.urlshortener.util.ShortCodeGenerator;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;

    public UrlServiceImpl(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    @Override
    public UrlResponse createShortUrl(UrlRequest request) {

        String code = ShortCodeGenerator.generateCode();

        Url url = new Url();
        url.setOriginalUrl(request.getOriginalUrl());
        url.setShortCode(code);
        url.setCreatedAt(LocalDateTime.now());

        urlRepository.save(url);

        return new UrlResponse("http://localhost:8080/" + code);
    }

    @Override
    public String getOriginalUrl(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        url.setClickCount(url.getClickCount()+1);
        urlRepository.save(url);

        return url.getOriginalUrl();
    }

    @Override
    public Long getClickCount(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        return url.getClickCount();
    }
}