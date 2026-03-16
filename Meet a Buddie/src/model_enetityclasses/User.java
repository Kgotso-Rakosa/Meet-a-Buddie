/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model_enetityclasses;

import java.time.LocalDateTime;

/**
 * User class represents a platform user.
 *
 * @author KGOTSO
 */
public class User {

    //instance variables
    private int userId;//i used int because on my DB i'll be using automatic increment 
    
    private String username;
    private String email;
    private String password;
    
    //use the enum AccountType for accountType
    private AccountType accountType;
    
    private String profilePictureFilePath;
    private String bio;
    private LocalDateTime dateJoined;

    //default constructor (constructor chaining)
    public User() {
        this("0000","set name.","set email.","set password.",AccountType.PERSONAL,"set profile picture file path.","set bio.",LocalDateTime.now());
        
    }

    //parameterised constructor
    public User(String userId, String username, String email, String password, AccountType accountType, String profilePictureFilePath, String bio, LocalDateTime joinedDated) {
        setUserId(userId);
        setUsername(username);
        setEmail(email);
        setPassword(password);
        setAccountType(accountType);
        setProfilePictureFilePath(profilePictureFilePath);
        setBio(bio);
        setDateJoined(dateJoined);
    }

    //accessor and getters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword(){
        return password;
    }
    
    public void setPassword(String password){
        this.password=password;
    }

    //using enum for accountType
    public enum AccountType{
        PERSONAL,
        BUSINESS
    }
    
    public AccountType getAccountType(){
        return accountType;
    }
    
    public void setAccountType(AccountType accountType){
        this.accountType=accountType;
    } 
    
    public String getProfilePictureFilePath(){
        return profilePictureFilePath;
    }
    
    public void setProfilePictureFilePath(String profilePictureFilePath){
        this.profilePictureFilePath=profilePictureFilePath;
    }
    
    public String getBio(){
        return bio;
    }
    
    public void setBio(String bio){
        this.bio=bio;
    }
    
    public LocalDateTime getDateJoined(){
        return dateJoined;
    }
    
    public void setDateJoined(LocalDateTime dateJoined){
        this.dateJoined=dateJoined;
    }
       
    //toString
    @Override
    public String toString(){
        return "User class { userId" + userId +
                ",username: "+ username +
                ",email: "+ email+
                ", accountType: "+ accountType+
                ", bio: "+ bio +
                ",date joined: "+ dateJoined+
                ", Profile File Path: "+ profilePictureFilePath+
                ", password: "+ password;
    }
    
}
