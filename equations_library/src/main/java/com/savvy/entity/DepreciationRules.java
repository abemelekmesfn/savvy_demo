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
@Table(name = "depreciation_rules")
@NamedQueries({
    @NamedQuery(name = "DepreciationRules.findAll", query = "SELECT d FROM DepreciationRules d"),
    @NamedQuery(name = "DepreciationRules.findById", query = "SELECT d FROM DepreciationRules d WHERE d.id = :id"),
    @NamedQuery(name = "DepreciationRules.findByDepreciationMethodUdc", query = "SELECT d FROM DepreciationRules d WHERE d.depreciationMethodUdc = :depreciationMethodUdc"),
    @NamedQuery(name = "DepreciationRules.findByLifeMonths", query = "SELECT d FROM DepreciationRules d WHERE d.lifeMonths = :lifeMonths"),
    @NamedQuery(name = "DepreciationRules.findByDepreciationInformationUdc", query = "SELECT d FROM DepreciationRules d WHERE d.depreciationInformationUdc = :depreciationInformationUdc"),
    @NamedQuery(name = "DepreciationRules.findByComputationMethodUdc", query = "SELECT d FROM DepreciationRules d WHERE d.computationMethodUdc = :computationMethodUdc"),
    @NamedQuery(name = "DepreciationRules.findByDateFrom", query = "SELECT d FROM DepreciationRules d WHERE d.dateFrom = :dateFrom"),
    @NamedQuery(name = "DepreciationRules.findByDateThru", query = "SELECT d FROM DepreciationRules d WHERE d.dateThru = :dateThru"),
    @NamedQuery(name = "DepreciationRules.findByDateBeginningEffective", query = "SELECT d FROM DepreciationRules d WHERE d.dateBeginningEffective = :dateBeginningEffective"),
    @NamedQuery(name = "DepreciationRules.findByDateEndingEffective", query = "SELECT d FROM DepreciationRules d WHERE d.dateEndingEffective = :dateEndingEffective"),
    @NamedQuery(name = "DepreciationRules.findByDepreciationBusinessUnitUdc", query = "SELECT d FROM DepreciationRules d WHERE d.depreciationBusinessUnitUdc = :depreciationBusinessUnitUdc"),
    @NamedQuery(name = "DepreciationRules.findByFiscalDatePatternUdc", query = "SELECT d FROM DepreciationRules d WHERE d.fiscalDatePatternUdc = :fiscalDatePatternUdc"),
    @NamedQuery(name = "DepreciationRules.findByDescription", query = "SELECT d FROM DepreciationRules d WHERE d.description = :description"),
    @NamedQuery(name = "DepreciationRules.findByFirstYearSpreadConventionUdc", query = "SELECT d FROM DepreciationRules d WHERE d.firstYearSpreadConventionUdc = :firstYearSpreadConventionUdc"),
    @NamedQuery(name = "DepreciationRules.findByLifeYearReferenceConventionUdc", query = "SELECT d FROM DepreciationRules d WHERE d.lifeYearReferenceConventionUdc = :lifeYearReferenceConventionUdc"),
    @NamedQuery(name = "DepreciationRules.findByLastYearSpreadConventionUdc", query = "SELECT d FROM DepreciationRules d WHERE d.lastYearSpreadConventionUdc = :lastYearSpreadConventionUdc"),
    @NamedQuery(name = "DepreciationRules.findByDisposalConventionUdc", query = "SELECT d FROM DepreciationRules d WHERE d.disposalConventionUdc = :disposalConventionUdc"),
    @NamedQuery(name = "DepreciationRules.findByOverUnderAllowedUdc", query = "SELECT d FROM DepreciationRules d WHERE d.overUnderAllowedUdc = :overUnderAllowedUdc"),
    @NamedQuery(name = "DepreciationRules.findByNegativeAllowedUdc", query = "SELECT d FROM DepreciationRules d WHERE d.negativeAllowedUdc = :negativeAllowedUdc"),
    @NamedQuery(name = "DepreciationRules.findBySecondaryAcctConventionUdc", query = "SELECT d FROM DepreciationRules d WHERE d.secondaryAcctConventionUdc = :secondaryAcctConventionUdc"),
    @NamedQuery(name = "DepreciationRules.findByDepreciationCalculationFlag", query = "SELECT d FROM DepreciationRules d WHERE d.depreciationCalculationFlag = :depreciationCalculationFlag"),
    @NamedQuery(name = "DepreciationRules.findByEditDisable", query = "SELECT d FROM DepreciationRules d WHERE d.editDisable = :editDisable"),
    @NamedQuery(name = "DepreciationRules.findByDateLastChanged", query = "SELECT d FROM DepreciationRules d WHERE d.dateLastChanged = :dateLastChanged"),
    @NamedQuery(name = "DepreciationRules.findByUserId", query = "SELECT d FROM DepreciationRules d WHERE d.userId = :userId"),
    @NamedQuery(name = "DepreciationRules.findByProgramId", query = "SELECT d FROM DepreciationRules d WHERE d.programId = :programId"),
    @NamedQuery(name = "DepreciationRules.findByDateUpdated", query = "SELECT d FROM DepreciationRules d WHERE d.dateUpdated = :dateUpdated"),
    @NamedQuery(name = "DepreciationRules.findByWorkStationId", query = "SELECT d FROM DepreciationRules d WHERE d.workStationId = :workStationId"),
    @NamedQuery(name = "DepreciationRules.findByTimeLastUpdated", query = "SELECT d FROM DepreciationRules d WHERE d.timeLastUpdated = :timeLastUpdated")})
