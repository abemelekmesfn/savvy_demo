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
@Table(name = "depreciation_formulas")
@NamedQueries({
    @NamedQuery(name = "DepreciationFormulas.findAll", query = "SELECT d FROM DepreciationFormulas d"),
    @NamedQuery(name = "DepreciationFormulas.findById", query = "SELECT d FROM DepreciationFormulas d WHERE d.id = :id"),
    @NamedQuery(name = "DepreciationFormulas.findByFormulaId", query = "SELECT d FROM DepreciationFormulas d WHERE d.formulaId = :formulaId"),
    @NamedQuery(name = "DepreciationFormulas.findByDescription", query = "SELECT d FROM DepreciationFormulas d WHERE d.description = :description"),
    @NamedQuery(name = "DepreciationFormulas.findByDescription2", query = "SELECT d FROM DepreciationFormulas d WHERE d.description2 = :description2"),
    @NamedQuery(name = "DepreciationFormulas.findByColumnHeading1", query = "SELECT d FROM DepreciationFormulas d WHERE d.columnHeading1 = :columnHeading1"),
    @NamedQuery(name = "DepreciationFormulas.findByColumnHeading2", query = "SELECT d FROM DepreciationFormulas d WHERE d.columnHeading2 = :columnHeading2"),
    @NamedQuery(name = "DepreciationFormulas.findByFormula", query = "SELECT d FROM DepreciationFormulas d WHERE d.formula = :formula"),
    @NamedQuery(name = "DepreciationFormulas.findByDecimalPositions", query = "SELECT d FROM DepreciationFormulas d WHERE d.decimalPositions = :decimalPositions"),
    @NamedQuery(name = "DepreciationFormulas.findByDepreciationFormulaAmount", query = "SELECT d FROM DepreciationFormulas d WHERE d.depreciationFormulaAmount = :depreciationFormulaAmount"),
    @NamedQuery(name = "DepreciationFormulas.findByDataItemGlossary", query = "SELECT d FROM DepreciationFormulas d WHERE d.dataItemGlossary = :dataItemGlossary"),
    @NamedQuery(name = "DepreciationFormulas.findByDateLastChanged", query = "SELECT d FROM DepreciationFormulas d WHERE d.dateLastChanged = :dateLastChanged"),
    @NamedQuery(name = "DepreciationFormulas.findByEditDisable", query = "SELECT d FROM DepreciationFormulas d WHERE d.editDisable = :editDisable"),
    @NamedQuery(name = "DepreciationFormulas.findByUserId", query = "SELECT d FROM DepreciationFormulas d WHERE d.userId = :userId"),
    @NamedQuery(name = "DepreciationFormulas.findByProgramId", query = "SELECT d FROM DepreciationFormulas d WHERE d.programId = :programId"),
    @NamedQuery(name = "DepreciationFormulas.findByDateUpdated", query = "SELECT d FROM DepreciationFormulas d WHERE d.dateUpdated = :dateUpdated"),
    @NamedQuery(name = "DepreciationFormulas.findByWorkStationId", query = "SELECT d FROM DepreciationFormulas d WHERE d.workStationId = :workStationId"),
    @NamedQuery(name = "DepreciationFormulas.findByTimeLastUpdated", query = "SELECT d FROM DepreciationFormulas d WHERE d.timeLastUpdated = :timeLastUpdated"),
    @NamedQuery(name = "DepreciationFormulas.findByEditCode", query = "SELECT d FROM DepreciationFormulas d WHERE d.editCode = :editCode"),
    @NamedQuery(name = "DepreciationFormulas.findByDigitPrecision", query = "SELECT d FROM DepreciationFormulas d WHERE d.digitPrecision = :digitPrecision")})
public class DepreciationFormulas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Size(max = 3)
    @Column(name = "formula_id")
    private String formulaId;
    @Size(max = 30)
    @Column(name = "description")
    private String description;
    @Size(max = 30)
    @Column(name = "description_2")
    private String description2;
    @Size(max = 11)
    @Column(name = "column_heading_1")
    private String columnHeading1;
    @Size(max = 11)
    @Column(name = "column_heading_2")
    private String columnHeading2;
    @Size(max = 40)
    @Column(name = "formula")
    private String formula;
    @Column(name = "decimal_positions")
    private Integer decimalPositions;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "depreciation_formula_amount")
    private Double depreciationFormulaAmount;
    @Size(max = 10)
    @Column(name = "data_item_glossary")
    private String dataItemGlossary;
    @Column(name = "date_last_changed")
    @Temporal(TemporalType.DATE)
    private Date dateLastChanged;
    @Column(name = "edit_disable")
    private Character editDisable;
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
    @Column(name = "edit_code")
    private Integer editCode;
    @Column(name = "digit_precision")
    private Integer digitPrecision;
    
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

    public DepreciationFormulas() {
    }

    public DepreciationFormulas(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFormulaId() {
        return formulaId;
    }

    public void setFormulaId(String formulaId) {
        this.formulaId = formulaId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription2() {
        return description2;
    }

    public void setDescription2(String description2) {
        this.description2 = description2;
    }

    public String getColumnHeading1() {
        return columnHeading1;
    }

    public void setColumnHeading1(String columnHeading1) {
        this.columnHeading1 = columnHeading1;
    }

    public String getColumnHeading2() {
        return columnHeading2;
    }

    public void setColumnHeading2(String columnHeading2) {
        this.columnHeading2 = columnHeading2;
    }

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public Integer getDecimalPositions() {
        return decimalPositions;
    }

    public void setDecimalPositions(Integer decimalPositions) {
        this.decimalPositions = decimalPositions;
    }

    public Double getDepreciationFormulaAmount() {
        return depreciationFormulaAmount;
    }

    public void setDepreciationFormulaAmount(Double depreciationFormulaAmount) {
        this.depreciationFormulaAmount = depreciationFormulaAmount;
    }

    public String getDataItemGlossary() {
        return dataItemGlossary;
    }

    public void setDataItemGlossary(String dataItemGlossary) {
        this.dataItemGlossary = dataItemGlossary;
    }

    public Date getDateLastChanged() {
        return dateLastChanged;
    }

    public void setDateLastChanged(Date dateLastChanged) {
        this.dateLastChanged = dateLastChanged;
    }

    public Character getEditDisable() {
        return editDisable;
    }

    public void setEditDisable(Character editDisable) {
        this.editDisable = editDisable;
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

    public Integer getEditCode() {
        return editCode;
    }

    public void setEditCode(Integer editCode) {
        this.editCode = editCode;
    }

    public Integer getDigitPrecision() {
        return digitPrecision;
    }

    public void setDigitPrecision(Integer digitPrecision) {
        this.digitPrecision = digitPrecision;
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
        if (!(object instanceof DepreciationFormulas)) {
            return false;
        }
        DepreciationFormulas other = (DepreciationFormulas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.DepreciationFormulas[ id=" + id + " ]";
    }
    
}
