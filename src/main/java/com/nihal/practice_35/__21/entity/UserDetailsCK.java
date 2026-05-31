package com.nihal.practice_35.__21.entity;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class UserDetailsCK implements Serializable {

    public String name;
    public String email;

    public UserDetailsCK() {
    }

    public UserDetailsCK(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj) return  true;
        if(!(obj instanceof UserDetailsCK)){
            return false;
        }
        UserDetailsCK userDetailsCK = (UserDetailsCK) obj;
        return  this.name.equals(userDetailsCK.name) && this.email.equals(userDetailsCK.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name,email);
    }
}
