package org.test.service;

import org.test.dao.UrlShortnerDAO;
import org.test.exception.UserAlredyExistException;
import org.test.exception.UserNotExistException;
import org.test.model.UrlMapping;
import org.test.model.User;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class UrlShortnerService {

    private UrlShortnerDAO DAO;

    public UrlShortnerService(){
        DAO = new UrlShortnerDAO();
    }

    public boolean addUser(User user) {
        try{
            DAO.addUser(user);
        }catch (UserAlredyExistException ex){
            System.out.println("User Already Exist Exception");
            return false;
        }
        return true;
    }

    public Map<String, String> getAllUrlWithUrlId(int userId) {
        try {
            Map<String, String> res =  DAO.getAllMapping(userId);
            return res;
        }catch (UserNotExistException ex) {
            return new HashMap<>();
        }

    }

    public boolean createUrlMapping(int userId, String urlCode, String longUrl) {
        try {
            UrlMapping mapping = new UrlMapping(urlCode , longUrl, new Date() ,userId);
            return DAO.createMapping(mapping);
        }catch (Exception ex){
            return false;
        }
    }

    public String getLongUrl(String urlCode) {
        return DAO.findByShortUrl(urlCode);
    }
}