public class DepreciationRules implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "depreciation_method_udc")
    private Integer depreciationMethodUdc;
    @Column(name = "life_months")
    private Integer lifeMonths;
    @Column(name = "depreciation_information_udc")
    private Integer depreciationInformationUdc;
    @Column(name = "computation_method_udc")
    private Integer computationMethodUdc;
    @Column(name = "date_From")
    @Temporal(TemporalType.DATE)
    private Date dateFrom;
    @Column(name = "date_Thru")
    @Temporal(TemporalType.DATE)
    private Date dateThru;
    @Column(name = "date_beginning_effective")
    @Temporal(TemporalType.DATE)
    private Date dateBeginningEffective;
    @Column(name = "date_ending_effective")
    @Temporal(TemporalType.DATE)
    private Date dateEndingEffective;
    @Column(name = "depreciation_business_unit_udc")
    private Integer depreciationBusinessUnitUdc;
    @Column(name = "fiscal_date_pattern_udc")
    private Integer fiscalDatePatternUdc;
    @Size(max = 30)
    @Column(name = "description")
    private String description;
    @Column(name = "first_year_spread_convention_udc")
    private Integer firstYearSpreadConventionUdc;
    @Column(name = "life_year_reference_convention_udc")
    private Integer lifeYearReferenceConventionUdc;
    @Column(name = "last_year_spread_convention_udc")
    private Integer lastYearSpreadConventionUdc;
    @Column(name = "disposal_convention_udc")
    private Integer disposalConventionUdc;
    @Column(name = "over_under_allowed_udc")
    private Integer overUnderAllowedUdc;
    @Column(name = "negative_allowed_udc")
    private Integer negativeAllowedUdc;
    @Column(name = "secondary_acct_convention_udc")
    private Integer secondaryAcctConventionUdc;
    @Column(name = "depreciation_calculation_flag")
    private Character depreciationCalculationFlag;
    @Column(name = "edit_disable")
    private Character editDisable;
    @Column(name = "date_last_changed")
    @Temporal(TemporalType.DATE)
    private Date dateLastChanged;
    @Size(max = 255)
    @Column(name = "user_id")
    private String userId;
    @Size(max = 10)
    @Column(name = "program_id")
    private String programId;
    @Column(name = "date_updated")
    @Temporal(TemporalType.DATE)
    private Date dateUpdated;
    @Size(max = 10)
    @Column(name = "work_station_id")
    private String workStationId;
    @Column(name = "time_last_updated")
    @Temporal(TemporalType.TIME)
    private Date timeLastUpdated;
    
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

    public DepreciationRules() {
    }

    public DepreciationRules(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getDepreciationMethodUdc() {
        return depreciationMethodUdc;
    }

    public void setDepreciationMethodUdc(Integer depreciationMethodUdc) {
        this.depreciationMethodUdc = depreciationMethodUdc;
    }

    public Integer getLifeMonths() {
        return lifeMonths;
    }

    public void setLifeMonths(Integer lifeMonths) {
        this.lifeMonths = lifeMonths;
    }

    public Integer getDepreciationInformationUdc() {
        return depreciationInformationUdc;
    }

    public void setDepreciationInformationUdc(Integer depreciationInformationUdc) {
        this.depreciationInformationUdc = depreciationInformationUdc;
    }

    public Integer getComputationMethodUdc() {
        return computationMethodUdc;
    }

    public void setComputationMethodUdc(Integer computationMethodUdc) {
        this.computationMethodUdc = computationMethodUdc;
    }

    public Date getDateFrom() {
        return dateFrom;
    }

    public void setDateFrom(Date dateFrom) {
        this.dateFrom = dateFrom;
    }

    public Date getDateThru() {
        return dateThru;
    }

    public void setDateThru(Date dateThru) {
        this.dateThru = dateThru;
    }

    public Date getDateBeginningEffective() {
        return dateBeginningEffective;
    }

    public void setDateBeginningEffective(Date dateBeginningEffective) {
        this.dateBeginningEffective = dateBeginningEffective;
    }

    public Date getDateEndingEffective() {
        return dateEndingEffective;
    }

    public void setDateEndingEffective(Date dateEndingEffective) {
        this.dateEndingEffective = dateEndingEffective;
    }

    public Integer getDepreciationBusinessUnitUdc() {
        return depreciationBusinessUnitUdc;
    }

    public void setDepreciationBusinessUnitUdc(Integer depreciationBusinessUnitUdc) {
        this.depreciationBusinessUnitUdc = depreciationBusinessUnitUdc;
    }

    public Integer getFiscalDatePatternUdc() {
        return fiscalDatePatternUdc;
    }

    public void setFiscalDatePatternUdc(Integer fiscalDatePatternUdc) {
        this.fiscalDatePatternUdc = fiscalDatePatternUdc;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getFirstYearSpreadConventionUdc() {
        return firstYearSpreadConventionUdc;
    }

    public void setFirstYearSpreadConventionUdc(Integer firstYearSpreadConventionUdc) {
        this.firstYearSpreadConventionUdc = firstYearSpreadConventionUdc;
    }

    public Integer getLifeYearReferenceConventionUdc() {
        return lifeYearReferenceConventionUdc;
    }

    public void setLifeYearReferenceConventionUdc(Integer lifeYearReferenceConventionUdc) {
        this.lifeYearReferenceConventionUdc = lifeYearReferenceConventionUdc;
    }

    public Integer getLastYearSpreadConventionUdc() {
        return lastYearSpreadConventionUdc;
    }

    public void setLastYearSpreadConventionUdc(Integer lastYearSpreadConventionUdc) {
        this.lastYearSpreadConventionUdc = lastYearSpreadConventionUdc;
    }

    public Integer getDisposalConventionUdc() {
        return disposalConventionUdc;
    }

    public void setDisposalConventionUdc(Integer disposalConventionUdc) {
        this.disposalConventionUdc = disposalConventionUdc;
    }

    public Integer getOverUnderAllowedUdc() {
        return overUnderAllowedUdc;
    }

    public void setOverUnderAllowedUdc(Integer overUnderAllowedUdc) {
        this.overUnderAllowedUdc = overUnderAllowedUdc;
    }

    public Integer getNegativeAllowedUdc() {
        return negativeAllowedUdc;
    }

    public void setNegativeAllowedUdc(Integer negativeAllowedUdc) {
        this.negativeAllowedUdc = negativeAllowedUdc;
    }

    public Integer getSecondaryAcctConventionUdc() {
        return secondaryAcctConventionUdc;
    }

    public void setSecondaryAcctConventionUdc(Integer secondaryAcctConventionUdc) {
        this.secondaryAcctConventionUdc = secondaryAcctConventionUdc;
    }

    public Character getDepreciationCalculationFlag() {
        return depreciationCalculationFlag;
    }

    public void setDepreciationCalculationFlag(Character depreciationCalculationFlag) {
        this.depreciationCalculationFlag = depreciationCalculationFlag;
    }

    public Character getEditDisable() {
        return editDisable;
    }

    public void setEditDisable(Character editDisable) {
        this.editDisable = editDisable;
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

    public Date getDateUpdated() {
        return dateUpdated;
    }

    public void setDateUpdated(Date dateUpdated) {
        this.dateUpdated = dateUpdated;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DepreciationRules)) {
            return false;
        }
        DepreciationRules other = (DepreciationRules) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.DepreciationRules[ id=" + id + " ]";
    }
    
}
