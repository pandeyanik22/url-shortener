package com.aniket.urlshortener.service;

import com.aniket.urlshortener.dto.UrlRequest;
import com.aniket.urlshortener.dto.UrlResponse;

public interface UrlService {

    UrlResponse createShortUrl(UrlRequest request);

    String getOriginalUrl(String shortCode);

    Long getClickCount(String shortCode);
}