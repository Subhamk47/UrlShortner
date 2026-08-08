package org.test.repository;

import org.test.exception.UserNotExistException;
import org.test.model.UrlMapping;

import java.util.HashMap;
import java.util.Map;

public class UserMappingRepository {

    private Map<String, UrlMapping>  userMapping;
    private int nextIndex;

    public UserMappingRepository(){
        userMapping = new HashMap<>();
        nextIndex = 1;
    }

    public void addMapping(UrlMapping mapping) throws Exception {
        if(userMapping.containsKey(mapping.getUrlCode())){
            throw new Exception("Mapping already exists");
        }
        mapping.setMappingId(nextIndex);
        userMapping.put(mapping.getUrlCode() , mapping);
        nextIndex++;
    }

    public Map<String, String> getAllMapping(int userId) throws UserNotExistException {
        Map<String, String> result = new HashMap<>();
        for(String key : userMapping.keySet()){
            if(userMapping.get(key).getUserId() == userId){
                result.put(userMapping.get(key).getUrlCode(), userMapping.get(key).getLongUrl() );
            }
        }
        if(result.isEmpty()) throw new UserNotExistException();
        return result;
    }

    public String findByShortUrl(String urlCode) {
        if(!userMapping.containsKey(urlCode)){
            return "";
        }
        return userMapping.get(urlCode).getLongUrl();
    }
}
