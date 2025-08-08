/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;

/**
 *
 * @author Lucy
 */
@Entity
@Table(name = "default_accounting_constants")
@NamedQueries({
    @NamedQuery(name = "DefaultAccountingConstants.findAll", query = "SELECT d FROM DefaultAccountingConstants d"),
    @NamedQuery(name = "DefaultAccountingConstants.findById", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.id = :id"),
    @NamedQuery(name = "DefaultAccountingConstants.findByCompany", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.company = :company"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAssetCostObjectAccount", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.assetCostObjectAccount = :assetCostObjectAccount"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAssetAccSubsidiaryDefualt", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.assetAccSubsidiaryDefualt = :assetAccSubsidiaryDefualt"),
    @NamedQuery(name = "DefaultAccountingConstants.findByMajorAccClassUdc", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.majorAccClassUdc = :majorAccClassUdc"),
    @NamedQuery(name = "DefaultAccountingConstants.findByMajorEquipmentClassUdc", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.majorEquipmentClassUdc = :majorEquipmentClassUdc"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAccumulatedDepAccBu", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.accumulatedDepAccBu = :accumulatedDepAccBu"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAccumulatedDepObjectAcc", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.accumulatedDepObjectAcc = :accumulatedDepObjectAcc"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAccumulatedDepSubsidiary", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.accumulatedDepSubsidiary = :accumulatedDepSubsidiary"),
    @NamedQuery(name = "DefaultAccountingConstants.findByDepExpenseAccBu", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.depExpenseAccBu = :depExpenseAccBu"),
    @NamedQuery(name = "DefaultAccountingConstants.findByDepExpenseObjectAcc", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.depExpenseObjectAcc = :depExpenseObjectAcc"),
    @NamedQuery(name = "DefaultAccountingConstants.findByDepExpenseSubsidiary", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.depExpenseSubsidiary = :depExpenseSubsidiary"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAssetRevenueAccBu", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.assetRevenueAccBu = :assetRevenueAccBu"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAssetRevenueObjectAcc", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.assetRevenueObjectAcc = :assetRevenueObjectAcc"),
    @NamedQuery(name = "DefaultAccountingConstants.findByAssetRevenueSubsidiary", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.assetRevenueSubsidiary = :assetRevenueSubsidiary"),
    @NamedQuery(name = "DefaultAccountingConstants.findBySubledgerGl", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.subledgerGl = :subledgerGl"),
    @NamedQuery(name = "DefaultAccountingConstants.findBySubledgerType", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.subledgerType = :subledgerType"),
    @NamedQuery(name = "DefaultAccountingConstants.findBySubledgerDerivationFlag", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.subledgerDerivationFlag = :subledgerDerivationFlag"),
    @NamedQuery(name = "DefaultAccountingConstants.findByDateEffectiveFrom", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.dateEffectiveFrom = :dateEffectiveFrom"),
    @NamedQuery(name = "DefaultAccountingConstants.findByDateEffectiveThru", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.dateEffectiveThru = :dateEffectiveThru"),
    @NamedQuery(name = "DefaultAccountingConstants.findByDateLastUpdated", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.dateLastUpdated = :dateLastUpdated"),
    @NamedQuery(name = "DefaultAccountingConstants.findByTimeLastUpdated", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.timeLastUpdated = :timeLastUpdated"),
    @NamedQuery(name = "DefaultAccountingConstants.findByUserId", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.userId = :userId"),
    @NamedQuery(name = "DefaultAccountingConstants.findByProgramId", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.programId = :programId"),
    @NamedQuery(name = "DefaultAccountingConstants.findByWorkstationId", query = "SELECT d FROM DefaultAccountingConstants d WHERE d.workstationId = :workstationId")})
public class DefaultAccountingConstants implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "company")
    private Integer company;
    @Size(max = 25)
    @Column(name = "asset_cost_object_account")
    private String assetCostObjectAccount;
    @Size(max = 45)
    @Column(name = "asset_acc_subsidiary_defualt")
    private String assetAccSubsidiaryDefualt;
    @Column(name = "major_acc_class_udc")
    private Integer majorAccClassUdc;
    @Column(name = "major_equipment_class_udc")
    private Integer majorEquipmentClassUdc;
    @Column(name = "accumulated_dep_acc_bu")
    private Integer accumulatedDepAccBu;
    @Size(max = 25)
    @Column(name = "accumulated_dep_object_acc")
    private String accumulatedDepObjectAcc;
    @Size(max = 45)
    @Column(name = "accumulated_dep_subsidiary")
    private String accumulatedDepSubsidiary;
    @Column(name = "dep_expense_acc_bu")
    private Integer depExpenseAccBu;
    @Size(max = 25)
    @Column(name = "dep_expense_object_acc")
    private String depExpenseObjectAcc;
    @Size(max = 45)
    @Column(name = "dep_expense_subsidiary")
    private String depExpenseSubsidiary;
    @Column(name = "asset_revenue_acc_bu")
    private Integer assetRevenueAccBu;
    @Size(max = 25)
    @Column(name = "asset_revenue_object_acc")
    private String assetRevenueObjectAcc;
    @Size(max = 45)
    @Column(name = "asset_revenue_subsidiary")
    private String assetRevenueSubsidiary;
    @Size(max = 45)
    @Column(name = "subledger_gl")
    private String subledgerGl;
    @Column(name = "subledger_type")
    private Integer subledgerType;
    @Column(name = "subledger_derivation_flag")
    private Character subledgerDerivationFlag;
    @Column(name = "date_effective_from")
    @Temporal(TemporalType.DATE)
    private Date dateEffectiveFrom;
    @Column(name = "date_effective_thru")
    @Temporal(TemporalType.DATE)
    private Date dateEffectiveThru;
    @Column(name = "date_last_updated")
    @Temporal(TemporalType.DATE)
    private Date dateLastUpdated;
    @Column(name = "time_last_updated")
    @Temporal(TemporalType.TIME)
    private Date timeLastUpdated;
    @Column(name = "user_id")
    private Integer userId;
    @Size(max = 10)
    @Column(name = "program_id")
    private String programId;
    @Size(max = 10)
    @Column(name = "workstation_id")
    private String workstationId;
    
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

    public DefaultAccountingConstants() {
    }

    public DefaultAccountingConstants(Integer id) {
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

    public String getAssetCostObjectAccount() {
        return assetCostObjectAccount;
    }

    public void setAssetCostObjectAccount(String assetCostObjectAccount) {
        this.assetCostObjectAccount = assetCostObjectAccount;
    }

    public String getAssetAccSubsidiaryDefualt() {
        return assetAccSubsidiaryDefualt;
    }

    public void setAssetAccSubsidiaryDefualt(String assetAccSubsidiaryDefualt) {
        this.assetAccSubsidiaryDefualt = assetAccSubsidiaryDefualt;
    }

    public Integer getMajorAccClassUdc() {
        return majorAccClassUdc;
    }

    public void setMajorAccClassUdc(Integer majorAccClassUdc) {
        this.majorAccClassUdc = majorAccClassUdc;
    }

    public Integer getMajorEquipmentClassUdc() {
        return majorEquipmentClassUdc;
    }

    public void setMajorEquipmentClassUdc(Integer majorEquipmentClassUdc) {
        this.majorEquipmentClassUdc = majorEquipmentClassUdc;
    }

    public Integer getAccumulatedDepAccBu() {
        return accumulatedDepAccBu;
    }

    public void setAccumulatedDepAccBu(Integer accumulatedDepAccBu) {
        this.accumulatedDepAccBu = accumulatedDepAccBu;
    }

    public String getAccumulatedDepObjectAcc() {
        return accumulatedDepObjectAcc;
    }

    public void setAccumulatedDepObjectAcc(String accumulatedDepObjectAcc) {
        this.accumulatedDepObjectAcc = accumulatedDepObjectAcc;
    }

    public String getAccumulatedDepSubsidiary() {
        return accumulatedDepSubsidiary;
    }

    public void setAccumulatedDepSubsidiary(String accumulatedDepSubsidiary) {
        this.accumulatedDepSubsidiary = accumulatedDepSubsidiary;
    }

    public Integer getDepExpenseAccBu() {
        return depExpenseAccBu;
    }

    public void setDepExpenseAccBu(Integer depExpenseAccBu) {
        this.depExpenseAccBu = depExpenseAccBu;
    }

    public String getDepExpenseObjectAcc() {
        return depExpenseObjectAcc;
    }

    public void setDepExpenseObjectAcc(String depExpenseObjectAcc) {
        this.depExpenseObjectAcc = depExpenseObjectAcc;
    }

    public String getDepExpenseSubsidiary() {
        return depExpenseSubsidiary;
    }

    public void setDepExpenseSubsidiary(String depExpenseSubsidiary) {
        this.depExpenseSubsidiary = depExpenseSubsidiary;
    }

    public Integer getAssetRevenueAccBu() {
        return assetRevenueAccBu;
    }

    public void setAssetRevenueAccBu(Integer assetRevenueAccBu) {
        this.assetRevenueAccBu = assetRevenueAccBu;
    }

    public String getAssetRevenueObjectAcc() {
        return assetRevenueObjectAcc;
    }

    public void setAssetRevenueObjectAcc(String assetRevenueObjectAcc) {
        this.assetRevenueObjectAcc = assetRevenueObjectAcc;
    }

    public String getAssetRevenueSubsidiary() {
        return assetRevenueSubsidiary;
    }

    public void setAssetRevenueSubsidiary(String assetRevenueSubsidiary) {
        this.assetRevenueSubsidiary = assetRevenueSubsidiary;
    }

    public String getSubledgerGl() {
        return subledgerGl;
    }

    public void setSubledgerGl(String subledgerGl) {
        this.subledgerGl = subledgerGl;
    }

    public Integer getSubledgerType() {
        return subledgerType;
    }

    public void setSubledgerType(Integer subledgerType) {
        this.subledgerType = subledgerType;
    }

    public Character getSubledgerDerivationFlag() {
        return subledgerDerivationFlag;
    }

    public void setSubledgerDerivationFlag(Character subledgerDerivationFlag) {
        this.subledgerDerivationFlag = subledgerDerivationFlag;
    }

    public Date getDateEffectiveFrom() {
        return dateEffectiveFrom;
    }

    public void setDateEffectiveFrom(Date dateEffectiveFrom) {
        this.dateEffectiveFrom = dateEffectiveFrom;
    }

    public Date getDateEffectiveThru() {
        return dateEffectiveThru;
    }

    public void setDateEffectiveThru(Date dateEffectiveThru) {
        this.dateEffectiveThru = dateEffectiveThru;
    }

    public Date getDateLastUpdated() {
        return dateLastUpdated;
    }

    public void setDateLastUpdated(Date dateLastUpdated) {
        this.dateLastUpdated = dateLastUpdated;
    }

    public Date getTimeLastUpdated() {
        return timeLastUpdated;
    }

    public void setTimeLastUpdated(Date timeLastUpdated) {
        this.timeLastUpdated = timeLastUpdated;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public String getWorkstationId() {
        return workstationId;
    }

    public void setWorkstationId(String workstationId) {
        this.workstationId = workstationId;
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
        if (!(object instanceof DefaultAccountingConstants)) {
            return false;
        }
        DefaultAccountingConstants other = (DefaultAccountingConstants) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.DefaultAccountingConstants[ id=" + id + " ]";
    }
    
}
