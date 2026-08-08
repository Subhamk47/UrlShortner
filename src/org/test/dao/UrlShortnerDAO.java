package org.test.dao;

import org.test.exception.UserAlredyExistException;
import org.test.exception.UserNotExistException;
import org.test.model.UrlMapping;
import org.test.model.User;
import org.test.repository.UserMappingRepository;
import org.test.repository.UserRepository;

import java.util.Map;

public class UrlShortnerDAO {

    private UserRepository userRepository;
    private UserMappingRepository userMappingRepository;

    public UrlShortnerDAO(){
        userRepository = new UserRepository();
        userMappingRepository = new UserMappingRepository();
    }

    public int addUser(User user) throws UserAlredyExistException {
        return userRepository.add(user);
    }

    public Map<String, String> getAllMapping(int userId) throws UserNotExistException {
        return   userMappingRepository.getAllMapping(userId);
    }

    public boolean createMapping(UrlMapping mapping) throws Exception {
        userMappingRepository.addMapping(mapping);
        return true;
    }

    public String findByShortUrl(String urlCode) {
        return userMappingRepository.findByShortUrl(urlCode);
    }
}
