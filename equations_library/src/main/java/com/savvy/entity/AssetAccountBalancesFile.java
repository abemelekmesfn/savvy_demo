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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "asset_account_balances_file")
@NamedQueries({
    @NamedQuery(name = "AssetAccountBalancesFile.findAll", query = "SELECT a FROM AssetAccountBalancesFile a"),
    @NamedQuery(name = "AssetAccountBalancesFile.findById", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.id = :id"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAccountId", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.accountId = :accountId"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByCentury", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.century = :century"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByFiscalYear", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.fiscalYear = :fiscalYear"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByFiscalQuarter", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.fiscalQuarter = :fiscalQuarter"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByLedgerTypes", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.ledgerTypes = :ledgerTypes"),
    @NamedQuery(name = "AssetAccountBalancesFile.findBySubledgerGL", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.subledgerGL = :subledgerGL"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByCompany", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.company = :company"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountBeginningBalancePyeForward", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountBeginningBalancePyeForward = :amountBeginningBalancePyeForward"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting01", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting01 = :amountNetPosting01"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting02", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting02 = :amountNetPosting02"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting03", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting03 = :amountNetPosting03"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting04", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting04 = :amountNetPosting04"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting05", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting05 = :amountNetPosting05"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting06", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting06 = :amountNetPosting06"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting07", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting07 = :amountNetPosting07"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting08", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting08 = :amountNetPosting08"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting09", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting09 = :amountNetPosting09"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting10", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting10 = :amountNetPosting10"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting11", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting11 = :amountNetPosting11"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting12", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting12 = :amountNetPosting12"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting13", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting13 = :amountNetPosting13"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountNetPosting14", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountNetPosting14 = :amountNetPosting14"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountPriorYearNetPostings", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountPriorYearNetPostings = :amountPriorYearNetPostings"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountWeekToDate", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountWeekToDate = :amountWeekToDate"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountOriginalBeginningBudget", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountOriginalBeginningBudget = :amountOriginalBeginningBudget"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountMemoBudgetChanges", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountMemoBudgetChanges = :amountMemoBudgetChanges"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByPercentComplete", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.percentComplete = :percentComplete"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAmountMemoCommitmentChanges", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.amountMemoCommitmentChanges = :amountMemoCommitmentChanges"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByBudgetRequested", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.budgetRequested = :budgetRequested"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByBudgetApproved", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.budgetApproved = :budgetApproved"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByBusinessUnit", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.businessUnit = :businessUnit"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByObjectAccount", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.objectAccount = :objectAccount"),
    @NamedQuery(name = "AssetAccountBalancesFile.findBySubsidiary", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.subsidiary = :subsidiary"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByLifeMonths", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.lifeMonths = :lifeMonths"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByDepreciationMethod", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.depreciationMethod = :depreciationMethod"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByDepreciationInformation", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.depreciationInformation = :depreciationInformation"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByMethodPercentage", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.methodPercentage = :methodPercentage"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByComputationMethod", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.computationMethod = :computationMethod"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByDateDepreciationStarted", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.dateDepreciationStarted = :dateDepreciationStarted"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByUserId", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.userId = :userId"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByDateLastChanged", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.dateLastChanged = :dateLastChanged"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByProgramId", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.programId = :programId"),
    @NamedQuery(name = "AssetAccountBalancesFile.findBySubledgerType", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.subledgerType = :subledgerType"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByCurrencyCodeFrom", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.currencyCodeFrom = :currencyCodeFrom"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByDateUpdated", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.dateUpdated = :dateUpdated"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByWorkStationId", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.workStationId = :workStationId"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByTimeLastUpdated", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.timeLastUpdated = :timeLastUpdated"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByAssetAccountType", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.assetAccountType = :assetAccountType"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByDepreciationCalculationFlag", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.depreciationCalculationFlag = :depreciationCalculationFlag"),
    @NamedQuery(name = "AssetAccountBalancesFile.findByCostBalanceCrossReference", query = "SELECT a FROM AssetAccountBalancesFile a WHERE a.costBalanceCrossReference = :costBalanceCrossReference")})
public class AssetAccountBalancesFile implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "account_id")
    private Integer accountId;
    @Column(name = "century")
    private Integer century;
    @Column(name = "fiscal_year")
    private Integer fiscalYear;
    @Column(name = "fiscal_quarter")
    private Integer fiscalQuarter;
    @Column(name = "ledger_types")
    private Integer ledgerTypes;
    @Size(max = 8)
    @Column(name = "subledger_GL")
    private String subledgerGL;
    @Column(name = "company")
    private Integer company;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "amount_beginning_balance_pye_forward")
    private Double amountBeginningBalancePyeForward;
    @Column(name = "amount_net_posting_01")
    private Double amountNetPosting01;
    @Column(name = "amount_net_posting_02")
    private Double amountNetPosting02;
    @Column(name = "amount_net_posting_03")
    private Double amountNetPosting03;
    @Column(name = "amount_net_posting_04")
    private Double amountNetPosting04;
    @Column(name = "amount_net_posting_05")
    private Double amountNetPosting05;
    @Column(name = "amount_net_posting_06")
    private Double amountNetPosting06;
    @Column(name = "amount_net_posting_07")
    private Double amountNetPosting07;
    @Column(name = "amount_net_posting_08")
    private Double amountNetPosting08;
    @Column(name = "amount_net_posting_09")
    private Double amountNetPosting09;
    @Column(name = "amount_net_posting_10")
    private Double amountNetPosting10;
    @Column(name = "amount_net_posting_11")
    private Double amountNetPosting11;
    @Column(name = "amount_net_posting_12")
    private Double amountNetPosting12;
    @Column(name = "amount_net_posting_13")
    private Double amountNetPosting13;
    @Column(name = "amount_net_posting_14")
    private Double amountNetPosting14;
    @Column(name = "amount_prior_year_net_postings")
    private Double amountPriorYearNetPostings;
    @Column(name = "amount_week_to_date")
    private Double amountWeekToDate;
    @Column(name = "amount_original_beginning_budget")
    private Double amountOriginalBeginningBudget;
    @Column(name = "amount_memo_budget_changes")
    private Double amountMemoBudgetChanges;
    @Column(name = "percent_complete")
    private Double percentComplete;
    @Column(name = "amount_memo_commitment_changes")
    private Double amountMemoCommitmentChanges;
    @Column(name = "budget_requested")
    private Double budgetRequested;
    @Column(name = "budget_approved")
    private Double budgetApproved;
    @Column(name = "business_unit")
    private Integer businessUnit;
    @Size(max = 25)
    @Column(name = "object_account")
    private String objectAccount;
    @Size(max = 45)
    @Column(name = "subsidiary")
    private String subsidiary;
    @Column(name = "life_months")
    private Integer lifeMonths;
    @Column(name = "depreciation_method")
    private Integer depreciationMethod;
    @Column(name = "depreciation_information")
    private Integer depreciationInformation;
    @Column(name = "method_percentage")
    private Double methodPercentage;
    @Column(name = "computation_method")
    private Integer computationMethod;
    @Column(name = "date_depreciation_started")
    @Temporal(TemporalType.DATE)
    private Date dateDepreciationStarted;
    @Size(max = 255)
    @Column(name = "user_id")
    private String userId;
    @Column(name = "date_last_changed")
    @Temporal(TemporalType.DATE)
    private Date dateLastChanged;
    @Size(max = 10)
    @Column(name = "program_id")
    private String programId;
    @Column(name = "subledger_type")
    private Integer subledgerType;
    @Column(name = "currency_code_from")
    private Integer currencyCodeFrom;
    @Column(name = "date_updated")
    @Temporal(TemporalType.DATE)
    private Date dateUpdated;
    @Size(max = 10)
    @Column(name = "work_station_id")
    private String workStationId;
    @Column(name = "time_last_updated")
    @Temporal(TemporalType.TIME)
    private Date timeLastUpdated;
    @Column(name = "asset_account_type")
    private Integer assetAccountType;
    @Column(name = "depreciation_calculation_flag")
    private Character depreciationCalculationFlag;
    @Column(name = "cost_balance_cross_reference")
    private Integer costBalanceCrossReference;
    @JoinColumn(name = "asset_item_number", referencedColumnName = "id")
    @ManyToOne
    private AssetMasterFile assetItemNumber;
    @JoinColumn(name = "schedule_no_method", referencedColumnName = "id")
    @ManyToOne
    private UnitsOfProductionScheduleMasterFile scheduleNoMethod;
    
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

    public AssetAccountBalancesFile() {
    }

    public AssetAccountBalancesFile(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAccountId() {
        return accountId;
    }

    public void setAccountId(Integer accountId) {
        this.accountId = accountId;
    }

    public Integer getCentury() {
        return century;
    }

    public void setCentury(Integer century) {
        this.century = century;
    }

    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public Integer getFiscalQuarter() {
        return fiscalQuarter;
    }

    public void setFiscalQuarter(Integer fiscalQuarter) {
        this.fiscalQuarter = fiscalQuarter;
    }

    public Integer getLedgerTypes() {
        return ledgerTypes;
    }

    public void setLedgerTypes(Integer ledgerTypes) {
        this.ledgerTypes = ledgerTypes;
    }

    public String getSubledgerGL() {
        return subledgerGL;
    }

    public void setSubledgerGL(String subledgerGL) {
        this.subledgerGL = subledgerGL;
    }

    public Integer getCompany() {
        return company;
    }

    public void setCompany(Integer company) {
        this.company = company;
    }

    public Double getAmountBeginningBalancePyeForward() {
        return amountBeginningBalancePyeForward;
    }

    public void setAmountBeginningBalancePyeForward(Double amountBeginningBalancePyeForward) {
        this.amountBeginningBalancePyeForward = amountBeginningBalancePyeForward;
    }

    public Double getAmountNetPosting01() {
        return amountNetPosting01;
    }

    public void setAmountNetPosting01(Double amountNetPosting01) {
        this.amountNetPosting01 = amountNetPosting01;
    }

    public Double getAmountNetPosting02() {
        return amountNetPosting02;
    }

    public void setAmountNetPosting02(Double amountNetPosting02) {
        this.amountNetPosting02 = amountNetPosting02;
    }

    public Double getAmountNetPosting03() {
        return amountNetPosting03;
    }

    public void setAmountNetPosting03(Double amountNetPosting03) {
        this.amountNetPosting03 = amountNetPosting03;
    }

    public Double getAmountNetPosting04() {
        return amountNetPosting04;
    }

    public void setAmountNetPosting04(Double amountNetPosting04) {
        this.amountNetPosting04 = amountNetPosting04;
    }

    public Double getAmountNetPosting05() {
        return amountNetPosting05;
    }

    public void setAmountNetPosting05(Double amountNetPosting05) {
        this.amountNetPosting05 = amountNetPosting05;
    }

    public Double getAmountNetPosting06() {
        return amountNetPosting06;
    }

    public void setAmountNetPosting06(Double amountNetPosting06) {
        this.amountNetPosting06 = amountNetPosting06;
    }

    public Double getAmountNetPosting07() {
        return amountNetPosting07;
    }

    public void setAmountNetPosting07(Double amountNetPosting07) {
        this.amountNetPosting07 = amountNetPosting07;
    }

    public Double getAmountNetPosting08() {
        return amountNetPosting08;
    }

    public void setAmountNetPosting08(Double amountNetPosting08) {
        this.amountNetPosting08 = amountNetPosting08;
    }

    public Double getAmountNetPosting09() {
        return amountNetPosting09;
    }

    public void setAmountNetPosting09(Double amountNetPosting09) {
        this.amountNetPosting09 = amountNetPosting09;
    }

    public Double getAmountNetPosting10() {
        return amountNetPosting10;
    }

    public void setAmountNetPosting10(Double amountNetPosting10) {
        this.amountNetPosting10 = amountNetPosting10;
    }

    public Double getAmountNetPosting11() {
        return amountNetPosting11;
    }

    public void setAmountNetPosting11(Double amountNetPosting11) {
        this.amountNetPosting11 = amountNetPosting11;
    }

    public Double getAmountNetPosting12() {
        return amountNetPosting12;
    }

    public void setAmountNetPosting12(Double amountNetPosting12) {
        this.amountNetPosting12 = amountNetPosting12;
    }

    public Double getAmountNetPosting13() {
        return amountNetPosting13;
    }

    public void setAmountNetPosting13(Double amountNetPosting13) {
        this.amountNetPosting13 = amountNetPosting13;
    }

    public Double getAmountNetPosting14() {
        return amountNetPosting14;
    }

    public void setAmountNetPosting14(Double amountNetPosting14) {
        this.amountNetPosting14 = amountNetPosting14;
    }

    public Double getAmountPriorYearNetPostings() {
        return amountPriorYearNetPostings;
    }

    public void setAmountPriorYearNetPostings(Double amountPriorYearNetPostings) {
        this.amountPriorYearNetPostings = amountPriorYearNetPostings;
    }

    public Double getAmountWeekToDate() {
        return amountWeekToDate;
    }

    public void setAmountWeekToDate(Double amountWeekToDate) {
        this.amountWeekToDate = amountWeekToDate;
    }

    public Double getAmountOriginalBeginningBudget() {
        return amountOriginalBeginningBudget;
    }

    public void setAmountOriginalBeginningBudget(Double amountOriginalBeginningBudget) {
        this.amountOriginalBeginningBudget = amountOriginalBeginningBudget;
    }

    public Double getAmountMemoBudgetChanges() {
        return amountMemoBudgetChanges;
    }

    public void setAmountMemoBudgetChanges(Double amountMemoBudgetChanges) {
        this.amountMemoBudgetChanges = amountMemoBudgetChanges;
    }

    public Double getPercentComplete() {
        return percentComplete;
    }

    public void setPercentComplete(Double percentComplete) {
        this.percentComplete = percentComplete;
    }

    public Double getAmountMemoCommitmentChanges() {
        return amountMemoCommitmentChanges;
    }

    public void setAmountMemoCommitmentChanges(Double amountMemoCommitmentChanges) {
        this.amountMemoCommitmentChanges = amountMemoCommitmentChanges;
    }

    public Double getBudgetRequested() {
        return budgetRequested;
    }

    public void setBudgetRequested(Double budgetRequested) {
        this.budgetRequested = budgetRequested;
    }

    public Double getBudgetApproved() {
        return budgetApproved;
    }

    public void setBudgetApproved(Double budgetApproved) {
        this.budgetApproved = budgetApproved;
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

    public Integer getLifeMonths() {
        return lifeMonths;
    }

    public void setLifeMonths(Integer lifeMonths) {
        this.lifeMonths = lifeMonths;
    }

    public Integer getDepreciationMethod() {
        return depreciationMethod;
    }

    public void setDepreciationMethod(Integer depreciationMethod) {
        this.depreciationMethod = depreciationMethod;
    }

    public Integer getDepreciationInformation() {
        return depreciationInformation;
    }

    public void setDepreciationInformation(Integer depreciationInformation) {
        this.depreciationInformation = depreciationInformation;
    }

    public Double getMethodPercentage() {
        return methodPercentage;
    }

    public void setMethodPercentage(Double methodPercentage) {
        this.methodPercentage = methodPercentage;
    }

    public Integer getComputationMethod() {
        return computationMethod;
    }

    public void setComputationMethod(Integer computationMethod) {
        this.computationMethod = computationMethod;
    }

    public Date getDateDepreciationStarted() {
        return dateDepreciationStarted;
    }

    public void setDateDepreciationStarted(Date dateDepreciationStarted) {
        this.dateDepreciationStarted = dateDepreciationStarted;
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

    public Integer getSubledgerType() {
        return subledgerType;
    }

    public void setSubledgerType(Integer subledgerType) {
        this.subledgerType = subledgerType;
    }

    public Integer getCurrencyCodeFrom() {
        return currencyCodeFrom;
    }

    public void setCurrencyCodeFrom(Integer currencyCodeFrom) {
        this.currencyCodeFrom = currencyCodeFrom;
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

    public Integer getAssetAccountType() {
        return assetAccountType;
    }

    public void setAssetAccountType(Integer assetAccountType) {
        this.assetAccountType = assetAccountType;
    }

    public Character getDepreciationCalculationFlag() {
        return depreciationCalculationFlag;
    }

    public void setDepreciationCalculationFlag(Character depreciationCalculationFlag) {
        this.depreciationCalculationFlag = depreciationCalculationFlag;
    }

    public Integer getCostBalanceCrossReference() {
        return costBalanceCrossReference;
    }

    public void setCostBalanceCrossReference(Integer costBalanceCrossReference) {
        this.costBalanceCrossReference = costBalanceCrossReference;
    }

    public AssetMasterFile getAssetItemNumber() {
        return assetItemNumber;
    }

    public void setAssetItemNumber(AssetMasterFile assetItemNumber) {
        this.assetItemNumber = assetItemNumber;
    }

    public UnitsOfProductionScheduleMasterFile getScheduleNoMethod() {
        return scheduleNoMethod;
    }

    public void setScheduleNoMethod(UnitsOfProductionScheduleMasterFile scheduleNoMethod) {
        this.scheduleNoMethod = scheduleNoMethod;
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
        if (!(object instanceof AssetAccountBalancesFile)) {
            return false;
        }
        AssetAccountBalancesFile other = (AssetAccountBalancesFile) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.AssetAccountBalancesFile[ id=" + id + " ]";
    }
    
}
