package org.test.exception;

public class UserNotExistException extends  Exception{
    public UserNotExistException(){
        super("This User not exist in System");
    }
}
