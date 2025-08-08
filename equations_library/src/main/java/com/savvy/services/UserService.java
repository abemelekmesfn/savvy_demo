/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.services;

import com.savvy.entities.Users;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.util.List;
import jakarta.ejb.Stateless;


/**
 *
 * @author hp
 */
@Stateless
public class UserService {
    @PersistenceContext
    private EntityManager em;
    
    @Transactional
    public void save(Users user){
        em.persist(user);
    }
    
    public Users findByEmail(String email){
        TypedQuery<Users> query = em.createQuery("SELECT u FROM Users u WHERE u.email = :email", Users.class);
        query.setParameter("email", email);
        
        List<Users> results = query.getResultList();
        return results.isEmpty() ? null : results.get(0);
    }
    
    private String email;
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

}
