package org.test.model;

import java.util.Objects;

public class User {

    private int userId;
    private String name;
    private String address;
    private String age;

    public User( String name, String address, String age) {
        this.name = name;
        this.address = address;
        this.age = age;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return  Objects.equals(name, user.name) && Objects.equals(address, user.address) ;
    }

    @Override
    public int hashCode() {
        return name.hashCode() * 31 + address.hashCode();
    }
}
