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
@Table(name = "revaluation_index")
@NamedQueries({
    @NamedQuery(name = "RevaluationIndex.findAll", query = "SELECT r FROM RevaluationIndex r"),
    @NamedQuery(name = "RevaluationIndex.findById", query = "SELECT r FROM RevaluationIndex r WHERE r.id = :id"),
    @NamedQuery(name = "RevaluationIndex.findByDateBeginningEffective", query = "SELECT r FROM RevaluationIndex r WHERE r.dateBeginningEffective = :dateBeginningEffective"),
    @NamedQuery(name = "RevaluationIndex.findByRateFactor", query = "SELECT r FROM RevaluationIndex r WHERE r.rateFactor = :rateFactor"),
    @NamedQuery(name = "RevaluationIndex.findByUserId", query = "SELECT r FROM RevaluationIndex r WHERE r.userId = :userId"),
    @NamedQuery(name = "RevaluationIndex.findByDateLastChanged", query = "SELECT r FROM RevaluationIndex r WHERE r.dateLastChanged = :dateLastChanged"),
    @NamedQuery(name = "RevaluationIndex.findByProgramId", query = "SELECT r FROM RevaluationIndex r WHERE r.programId = :programId"),
    @NamedQuery(name = "RevaluationIndex.findByBusinessUnit", query = "SELECT r FROM RevaluationIndex r WHERE r.businessUnit = :businessUnit"),
    @NamedQuery(name = "RevaluationIndex.findByRevaluationCode", query = "SELECT r FROM RevaluationIndex r WHERE r.revaluationCode = :revaluationCode")})
public class RevaluationIndex implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "date_beginning_effective")
    @Temporal(TemporalType.DATE)
    private Date dateBeginningEffective;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "rate_factor")
    private Double rateFactor;
    @Size(max = 255)
    @Column(name = "user_id")
    private String userId;
    @Column(name = "date_last_changed")
    @Temporal(TemporalType.DATE)
    private Date dateLastChanged;
    @Size(max = 10)
    @Column(name = "program_id")
    private String programId;
    @Column(name = "business_unit")
    private Integer businessUnit;
    @Column(name = "revaluation_code")
    private Integer revaluationCode;
    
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

    public RevaluationIndex() {
    }

    public RevaluationIndex(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDateBeginningEffective() {
        return dateBeginningEffective;
    }

    public void setDateBeginningEffective(Date dateBeginningEffective) {
        this.dateBeginningEffective = dateBeginningEffective;
    }

    public Double getRateFactor() {
        return rateFactor;
    }

    public void setRateFactor(Double rateFactor) {
        this.rateFactor = rateFactor;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Date getDateLastChanged() {
        return dateLastChanged;
    }

    public void setDateLastChanged(Date dateLastChanged) {
        this.dateLastChanged = dateLastChanged;
    }

    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public Integer getBusinessUnit() {
        return businessUnit;
    }

    public void setBusinessUnit(Integer businessUnit) {
        this.businessUnit = businessUnit;
    }

    public Integer getRevaluationCode() {
        return revaluationCode;
    }

    public void setRevaluationCode(Integer revaluationCode) {
        this.revaluationCode = revaluationCode;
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
        if (!(object instanceof RevaluationIndex)) {
            return false;
        }
        RevaluationIndex other = (RevaluationIndex) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.RevaluationIndex[ id=" + id + " ]";
    }
    
}
