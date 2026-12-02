package com.example.tasky_assignment;

import android.graphics.Bitmap;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class User {
    private String fullName;
    @PrimaryKey(autoGenerate = true)
    private int userid;
    private String email;
    private String Address;
    private Bitmap photo;

    public User() {
    }

    public User(String fullName, String email, String address, Bitmap  photo) {
        this.fullName = fullName;
        this.email = email;
        this.Address = address;
        this.photo = photo;
    }



    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int id) {
        this.userid = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public Bitmap getPhoto() {
        return photo;
    }

    public void setPhoto(Bitmap photo) {
        this.photo = photo;
    }
}
