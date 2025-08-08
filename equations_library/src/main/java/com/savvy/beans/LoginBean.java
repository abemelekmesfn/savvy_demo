/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.beans;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import com.savvy.services.UserService;
import com.savvy.entities.Users;
/**
 *
 * @author hp
 */
@Named
@SessionScoped
public class LoginBean implements Serializable {
    private String email;
    private String password;
    private Users loggedInUsers;
    
    @Inject
    private UserService userService;
    
    public String register() {
        Users exist = userService.findByEmail(email);
        if (exist != null)
            return "register?-redirect=faces&error=exists";
        Users newUser=new Users();
        newUser.setEmail(email);
        newUser.setPassword(password);
        userService.save(newUser);
        return "login?faces-redirect=true&error=true";
    }
    
    public String login() {
        Users user = userService.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            loggedInUsers = user;
            return "home?faces-redirect=true";
        }
        return "login?faces-redirect=true&error=true";
    }
    
    public String logout() {
        loggedInUsers = null;
        return "login?faces-redirect=true";
    }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Users getLoggedInUser() { return loggedInUsers; }
 
}
