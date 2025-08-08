/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.session;

import com.savvy.entity.GeneralAuditLog;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

/**
 *
 * @author Lucy
 */
@Stateless
public class GeneralAuditLogFacade extends AbstractFacade<GeneralAuditLog> {

    @PersistenceContext(unitName = "com.equations_library_war_1.0-SNAPSHOTPU")
    private EntityManager em;
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void create(GeneralAuditLog log) {
        em.persist(log);
    }

    public GeneralAuditLogFacade() {
        super(GeneralAuditLog.class);
    }
    @Override protected EntityManager getEntityManager() { return em; }

    public List<GeneralAuditLog> findRecentLogs(String tableName, Object recordId) {
        return em.createQuery("SELECT g FROM GeneralAuditLog g WHERE g.tableNames = :tableName AND g.recordId = :recordId ORDER BY g.changedAt DESC", GeneralAuditLog.class)
                .setParameter("tableName", tableName)
                .setParameter("recordId", String.valueOf(recordId))
                .setMaxResults(1)
                .getResultList();
    }
    public List<GeneralAuditLog> findByTableName(String tableName) {
        return em.createQuery("SELECT g FROM GeneralAuditLog g WHERE g.tableNames = :tableName ORDER BY g.changedAt DESC", GeneralAuditLog.class)
                .setParameter("tableName", tableName)
                .getResultList();
    }

    public List<GeneralAuditLog> findByTableAndRecordId(String tableName, String recordId) {
        return em.createQuery("SELECT g FROM GeneralAuditLog g WHERE g.tableNames = :tableName AND g.recordId = :recordId ORDER BY g.changedAt DESC", GeneralAuditLog.class)
                .setParameter("tableName", tableName)
                .setParameter("recordId", recordId)
                .getResultList();
    }


}
