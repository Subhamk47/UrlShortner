package org.test.exception;

public class UserAlredyExistException extends Exception{

    public UserAlredyExistException(){
        super("This user is already present in the system");
    }
}
