package com.example.URL_Shortner.repository;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UrlRepository {
    private final Map<String , String> urlStore = new HashMap<>();

    public void saveUrl(String shortcode,String Originalurl){
        urlStore.put(shortcode,Originalurl);
    }
    public String GetUrl(String shortCode){
       return  urlStore.get(shortCode);
    }
    public boolean UrlCheck(String shortcode){
        return urlStore.containsKey(shortcode);
    }
    public Map getAllUrls(){
        return urlStore;
    }
}
