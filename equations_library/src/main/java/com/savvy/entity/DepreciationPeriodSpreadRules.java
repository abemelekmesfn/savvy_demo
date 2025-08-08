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
@Table(name = "depreciation_period_spread_rules")
@NamedQueries({
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findAll", query = "SELECT d FROM DepreciationPeriodSpreadRules d"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findById", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.id = :id"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findBySpreadPatternReference", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.spreadPatternReference = :spreadPatternReference"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByDescription", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.description = :description"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod01", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod01 = :percentagePeriod01"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod02", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod02 = :percentagePeriod02"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod03", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod03 = :percentagePeriod03"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod04", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod04 = :percentagePeriod04"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod05", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod05 = :percentagePeriod05"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod06", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod06 = :percentagePeriod06"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod07", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod07 = :percentagePeriod07"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod08", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod08 = :percentagePeriod08"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod09", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod09 = :percentagePeriod09"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod10", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod10 = :percentagePeriod10"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod11", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod11 = :percentagePeriod11"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod12", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod12 = :percentagePeriod12"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod13", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod13 = :percentagePeriod13"),
    @NamedQuery(name = "DepreciationPeriodSpreadRules.findByPercentagePeriod14", query = "SELECT d FROM DepreciationPeriodSpreadRules d WHERE d.percentagePeriod14 = :percentagePeriod14")})
public class DepreciationPeriodSpreadRules implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 3)
    @Column(name = "spread_pattern_reference")
    private String spreadPatternReference;
    @Size(max = 30)
    @Column(name = "description")
    private String description;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "percentage_period_01")
    private Double percentagePeriod01;
    @Column(name = "percentage_period_02")
    private Double percentagePeriod02;
    @Column(name = "percentage_period_03")
    private Double percentagePeriod03;
    @Column(name = "percentage_period_04")
    private Double percentagePeriod04;
    @Column(name = "percentage_period_05")
    private Double percentagePeriod05;
    @Column(name = "percentage_period_06")
    private Double percentagePeriod06;
    @Column(name = "percentage_period_07")
    private Double percentagePeriod07;
    @Column(name = "percentage_period_08")
    private Double percentagePeriod08;
    @Column(name = "percentage_period_09")
    private Double percentagePeriod09;
    @Column(name = "percentage_period_10")
    private Double percentagePeriod10;
    @Column(name = "percentage_period_11")
    private Double percentagePeriod11;
    @Column(name = "percentage_period_12")
    private Double percentagePeriod12;
    @Column(name = "percentage_period_13")
    private Double percentagePeriod13;
    @Column(name = "percentage_period_14")
    private Double percentagePeriod14;

    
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
    
    public DepreciationPeriodSpreadRules() {
    }

    public DepreciationPeriodSpreadRules(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSpreadPatternReference() {
        return spreadPatternReference;
    }

    public void setSpreadPatternReference(String spreadPatternReference) {
        this.spreadPatternReference = spreadPatternReference;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPercentagePeriod01() {
        return percentagePeriod01;
    }

    public void setPercentagePeriod01(Double percentagePeriod01) {
        this.percentagePeriod01 = percentagePeriod01;
    }

    public Double getPercentagePeriod02() {
        return percentagePeriod02;
    }

    public void setPercentagePeriod02(Double percentagePeriod02) {
        this.percentagePeriod02 = percentagePeriod02;
    }

    public Double getPercentagePeriod03() {
        return percentagePeriod03;
    }

    public void setPercentagePeriod03(Double percentagePeriod03) {
        this.percentagePeriod03 = percentagePeriod03;
    }

    public Double getPercentagePeriod04() {
        return percentagePeriod04;
    }

    public void setPercentagePeriod04(Double percentagePeriod04) {
        this.percentagePeriod04 = percentagePeriod04;
    }

    public Double getPercentagePeriod05() {
        return percentagePeriod05;
    }

    public void setPercentagePeriod05(Double percentagePeriod05) {
        this.percentagePeriod05 = percentagePeriod05;
    }

    public Double getPercentagePeriod06() {
        return percentagePeriod06;
    }

    public void setPercentagePeriod06(Double percentagePeriod06) {
        this.percentagePeriod06 = percentagePeriod06;
    }

    public Double getPercentagePeriod07() {
        return percentagePeriod07;
    }

    public void setPercentagePeriod07(Double percentagePeriod07) {
        this.percentagePeriod07 = percentagePeriod07;
    }

    public Double getPercentagePeriod08() {
        return percentagePeriod08;
    }

    public void setPercentagePeriod08(Double percentagePeriod08) {
        this.percentagePeriod08 = percentagePeriod08;
    }

    public Double getPercentagePeriod09() {
        return percentagePeriod09;
    }

    public void setPercentagePeriod09(Double percentagePeriod09) {
        this.percentagePeriod09 = percentagePeriod09;
    }

    public Double getPercentagePeriod10() {
        return percentagePeriod10;
    }

    public void setPercentagePeriod10(Double percentagePeriod10) {
        this.percentagePeriod10 = percentagePeriod10;
    }

    public Double getPercentagePeriod11() {
        return percentagePeriod11;
    }

    public void setPercentagePeriod11(Double percentagePeriod11) {
        this.percentagePeriod11 = percentagePeriod11;
    }

    public Double getPercentagePeriod12() {
        return percentagePeriod12;
    }

    public void setPercentagePeriod12(Double percentagePeriod12) {
        this.percentagePeriod12 = percentagePeriod12;
    }

    public Double getPercentagePeriod13() {
        return percentagePeriod13;
    }

    public void setPercentagePeriod13(Double percentagePeriod13) {
        this.percentagePeriod13 = percentagePeriod13;
    }

    public Double getPercentagePeriod14() {
        return percentagePeriod14;
    }

    public void setPercentagePeriod14(Double percentagePeriod14) {
        this.percentagePeriod14 = percentagePeriod14;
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
        if (!(object instanceof DepreciationPeriodSpreadRules)) {
            return false;
        }
        DepreciationPeriodSpreadRules other = (DepreciationPeriodSpreadRules) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.DepreciationPeriodSpreadRules[ id=" + id + " ]";
    }
    
}
