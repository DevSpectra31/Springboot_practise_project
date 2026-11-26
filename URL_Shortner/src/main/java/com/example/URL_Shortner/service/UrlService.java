package com.example.URL_Shortner.service;

import com.example.URL_Shortner.repository.UrlRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

@Service
public class UrlService {
    private final UrlRepository urlRepository;
    public UrlService(UrlRepository urlRepository){
        this.urlRepository=urlRepository;
    }
    public String Savetheurl(String orginalUrl){
        String fullHash = DigestUtils.md5DigestAsHex(orginalUrl.getBytes());

        String shortcode = fullHash.substring(0,7);
        if(!urlRepository.UrlCheck(shortcode)){
            urlRepository.saveUrl(shortcode,orginalUrl);
        }
        return shortcode;
    }
    public String GetUrl(String shortcode){
        return urlRepository.GetUrl(shortcode);
    }
}
