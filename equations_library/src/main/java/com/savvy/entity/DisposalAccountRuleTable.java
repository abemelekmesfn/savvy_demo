/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;

/**
 *
 * @author Lucy
 */
@Entity
@Table(name = "disposal_account_rule_table")
@NamedQueries({
    @NamedQuery(name = "DisposalAccountRuleTable.findAll", query = "SELECT d FROM DisposalAccountRuleTable d"),
    @NamedQuery(name = "DisposalAccountRuleTable.findById", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.id = :id"),
    @NamedQuery(name = "DisposalAccountRuleTable.findByCompany", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.company = :company"),
    @NamedQuery(name = "DisposalAccountRuleTable.findByBusinessUnit", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.businessUnit = :businessUnit"),
    @NamedQuery(name = "DisposalAccountRuleTable.findByObjectAccount", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.objectAccount = :objectAccount"),
    @NamedQuery(name = "DisposalAccountRuleTable.findBySubsidiary", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.subsidiary = :subsidiary"),
    @NamedQuery(name = "DisposalAccountRuleTable.findByEquipmentStatus", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.equipmentStatus = :equipmentStatus"),
    @NamedQuery(name = "DisposalAccountRuleTable.findByLedgerTypes", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.ledgerTypes = :ledgerTypes"),
    @NamedQuery(name = "DisposalAccountRuleTable.findByAssetAccountType", query = "SELECT d FROM DisposalAccountRuleTable d WHERE d.assetAccountType = :assetAccountType")})
public class DisposalAccountRuleTable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "company")
    private Integer company;
    @Column(name = "business_Unit")
    private Integer businessUnit;
    @Size(max = 25)
    @Column(name = "object_Account")
    private String objectAccount;
    @Size(max = 45)
    @Column(name = "subsidiary")
    private String subsidiary;
    @Column(name = "equipment_Status")
    private Integer equipmentStatus;
    @Column(name = "ledger_Types")
    private Integer ledgerTypes;
    @Column(name = "asset_Account_Type")
    private Integer assetAccountType;
    
    @jakarta.persistence.Transient
    private Integer tempId;
    @jakarta.persistence.Transient
    private Boolean validCell = false;

    public Integer getTempId() {
        return tempId;
    }

    public void setTempId(Integer tempId) {
        this.tempId = tempId;
    }

    public Boolean getValidCell() {
        return validCell;
    }

    public void setValidCell(Boolean validCell) {
        this.validCell = validCell;
    }

    public DisposalAccountRuleTable() {
    }

    public DisposalAccountRuleTable(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCompany() {
        return company;
    }

    public void setCompany(Integer company) {
        this.company = company;
    }

    public Integer getBusinessUnit() {
        return businessUnit;
    }

    public void setBusinessUnit(Integer businessUnit) {
        this.businessUnit = businessUnit;
    }

    public String getObjectAccount() {
        return objectAccount;
    }

    public void setObjectAccount(String objectAccount) {
        this.objectAccount = objectAccount;
    }

    public String getSubsidiary() {
        return subsidiary;
    }

    public void setSubsidiary(String subsidiary) {
        this.subsidiary = subsidiary;
    }

    public Integer getEquipmentStatus() {
        return equipmentStatus;
    }

    public void setEquipmentStatus(Integer equipmentStatus) {
        this.equipmentStatus = equipmentStatus;
    }

    public Integer getLedgerTypes() {
        return ledgerTypes;
    }

    public void setLedgerTypes(Integer ledgerTypes) {
        this.ledgerTypes = ledgerTypes;
    }

    public Integer getAssetAccountType() {
        return assetAccountType;
    }

    public void setAssetAccountType(Integer assetAccountType) {
        this.assetAccountType = assetAccountType;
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
        if (!(object instanceof DisposalAccountRuleTable)) {
            return false;
        }
        DisposalAccountRuleTable other = (DisposalAccountRuleTable) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.DisposalAccountRuleTable[ id=" + id + " ]";
    }
    
}
