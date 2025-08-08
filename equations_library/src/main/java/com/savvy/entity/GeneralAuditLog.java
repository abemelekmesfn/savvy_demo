/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Lucy
 */
@Entity
@Table(name = "general_audit_log")
@NamedQueries({
        @NamedQuery(name = "GeneralAuditLog.findAll", query = "SELECT g FROM GeneralAuditLog g"),
        @NamedQuery(name = "GeneralAuditLog.findById", query = "SELECT g FROM GeneralAuditLog g WHERE g.id = :id"),
        @NamedQuery(name = "GeneralAuditLog.findByTableNames", query = "SELECT g FROM GeneralAuditLog g WHERE g.tableNames = :tableNames"),
        @NamedQuery(name = "GeneralAuditLog.findByRecordId", query = "SELECT g FROM GeneralAuditLog g WHERE g.recordId = :recordId"),
        @NamedQuery(name = "GeneralAuditLog.findByActionType", query = "SELECT g FROM GeneralAuditLog g WHERE g.actionType = :actionType"),
        @NamedQuery(name = "GeneralAuditLog.findByChangedBy", query = "SELECT g FROM GeneralAuditLog g WHERE g.changedBy = :changedBy"),
        @NamedQuery(name = "GeneralAuditLog.findByChangedAt", query = "SELECT g FROM GeneralAuditLog g WHERE g.changedAt = :changedAt")})
public class GeneralAuditLog implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(min = 1, max = 100)
    @Column(name = "table_names")
    private String tableNames;
    @Size(min = 1, max = 100)
    @Column(name = "record_id")
    private String recordId;
    @Size(min = 1, max = 6)
    @Column(name = "action_type")
    private String actionType;
    @Lob
    @Size(min = 1, max = 1073741824)
    @Column(name = "row_snapshot")
    private String rowSnapshot;
    @Size(min = 1, max = 255)
    @Column(name = "changed_by")
    private String changedBy;

    @Column(name = "changed_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date changedAt;

    @Transient
    private Boolean validCell = false;
    @Transient
    private Integer tempId;

    public GeneralAuditLog() {
    }

    // Enum for action types
    public enum ActionType {
        INSERT,
        UPDATE,
        DELETE,
        UNDO_DELETE,
        UNDO_UPDATE

    }

    public GeneralAuditLog(Integer id) {
        this.id = id;
    }

    public GeneralAuditLog(Integer id, String tableNames, String recordId, String actionType, String rowSnapshot, String changedBy, Date changedAt) {
        this.id = id;
        this.tableNames = tableNames;
        this.recordId = recordId;
        this.actionType = actionType;
        this.rowSnapshot = rowSnapshot;
        this.changedBy = changedBy;
        this.changedAt = changedAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTableNames() {
        return tableNames;
    }

    public void setTableNames(String tableNames) {
        this.tableNames = tableNames;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getRowSnapshot() {
        return rowSnapshot;
    }

    public void setRowSnapshot(String rowSnapshot) {
        this.rowSnapshot = rowSnapshot;
    }

    public String getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(String changedBy) {
        this.changedBy = changedBy;
    }

    public Date getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Date changedAt) {
        this.changedAt = changedAt;
    }

    public Boolean getValidCell() {
        return validCell;
    }

    public void setValidCell(Boolean validCell) {
        this.validCell = validCell;
    }

    public Integer getTempId() {
        return tempId;
    }

    public void setTempId(Integer tempId) {
        this.tempId = tempId;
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
        if (!(object instanceof GeneralAuditLog)) {
            return false;
        }
        GeneralAuditLog other = (GeneralAuditLog) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.lucy.entity.GeneralAuditLog[ id=" + id + " ]";
    }

}
