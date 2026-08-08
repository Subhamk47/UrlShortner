package org.test.repository;

import org.test.exception.UserAlredyExistException;
import org.test.model.User;

import java.util.HashSet;
import java.util.Set;

public class UserRepository {
    private final Set<User> allUser;
    private int nextIndex;
    public UserRepository(){
        allUser = new HashSet<>();
        nextIndex = 1;
    }


    public int add(User user) throws UserAlredyExistException {
        if(allUser.contains(user)){
            throw new UserAlredyExistException();
        }
        user.setUserId(nextIndex);
        allUser.add(user);
        nextIndex++;
        return user.getUserId();
    }
}
