/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.session;

import com.savvy.entity.DefaultAccountingConstants;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author Lucy
 */
@Stateless
public class DefaultAccountingConstantsFacade extends AbstractFacade<DefaultAccountingConstants> {

    @PersistenceContext(unitName = "com.equations_library_war_1.0-SNAPSHOTPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public DefaultAccountingConstantsFacade() {
        super(DefaultAccountingConstants.class);
    }
    
}
