/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.savvy.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;

/**
 *
 * @author Lucy
 */
@Entity
@Table(name = "units_of_production_schedule_master_file")
@NamedQueries({
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findAll", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findById", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.id = :id"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByScheduleNoMethod", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.scheduleNoMethod = :scheduleNoMethod"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByDescription", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.description = :description"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByUnitsCurrentMonthProduction", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.unitsCurrentMonthProduction = :unitsCurrentMonthProduction"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByUnitsProducedPriorYear", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.unitsProducedPriorYear = :unitsProducedPriorYear"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByUnitsProducedYearToDate", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.unitsProducedYearToDate = :unitsProducedYearToDate"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByUnitsTotal", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.unitsTotal = :unitsTotal"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByAmountPriorYearRevisions", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.amountPriorYearRevisions = :amountPriorYearRevisions"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByCurrentYearRevisions", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.currentYearRevisions = :currentYearRevisions"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByDateLastChanged", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.dateLastChanged = :dateLastChanged"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByUserId", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.userId = :userId"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByProgramId", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.programId = :programId"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByWorkStationId", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.workStationId = :workStationId"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByTimeLastUpdated", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.timeLastUpdated = :timeLastUpdated"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByLedgerTypes", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.ledgerTypes = :ledgerTypes"),
    @NamedQuery(name = "UnitsOfProductionScheduleMasterFile.findByUnitOfMeasure", query = "SELECT u FROM UnitsOfProductionScheduleMasterFile u WHERE u.unitOfMeasure = :unitOfMeasure")})
public class UnitsOfProductionScheduleMasterFile implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 12)
    @Column(name = "schedule_no_method")
    private String scheduleNoMethod;
    @Size(max = 30)
    @Column(name = "description")
    private String description;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "units_current_month_production")
    private Double unitsCurrentMonthProduction;
    @Column(name = "units_produced_prior_year")
    private Double unitsProducedPriorYear;
    @Column(name = "units_produced_year_to_date")
    private Double unitsProducedYearToDate;
    @Column(name = "units_total")
    private Double unitsTotal;
    @Column(name = "amount_prior_year_revisions")
    private Double amountPriorYearRevisions;
    @Column(name = "current_year_revisions")
    private Double currentYearRevisions;
    @Column(name = "date_last_changed")
    @Temporal(TemporalType.DATE)
    private Date dateLastChanged;
    @Size(max = 255)
    @Column(name = "user_id")
    private String userId;
    @Size(max = 10)
    @Column(name = "program_id")
    private String programId;
    @Size(max = 10)
    @Column(name = "work_station_id")
    private String workStationId;
    @Column(name = "time_last_updated")
    @Temporal(TemporalType.TIME)
    private Date timeLastUpdated;
    @Column(name = "ledger_types")
    private Integer ledgerTypes;
    @Column(name = "unit_of_measure")
    private Integer unitOfMeasure;
    @OneToMany(mappedBy = "scheduleNoMethod")
    private Collection<AssetAccountBalancesFile> assetAccountBalancesFileCollection;
    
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

    public UnitsOfProductionScheduleMasterFile() {
    }

    public UnitsOfProductionScheduleMasterFile(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getScheduleNoMethod() {
        return scheduleNoMethod;
    }

    public void setScheduleNoMethod(String scheduleNoMethod) {
        this.scheduleNoMethod = scheduleNoMethod;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getUnitsCurrentMonthProduction() {
        return unitsCurrentMonthProduction;
    }

    public void setUnitsCurrentMonthProduction(Double unitsCurrentMonthProduction) {
        this.unitsCurrentMonthProduction = unitsCurrentMonthProduction;
    }

    public Double getUnitsProducedPriorYear() {
        return unitsProducedPriorYear;
    }

    public void setUnitsProducedPriorYear(Double unitsProducedPriorYear) {
        this.unitsProducedPriorYear = unitsProducedPriorYear;
    }

    public Double getUnitsProducedYearToDate() {
        return unitsProducedYearToDate;
    }

    public void setUnitsProducedYearToDate(Double unitsProducedYearToDate) {
        this.unitsProducedYearToDate = unitsProducedYearToDate;
    }

    public Double getUnitsTotal() {
        return unitsTotal;
    }

    public void setUnitsTotal(Double unitsTotal) {
        this.unitsTotal = unitsTotal;
    }

    public Double getAmountPriorYearRevisions() {
        return amountPriorYearRevisions;
    }

    public void setAmountPriorYearRevisions(Double amountPriorYearRevisions) {
        this.amountPriorYearRevisions = amountPriorYearRevisions;
    }

    public Double getCurrentYearRevisions() {
        return currentYearRevisions;
    }

    public void setCurrentYearRevisions(Double currentYearRevisions) {
        this.currentYearRevisions = currentYearRevisions;
    }

    public Date getDateLastChanged() {
        return dateLastChanged;
    }

    public void setDateLastChanged(Date dateLastChanged) {
        this.dateLastChanged = dateLastChanged;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public String getWorkStationId() {
        return workStationId;
    }

    public void setWorkStationId(String workStationId) {
        this.workStationId = workStationId;
    }

    public Date getTimeLastUpdated() {
        return timeLastUpdated;
    }

    public void setTimeLastUpdated(Date timeLastUpdated) {
        this.timeLastUpdated = timeLastUpdated;
    }

    public Integer getLedgerTypes() {
        return ledgerTypes;
    }

    public void setLedgerTypes(Integer ledgerTypes) {
        this.ledgerTypes = ledgerTypes;
    }

    public Integer getUnitOfMeasure() {
        return unitOfMeasure;
    }

    public void setUnitOfMeasure(Integer unitOfMeasure) {
        this.unitOfMeasure = unitOfMeasure;
    }

    public Collection<AssetAccountBalancesFile> getAssetAccountBalancesFileCollection() {
        return assetAccountBalancesFileCollection;
    }

    public void setAssetAccountBalancesFileCollection(Collection<AssetAccountBalancesFile> assetAccountBalancesFileCollection) {
        this.assetAccountBalancesFileCollection = assetAccountBalancesFileCollection;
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
        if (!(object instanceof UnitsOfProductionScheduleMasterFile)) {
            return false;
        }
        UnitsOfProductionScheduleMasterFile other = (UnitsOfProductionScheduleMasterFile) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.UnitsOfProductionScheduleMasterFile[ id=" + id + " ]";
    }
    
}
