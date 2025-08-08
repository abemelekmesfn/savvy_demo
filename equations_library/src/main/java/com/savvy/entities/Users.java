/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author hp
 */
@Entity
public class Users implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Users)) {
            return false;
        }
        Users other = (Users) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.savvy.entities.users[ id=" + id + " ]";
    }
    
    private String name;
    private String email;
    private String password;
    private String adress;
    
    public String getEmail(){
        return email;
    }
    
    public String getname(){
        return name;
    }
    
    public String getadress(){
        return adress;
    }
    
    public String getPassword(){
        return password;
    }
    
    public void setEmail(String email){
        this.email=email;
    }
    
    public void setPassword(String password){
        this.password=password;
    }
    public enum users_rank {
        ADMIN,
        USERS
    } 
    
    public void setname(String name){
        this.name=name;
    }
    
    public void setadress(String adress){
        this.adress=adress;
    }
    
    @Enumerated(EnumType.STRING)
    private users_rank users_rank;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date created;
}
