package org.test.controller;

import org.test.model.User;
import org.test.service.UrlShortnerService;
import org.test.validator.UrlValidator;

import java.util.Map;

public class UrlShortnerController {

    private final UrlShortnerService service;
    private final UrlValidator validator;

    public UrlShortnerController(){
        service = new UrlShortnerService();
        validator = new UrlValidator();
    }

    public boolean creteUser(String name, String address, String age){
        User user = new User(name, address , age);
        return service.addUser(user);
    }

    public Map<String, String> getAllUrlWithUrlId(int userId){
         return service.getAllUrlWithUrlId(userId);
    }

    public boolean addUrl(int userId,String urlCode , String longUrl){
        boolean isInvalidUrl  = validator.validate(longUrl);
        if(!isInvalidUrl){
            return  false;
        }
        return service.createUrlMapping(userId , urlCode , longUrl );
    }

    public String getLongUrl(String urlCode){
        return service.getLongUrl(urlCode);
    }
}
