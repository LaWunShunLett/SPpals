package com.example.sppals.Model;

public class User {

    private String id;
    private String username;
    private String fullname;
    private String imageurl;
    private String bio;
    private int participation_point; // New field for participation points

    // Constructor with the new field
    public User(String id, String username, String fullname, String imageurl, String bio, int participation_point) {
        this.id = id;
        this.username = username;
        this.fullname = fullname;
        this.imageurl = imageurl;
        this.bio = bio;
        this.participation_point = participation_point;
    }

    // Default constructor
    public User() {
    }

    // Getter and setter methods for all fields
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public int getParticipation_point() {
        return participation_point;
    }

    public void setParticipation_point(int participation_point) {
        this.participation_point = participation_point;
    }
}