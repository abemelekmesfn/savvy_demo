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
@Table(name = "asset_master_file")
@NamedQueries({
    @NamedQuery(name = "AssetMasterFile.findAll", query = "SELECT a FROM AssetMasterFile a"),
    @NamedQuery(name = "AssetMasterFile.findById", query = "SELECT a FROM AssetMasterFile a WHERE a.id = :id"),
    @NamedQuery(name = "AssetMasterFile.findByCompanyNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.companyNumber = :companyNumber"),
    @NamedQuery(name = "AssetMasterFile.findByAssetItemNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.assetItemNumber = :assetItemNumber"),
    @NamedQuery(name = "AssetMasterFile.findByUnitOrTagNumberUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.unitOrTagNumberUdc = :unitOrTagNumberUdc"),
    @NamedQuery(name = "AssetMasterFile.findByParentNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.parentNumber = :parentNumber"),
    @NamedQuery(name = "AssetMasterFile.findBySerialNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.serialNumber = :serialNumber"),
    @NamedQuery(name = "AssetMasterFile.findBySequenceNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.sequenceNumber = :sequenceNumber"),
    @NamedQuery(name = "AssetMasterFile.findByMajorAccountingClassUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.majorAccountingClassUdc = :majorAccountingClassUdc"),
    @NamedQuery(name = "AssetMasterFile.findByMajorEquipmentClassUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.majorEquipmentClassUdc = :majorEquipmentClassUdc"),
    @NamedQuery(name = "AssetMasterFile.findByManufacturerUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.manufacturerUdc = :manufacturerUdc"),
    @NamedQuery(name = "AssetMasterFile.findByModelYearUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.modelYearUdc = :modelYearUdc"),
    @NamedQuery(name = "AssetMasterFile.findByUsageMilesOrHoursUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.usageMilesOrHoursUdc = :usageMilesOrHoursUdc"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode6", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode6 = :categoryCode6"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode7", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode7 = :categoryCode7"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode8", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode8 = :categoryCode8"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode9", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode9 = :categoryCode9"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode10", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode10 = :categoryCode10"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode11", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode11 = :categoryCode11"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode12", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode12 = :categoryCode12"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode13", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode13 = :categoryCode13"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode14", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode14 = :categoryCode14"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode15", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode15 = :categoryCode15"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode16", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode16 = :categoryCode16"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode17", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode17 = :categoryCode17"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode18", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode18 = :categoryCode18"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode19", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode19 = :categoryCode19"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode20", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode20 = :categoryCode20"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode21", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode21 = :categoryCode21"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode22", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode22 = :categoryCode22"),
    @NamedQuery(name = "AssetMasterFile.findByCategoryCode23", query = "SELECT a FROM AssetMasterFile a WHERE a.categoryCode23 = :categoryCode23"),
    @NamedQuery(name = "AssetMasterFile.findByBusinessUnit", query = "SELECT a FROM AssetMasterFile a WHERE a.businessUnit = :businessUnit"),
    @NamedQuery(name = "AssetMasterFile.findByDescription", query = "SELECT a FROM AssetMasterFile a WHERE a.description = :description"),
    @NamedQuery(name = "AssetMasterFile.findByDescription02", query = "SELECT a FROM AssetMasterFile a WHERE a.description02 = :description02"),
    @NamedQuery(name = "AssetMasterFile.findByDescription03", query = "SELECT a FROM AssetMasterFile a WHERE a.description03 = :description03"),
    @NamedQuery(name = "AssetMasterFile.findByDescriptionCompressed", query = "SELECT a FROM AssetMasterFile a WHERE a.descriptionCompressed = :descriptionCompressed"),
    @NamedQuery(name = "AssetMasterFile.findByDateAcquired", query = "SELECT a FROM AssetMasterFile a WHERE a.dateAcquired = :dateAcquired"),
    @NamedQuery(name = "AssetMasterFile.findByDateDisposedOrRetired", query = "SELECT a FROM AssetMasterFile a WHERE a.dateDisposedOrRetired = :dateDisposedOrRetired"),
    @NamedQuery(name = "AssetMasterFile.findByEquipmentStatusUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.equipmentStatusUdc = :equipmentStatusUdc"),
    @NamedQuery(name = "AssetMasterFile.findByNewOrUsedOnAcquisitionUdc", query = "SELECT a FROM AssetMasterFile a WHERE a.newOrUsedOnAcquisitionUdc = :newOrUsedOnAcquisitionUdc"),
    @NamedQuery(name = "AssetMasterFile.findByAmountEstimatedSalvageValue", query = "SELECT a FROM AssetMasterFile a WHERE a.amountEstimatedSalvageValue = :amountEstimatedSalvageValue"),
    @NamedQuery(name = "AssetMasterFile.findByAmountReplacementCost", query = "SELECT a FROM AssetMasterFile a WHERE a.amountReplacementCost = :amountReplacementCost"),
    @NamedQuery(name = "AssetMasterFile.findByAmountLastYearsReplacementCost", query = "SELECT a FROM AssetMasterFile a WHERE a.amountLastYearsReplacementCost = :amountLastYearsReplacementCost"),
    @NamedQuery(name = "AssetMasterFile.findByAssetCostAccBu", query = "SELECT a FROM AssetMasterFile a WHERE a.assetCostAccBu = :assetCostAccBu"),
    @NamedQuery(name = "AssetMasterFile.findByAssetCostAccObject", query = "SELECT a FROM AssetMasterFile a WHERE a.assetCostAccObject = :assetCostAccObject"),
    @NamedQuery(name = "AssetMasterFile.findByAssetCostAccSubsidiary", query = "SELECT a FROM AssetMasterFile a WHERE a.assetCostAccSubsidiary = :assetCostAccSubsidiary"),
    @NamedQuery(name = "AssetMasterFile.findByAccumulatedDepreciationAccBu", query = "SELECT a FROM AssetMasterFile a WHERE a.accumulatedDepreciationAccBu = :accumulatedDepreciationAccBu"),
    @NamedQuery(name = "AssetMasterFile.findByAccumulatedDepreciationAccObjct", query = "SELECT a FROM AssetMasterFile a WHERE a.accumulatedDepreciationAccObjct = :accumulatedDepreciationAccObjct"),
    @NamedQuery(name = "AssetMasterFile.findByAccumulatedDepreciationAccSub", query = "SELECT a FROM AssetMasterFile a WHERE a.accumulatedDepreciationAccSub = :accumulatedDepreciationAccSub"),
    @NamedQuery(name = "AssetMasterFile.findByDepreciationExpenseBu", query = "SELECT a FROM AssetMasterFile a WHERE a.depreciationExpenseBu = :depreciationExpenseBu"),
    @NamedQuery(name = "AssetMasterFile.findByDepreciationExpenseObject", query = "SELECT a FROM AssetMasterFile a WHERE a.depreciationExpenseObject = :depreciationExpenseObject"),
    @NamedQuery(name = "AssetMasterFile.findByDepreciationExpenseSubsidiary", query = "SELECT a FROM AssetMasterFile a WHERE a.depreciationExpenseSubsidiary = :depreciationExpenseSubsidiary"),
    @NamedQuery(name = "AssetMasterFile.findByAssetRevenueBu", query = "SELECT a FROM AssetMasterFile a WHERE a.assetRevenueBu = :assetRevenueBu"),
    @NamedQuery(name = "AssetMasterFile.findByAssetRevenueObject", query = "SELECT a FROM AssetMasterFile a WHERE a.assetRevenueObject = :assetRevenueObject"),
    @NamedQuery(name = "AssetMasterFile.findByAssetRevenueSubsidiary", query = "SELECT a FROM AssetMasterFile a WHERE a.assetRevenueSubsidiary = :assetRevenueSubsidiary"),
    @NamedQuery(name = "AssetMasterFile.findByDisposalAcccumulatedDepreciationBu", query = "SELECT a FROM AssetMasterFile a WHERE a.disposalAcccumulatedDepreciationBu = :disposalAcccumulatedDepreciationBu"),
    @NamedQuery(name = "AssetMasterFile.findByDisposalAccumulatedDepreciationObj", query = "SELECT a FROM AssetMasterFile a WHERE a.disposalAccumulatedDepreciationObj = :disposalAccumulatedDepreciationObj"),
    @NamedQuery(name = "AssetMasterFile.findByDisposalAccumulatedDepreciationSub", query = "SELECT a FROM AssetMasterFile a WHERE a.disposalAccumulatedDepreciationSub = :disposalAccumulatedDepreciationSub"),
    @NamedQuery(name = "AssetMasterFile.findByAssetItemCurrentQuantity", query = "SELECT a FROM AssetMasterFile a WHERE a.assetItemCurrentQuantity = :assetItemCurrentQuantity"),
    @NamedQuery(name = "AssetMasterFile.findByAssetItemOriginalQuantity", query = "SELECT a FROM AssetMasterFile a WHERE a.assetItemOriginalQuantity = :assetItemOriginalQuantity"),
    @NamedQuery(name = "AssetMasterFile.findByTaxEntityAdr", query = "SELECT a FROM AssetMasterFile a WHERE a.taxEntityAdr = :taxEntityAdr"),
    @NamedQuery(name = "AssetMasterFile.findByAmountInvestmentTaxCredit", query = "SELECT a FROM AssetMasterFile a WHERE a.amountInvestmentTaxCredit = :amountInvestmentTaxCredit"),
    @NamedQuery(name = "AssetMasterFile.findByAmountInvestmentTaxCreditPye", query = "SELECT a FROM AssetMasterFile a WHERE a.amountInvestmentTaxCreditPye = :amountInvestmentTaxCreditPye"),
    @NamedQuery(name = "AssetMasterFile.findByFinancingMethod", query = "SELECT a FROM AssetMasterFile a WHERE a.financingMethod = :financingMethod"),
    @NamedQuery(name = "AssetMasterFile.findByItcOwned", query = "SELECT a FROM AssetMasterFile a WHERE a.itcOwned = :itcOwned"),
    @NamedQuery(name = "AssetMasterFile.findByPurchaseOption", query = "SELECT a FROM AssetMasterFile a WHERE a.purchaseOption = :purchaseOption"),
    @NamedQuery(name = "AssetMasterFile.findByAmountPurchaseOptionPrice", query = "SELECT a FROM AssetMasterFile a WHERE a.amountPurchaseOptionPrice = :amountPurchaseOptionPrice"),
    @NamedQuery(name = "AssetMasterFile.findByPurchaseOptionCreditPercentage", query = "SELECT a FROM AssetMasterFile a WHERE a.purchaseOptionCreditPercentage = :purchaseOptionCreditPercentage"),
    @NamedQuery(name = "AssetMasterFile.findByAmountPurchaseOptionMaximumCredit", query = "SELECT a FROM AssetMasterFile a WHERE a.amountPurchaseOptionMaximumCredit = :amountPurchaseOptionMaximumCredit"),
    @NamedQuery(name = "AssetMasterFile.findByAddressNumberLessor", query = "SELECT a FROM AssetMasterFile a WHERE a.addressNumberLessor = :addressNumberLessor"),
    @NamedQuery(name = "AssetMasterFile.findByDateContract", query = "SELECT a FROM AssetMasterFile a WHERE a.dateContract = :dateContract"),
    @NamedQuery(name = "AssetMasterFile.findByDateExpired", query = "SELECT a FROM AssetMasterFile a WHERE a.dateExpired = :dateExpired"),
    @NamedQuery(name = "AssetMasterFile.findByAmountMonthlyPayment", query = "SELECT a FROM AssetMasterFile a WHERE a.amountMonthlyPayment = :amountMonthlyPayment"),
    @NamedQuery(name = "AssetMasterFile.findByNameRemark", query = "SELECT a FROM AssetMasterFile a WHERE a.nameRemark = :nameRemark"),
    @NamedQuery(name = "AssetMasterFile.findByAdditionalRemark", query = "SELECT a FROM AssetMasterFile a WHERE a.additionalRemark = :additionalRemark"),
    @NamedQuery(name = "AssetMasterFile.findByInsurancePolicyNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.insurancePolicyNumber = :insurancePolicyNumber"),
    @NamedQuery(name = "AssetMasterFile.findByInsuranceCompany", query = "SELECT a FROM AssetMasterFile a WHERE a.insuranceCompany = :insuranceCompany"),
    @NamedQuery(name = "AssetMasterFile.findByPolicyRenewalMonth", query = "SELECT a FROM AssetMasterFile a WHERE a.policyRenewalMonth = :policyRenewalMonth"),
    @NamedQuery(name = "AssetMasterFile.findByAmountInsurancePremium", query = "SELECT a FROM AssetMasterFile a WHERE a.amountInsurancePremium = :amountInsurancePremium"),
    @NamedQuery(name = "AssetMasterFile.findByAmountInsuranceValue", query = "SELECT a FROM AssetMasterFile a WHERE a.amountInsuranceValue = :amountInsuranceValue"),
    @NamedQuery(name = "AssetMasterFile.findByInsuranceValueIndex", query = "SELECT a FROM AssetMasterFile a WHERE a.insuranceValueIndex = :insuranceValueIndex"),
    @NamedQuery(name = "AssetMasterFile.findByUserId", query = "SELECT a FROM AssetMasterFile a WHERE a.userId = :userId"),
    @NamedQuery(name = "AssetMasterFile.findByDateLastChanged", query = "SELECT a FROM AssetMasterFile a WHERE a.dateLastChanged = :dateLastChanged"),
    @NamedQuery(name = "AssetMasterFile.findByBusinessUnitlocation", query = "SELECT a FROM AssetMasterFile a WHERE a.businessUnitlocation = :businessUnitlocation"),
    @NamedQuery(name = "AssetMasterFile.findByProgramOd", query = "SELECT a FROM AssetMasterFile a WHERE a.programOd = :programOd"),
    @NamedQuery(name = "AssetMasterFile.findByDateBeginningEffective", query = "SELECT a FROM AssetMasterFile a WHERE a.dateBeginningEffective = :dateBeginningEffective"),
    @NamedQuery(name = "AssetMasterFile.findByDateExpectedReturn", query = "SELECT a FROM AssetMasterFile a WHERE a.dateExpectedReturn = :dateExpectedReturn"),
    @NamedQuery(name = "AssetMasterFile.findByNameExplanation", query = "SELECT a FROM AssetMasterFile a WHERE a.nameExplanation = :nameExplanation"),
    @NamedQuery(name = "AssetMasterFile.findByNameRemarkExplanation", query = "SELECT a FROM AssetMasterFile a WHERE a.nameRemarkExplanation = :nameRemarkExplanation"),
    @NamedQuery(name = "AssetMasterFile.findByAddressNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.addressNumber = :addressNumber"),
    @NamedQuery(name = "AssetMasterFile.findByStandardFuelConsumption", query = "SELECT a FROM AssetMasterFile a WHERE a.standardFuelConsumption = :standardFuelConsumption"),
    @NamedQuery(name = "AssetMasterFile.findByUnit", query = "SELECT a FROM AssetMasterFile a WHERE a.unit = :unit"),
    @NamedQuery(name = "AssetMasterFile.findByItemNumberShort", query = "SELECT a FROM AssetMasterFile a WHERE a.itemNumberShort = :itemNumberShort"),
    @NamedQuery(name = "AssetMasterFile.findByNdItemNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.ndItemNumber = :ndItemNumber"),
    @NamedQuery(name = "AssetMasterFile.findByParentShortItemNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.parentShortItemNumber = :parentShortItemNumber"),
    @NamedQuery(name = "AssetMasterFile.findByKitNdItemNumber", query = "SELECT a FROM AssetMasterFile a WHERE a.kitNdItemNumber = :kitNdItemNumber"),
    @NamedQuery(name = "AssetMasterFile.findByAFENumber", query = "SELECT a FROM AssetMasterFile a WHERE a.aFENumber = :aFENumber"),
    @NamedQuery(name = "AssetMasterFile.findByJobType", query = "SELECT a FROM AssetMasterFile a WHERE a.jobType = :jobType"),
    @NamedQuery(name = "AssetMasterFile.findByJobStep", query = "SELECT a FROM AssetMasterFile a WHERE a.jobStep = :jobStep"),
    @NamedQuery(name = "AssetMasterFile.findByUnionCode", query = "SELECT a FROM AssetMasterFile a WHERE a.unionCode = :unionCode"),
    @NamedQuery(name = "AssetMasterFile.findBySubledgerInactive", query = "SELECT a FROM AssetMasterFile a WHERE a.subledgerInactive = :subledgerInactive"),
    @NamedQuery(name = "AssetMasterFile.findByDateUpdated", query = "SELECT a FROM AssetMasterFile a WHERE a.dateUpdated = :dateUpdated"),
    @NamedQuery(name = "AssetMasterFile.findByWorkStationId", query = "SELECT a FROM AssetMasterFile a WHERE a.workStationId = :workStationId"),
    @NamedQuery(name = "AssetMasterFile.findByTimeLastUpdated", query = "SELECT a FROM AssetMasterFile a WHERE a.timeLastUpdated = :timeLastUpdated"),
    @NamedQuery(name = "AssetMasterFile.findByAllowWorkOrderYn", query = "SELECT a FROM AssetMasterFile a WHERE a.allowWorkOrderYn = :allowWorkOrderYn"),
    @NamedQuery(name = "AssetMasterFile.findByCriticality", query = "SELECT a FROM AssetMasterFile a WHERE a.criticality = :criticality"),
    @NamedQuery(name = "AssetMasterFile.findByDatewarrantyexpirationJulian", query = "SELECT a FROM AssetMasterFile a WHERE a.datewarrantyexpirationJulian = :datewarrantyexpirationJulian")})
public class AssetMasterFile implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Column(name = "company_number")
    private Integer companyNumber;
    @Column(name = "asset_item_number")
    private Integer assetItemNumber;
    @Column(name = "unit_or_tag_number_udc")
    private Integer unitOrTagNumberUdc;
    @Column(name = "parent_number")
    private Integer parentNumber;
    @Size(max = 25)
    @Column(name = "serial_number")
    private String serialNumber;
    @Column(name = "sequence_number")
    private Integer sequenceNumber;
    @Column(name = "major_accounting_class_udc")
    private Integer majorAccountingClassUdc;
    @Column(name = "major_equipment_class_udc")
    private Integer majorEquipmentClassUdc;
    @Column(name = "manufacturer_udc")
    private Integer manufacturerUdc;
    @Column(name = "model_year_udc")
    private Integer modelYearUdc;
    @Column(name = "usage_miles_or_hours_udc")
    private Integer usageMilesOrHoursUdc;
    @Column(name = "category_Code_6")
    private Integer categoryCode6;
    @Column(name = "category_Code_7")
    private Integer categoryCode7;
    @Column(name = "category_Code_8")
    private Integer categoryCode8;
    @Column(name = "category_Code_9")
    private Integer categoryCode9;
    @Column(name = "category_Code_10")
    private Integer categoryCode10;
    @Column(name = "category_Code_11")
    private Integer categoryCode11;
    @Column(name = "category_Code_12")
    private Integer categoryCode12;
    @Column(name = "category_Code_13")
    private Integer categoryCode13;
    @Column(name = "category_Code_14")
    private Integer categoryCode14;
    @Column(name = "category_Code_15")
    private Integer categoryCode15;
    @Column(name = "category_Code_16")
    private Integer categoryCode16;
    @Column(name = "category_Code_17")
    private Integer categoryCode17;
    @Column(name = "category_Code_18")
    private Integer categoryCode18;
    @Column(name = "category_Code_19")
    private Integer categoryCode19;
    @Column(name = "category_Code_20")
    private Integer categoryCode20;
    @Column(name = "category_Code_21")
    private Integer categoryCode21;
    @Column(name = "category_Code_22")
    private Integer categoryCode22;
    @Column(name = "category_Code_23")
    private Integer categoryCode23;
    @Column(name = "business_Unit")
    private Integer businessUnit;
    @Size(max = 30)
    @Column(name = "description")
    private String description;
    @Size(max = 30)
    @Column(name = "description_02")
    private String description02;
    @Size(max = 30)
    @Column(name = "description_03")
    private String description03;
    @Size(max = 40)
    @Column(name = "description_compressed")
    private String descriptionCompressed;
    @Column(name = "date_acquired")
    @Temporal(TemporalType.DATE)
    private Date dateAcquired;
    @Column(name = "date_disposed_or_retired")
    @Temporal(TemporalType.DATE)
    private Date dateDisposedOrRetired;
    @Column(name = "equipment_status_udc")
    private Integer equipmentStatusUdc;
    @Column(name = "new_or_used_on_acquisition_udc")
    private Integer newOrUsedOnAcquisitionUdc;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "amount_estimated_salvage_value")
    private Double amountEstimatedSalvageValue;
    @Column(name = "amount_replacement_cost")
    private Double amountReplacementCost;
    @Column(name = "amount_last_years_replacement_cost")
    private Double amountLastYearsReplacementCost;
    @Column(name = "asset_cost_acc_bu")
    private Integer assetCostAccBu;
    @Size(max = 25)
    @Column(name = "asset_cost_acc_object")
    private String assetCostAccObject;
    @Size(max = 45)
    @Column(name = "asset_cost_acc_subsidiary")
    private String assetCostAccSubsidiary;
    @Column(name = "accumulated_depreciation_acc_bu")
    private Integer accumulatedDepreciationAccBu;
    @Size(max = 25)
    @Column(name = "accumulated_depreciation_acc_objct")
    private String accumulatedDepreciationAccObjct;
    @Size(max = 45)
    @Column(name = "accumulated_depreciation_acc_sub")
    private String accumulatedDepreciationAccSub;
    @Column(name = "depreciation_expense_bu")
    private Integer depreciationExpenseBu;
    @Size(max = 25)
    @Column(name = "depreciation_expense_object")
    private String depreciationExpenseObject;
    @Size(max = 45)
    @Column(name = "depreciation_expense_subsidiary")
    private String depreciationExpenseSubsidiary;
    @Column(name = "asset_revenue_bu")
    private Integer assetRevenueBu;
    @Size(max = 25)
    @Column(name = "asset_revenue_object")
    private String assetRevenueObject;
    @Size(max = 45)
    @Column(name = "asset_revenue_subsidiary")
    private String assetRevenueSubsidiary;
    @Column(name = "disposal_acccumulated_depreciation_bu")
    private Integer disposalAcccumulatedDepreciationBu;
    @Size(max = 25)
    @Column(name = "disposal_accumulated_depreciation_obj")
    private String disposalAccumulatedDepreciationObj;
    @Size(max = 45)
    @Column(name = "disposal_accumulated_depreciation_sub")
    private String disposalAccumulatedDepreciationSub;
    @Column(name = "asset_item_current_quantity")
    private Double assetItemCurrentQuantity;
    @Column(name = "asset_item_original_quantity")
    private Double assetItemOriginalQuantity;
    @Column(name = "tax_entity_adr")
    private Integer taxEntityAdr;
    @Column(name = "amount_investment_tax_credit")
    private Double amountInvestmentTaxCredit;
    @Column(name = "amount_investment_tax_credit_pye")
    private Double amountInvestmentTaxCreditPye;
    @Column(name = "financing_Method")
    private Integer financingMethod;
    @Column(name = "itc_owned")
    private Integer itcOwned;
    @Column(name = "purchase_option")
    private Integer purchaseOption;
    @Column(name = "amount_purchase_option_price")
    private Double amountPurchaseOptionPrice;
    @Column(name = "purchase_option_credit_percentage")
    private Double purchaseOptionCreditPercentage;
    @Column(name = "amount_purchase_option_maximum_credit")
    private Double amountPurchaseOptionMaximumCredit;
    @Column(name = "address_number_lessor")
    private Integer addressNumberLessor;
    @Column(name = "date_contract")
    @Temporal(TemporalType.DATE)
    private Date dateContract;
    @Column(name = "date_expired")
    @Temporal(TemporalType.DATE)
    private Date dateExpired;
    @Column(name = "amount_monthly_payment")
    private Double amountMonthlyPayment;
    @Size(max = 30)
    @Column(name = "name_remark")
    private String nameRemark;
    @Size(max = 200)
    @Column(name = "additional_remark")
    private String additionalRemark;
    @Column(name = "insurance_policy_number")
    private Integer insurancePolicyNumber;
    @Column(name = "insurance_company")
    private Integer insuranceCompany;
    @Column(name = "policy_renewal_month")
    private Integer policyRenewalMonth;
    @Column(name = "amount_insurance_premium")
    private Double amountInsurancePremium;
    @Column(name = "amount_insurance_value")
    private Double amountInsuranceValue;
    @Column(name = "insurance_value_index")
    private Integer insuranceValueIndex;
    @Size(max = 255)
    @Column(name = "user_id")
    private String userId;
    @Column(name = "date_last_changed")
    @Temporal(TemporalType.DATE)
    private Date dateLastChanged;
    @Column(name = "business_Unit_location")
    private Integer businessUnitlocation;
    @Size(max = 10)
    @Column(name = "program_od")
    private String programOd;
    @Column(name = "date_beginning_effective")
    @Temporal(TemporalType.DATE)
    private Date dateBeginningEffective;
    @Column(name = "date_expected_return")
    @Temporal(TemporalType.DATE)
    private Date dateExpectedReturn;
    @Size(max = 30)
    @Column(name = "name_explanation")
    private String nameExplanation;
    @Size(max = 200)
    @Column(name = "name_remark_explanation")
    private String nameRemarkExplanation;
    @Column(name = "address_number")
    private Integer addressNumber;
    @Column(name = "standard_fuel_consumption")
    private Double standardFuelConsumption;
    @Size(max = 8)
    @Column(name = "unit")
    private String unit;
    @Column(name = "item_number_short")
    private Integer itemNumberShort;
    @Size(max = 25)
    @Column(name = "nd_item_number")
    private String ndItemNumber;
    @Column(name = "parent_short_item_number")
    private Integer parentShortItemNumber;
    @Size(max = 25)
    @Column(name = "kit_nd_item_number")
    private String kitNdItemNumber;
    @Size(max = 12)
    @Column(name = "aFE_Number")
    private String aFENumber;
    @Column(name = "job_type")
    private Integer jobType;
    @Column(name = "job_step")
    private Integer jobStep;
    @Column(name = "union_code")
    private Integer unionCode;
    @Column(name = "subledger_inactive")
    private Integer subledgerInactive;
    @Column(name = "date_updated")
    @Temporal(TemporalType.DATE)
    private Date dateUpdated;
    @Size(max = 10)
    @Column(name = "work_station_id")
    private String workStationId;
    @Column(name = "time_last_updated")
    @Temporal(TemporalType.TIME)
    private Date timeLastUpdated;
    @Column(name = "allow_work_order_yn")
    private Character allowWorkOrderYn;
    @Column(name = "criticality")
    private Integer criticality;
    @Column(name = "date_warranty_expirationJulian")
    @Temporal(TemporalType.DATE)
    private Date datewarrantyexpirationJulian;
    @OneToMany(mappedBy = "assetItemNumber")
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

    public AssetMasterFile() {
    }

    public AssetMasterFile(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCompanyNumber() {
        return companyNumber;
    }

    public void setCompanyNumber(Integer companyNumber) {
        this.companyNumber = companyNumber;
    }

    public Integer getAssetItemNumber() {
        return assetItemNumber;
    }

    public void setAssetItemNumber(Integer assetItemNumber) {
        this.assetItemNumber = assetItemNumber;
    }

    public Integer getUnitOrTagNumberUdc() {
        return unitOrTagNumberUdc;
    }

    public void setUnitOrTagNumberUdc(Integer unitOrTagNumberUdc) {
        this.unitOrTagNumberUdc = unitOrTagNumberUdc;
    }

    public Integer getParentNumber() {
        return parentNumber;
    }

    public void setParentNumber(Integer parentNumber) {
        this.parentNumber = parentNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public Integer getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(Integer sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public Integer getMajorAccountingClassUdc() {
        return majorAccountingClassUdc;
    }

    public void setMajorAccountingClassUdc(Integer majorAccountingClassUdc) {
        this.majorAccountingClassUdc = majorAccountingClassUdc;
    }

    public Integer getMajorEquipmentClassUdc() {
        return majorEquipmentClassUdc;
    }

    public void setMajorEquipmentClassUdc(Integer majorEquipmentClassUdc) {
        this.majorEquipmentClassUdc = majorEquipmentClassUdc;
    }

    public Integer getManufacturerUdc() {
        return manufacturerUdc;
    }

    public void setManufacturerUdc(Integer manufacturerUdc) {
        this.manufacturerUdc = manufacturerUdc;
    }

    public Integer getModelYearUdc() {
        return modelYearUdc;
    }

    public void setModelYearUdc(Integer modelYearUdc) {
        this.modelYearUdc = modelYearUdc;
    }

    public Integer getUsageMilesOrHoursUdc() {
        return usageMilesOrHoursUdc;
    }

    public void setUsageMilesOrHoursUdc(Integer usageMilesOrHoursUdc) {
        this.usageMilesOrHoursUdc = usageMilesOrHoursUdc;
    }

    public Integer getCategoryCode6() {
        return categoryCode6;
    }

    public void setCategoryCode6(Integer categoryCode6) {
        this.categoryCode6 = categoryCode6;
    }

    public Integer getCategoryCode7() {
        return categoryCode7;
    }

    public void setCategoryCode7(Integer categoryCode7) {
        this.categoryCode7 = categoryCode7;
    }

    public Integer getCategoryCode8() {
        return categoryCode8;
    }

    public void setCategoryCode8(Integer categoryCode8) {
        this.categoryCode8 = categoryCode8;
    }

    public Integer getCategoryCode9() {
        return categoryCode9;
    }

    public void setCategoryCode9(Integer categoryCode9) {
        this.categoryCode9 = categoryCode9;
    }

    public Integer getCategoryCode10() {
        return categoryCode10;
    }

    public void setCategoryCode10(Integer categoryCode10) {
        this.categoryCode10 = categoryCode10;
    }

    public Integer getCategoryCode11() {
        return categoryCode11;
    }

    public void setCategoryCode11(Integer categoryCode11) {
        this.categoryCode11 = categoryCode11;
    }

    public Integer getCategoryCode12() {
        return categoryCode12;
    }

    public void setCategoryCode12(Integer categoryCode12) {
        this.categoryCode12 = categoryCode12;
    }

    public Integer getCategoryCode13() {
        return categoryCode13;
    }

    public void setCategoryCode13(Integer categoryCode13) {
        this.categoryCode13 = categoryCode13;
    }

    public Integer getCategoryCode14() {
        return categoryCode14;
    }

    public void setCategoryCode14(Integer categoryCode14) {
        this.categoryCode14 = categoryCode14;
    }

    public Integer getCategoryCode15() {
        return categoryCode15;
    }

    public void setCategoryCode15(Integer categoryCode15) {
        this.categoryCode15 = categoryCode15;
    }

    public Integer getCategoryCode16() {
        return categoryCode16;
    }

    public void setCategoryCode16(Integer categoryCode16) {
        this.categoryCode16 = categoryCode16;
    }

    public Integer getCategoryCode17() {
        return categoryCode17;
    }

    public void setCategoryCode17(Integer categoryCode17) {
        this.categoryCode17 = categoryCode17;
    }

    public Integer getCategoryCode18() {
        return categoryCode18;
    }

    public void setCategoryCode18(Integer categoryCode18) {
        this.categoryCode18 = categoryCode18;
    }

    public Integer getCategoryCode19() {
        return categoryCode19;
    }

    public void setCategoryCode19(Integer categoryCode19) {
        this.categoryCode19 = categoryCode19;
    }

    public Integer getCategoryCode20() {
        return categoryCode20;
    }

    public void setCategoryCode20(Integer categoryCode20) {
        this.categoryCode20 = categoryCode20;
    }

    public Integer getCategoryCode21() {
        return categoryCode21;
    }

    public void setCategoryCode21(Integer categoryCode21) {
        this.categoryCode21 = categoryCode21;
    }

    public Integer getCategoryCode22() {
        return categoryCode22;
    }

    public void setCategoryCode22(Integer categoryCode22) {
        this.categoryCode22 = categoryCode22;
    }

    public Integer getCategoryCode23() {
        return categoryCode23;
    }

    public void setCategoryCode23(Integer categoryCode23) {
        this.categoryCode23 = categoryCode23;
    }

    public Integer getBusinessUnit() {
        return businessUnit;
    }

    public void setBusinessUnit(Integer businessUnit) {
        this.businessUnit = businessUnit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription02() {
        return description02;
    }

    public void setDescription02(String description02) {
        this.description02 = description02;
    }

    public String getDescription03() {
        return description03;
    }

    public void setDescription03(String description03) {
        this.description03 = description03;
    }

    public String getDescriptionCompressed() {
        return descriptionCompressed;
    }

    public void setDescriptionCompressed(String descriptionCompressed) {
        this.descriptionCompressed = descriptionCompressed;
    }

    public Date getDateAcquired() {
        return dateAcquired;
    }

    public void setDateAcquired(Date dateAcquired) {
        this.dateAcquired = dateAcquired;
    }

    public Date getDateDisposedOrRetired() {
        return dateDisposedOrRetired;
    }

    public void setDateDisposedOrRetired(Date dateDisposedOrRetired) {
        this.dateDisposedOrRetired = dateDisposedOrRetired;
    }

    public Integer getEquipmentStatusUdc() {
        return equipmentStatusUdc;
    }

    public void setEquipmentStatusUdc(Integer equipmentStatusUdc) {
        this.equipmentStatusUdc = equipmentStatusUdc;
    }

    public Integer getNewOrUsedOnAcquisitionUdc() {
        return newOrUsedOnAcquisitionUdc;
    }

    public void setNewOrUsedOnAcquisitionUdc(Integer newOrUsedOnAcquisitionUdc) {
        this.newOrUsedOnAcquisitionUdc = newOrUsedOnAcquisitionUdc;
    }

    public Double getAmountEstimatedSalvageValue() {
        return amountEstimatedSalvageValue;
    }

    public void setAmountEstimatedSalvageValue(Double amountEstimatedSalvageValue) {
        this.amountEstimatedSalvageValue = amountEstimatedSalvageValue;
    }

    public Double getAmountReplacementCost() {
        return amountReplacementCost;
    }

    public void setAmountReplacementCost(Double amountReplacementCost) {
        this.amountReplacementCost = amountReplacementCost;
    }

    public Double getAmountLastYearsReplacementCost() {
        return amountLastYearsReplacementCost;
    }

    public void setAmountLastYearsReplacementCost(Double amountLastYearsReplacementCost) {
        this.amountLastYearsReplacementCost = amountLastYearsReplacementCost;
    }

    public Integer getAssetCostAccBu() {
        return assetCostAccBu;
    }

    public void setAssetCostAccBu(Integer assetCostAccBu) {
        this.assetCostAccBu = assetCostAccBu;
    }

    public String getAssetCostAccObject() {
        return assetCostAccObject;
    }

    public void setAssetCostAccObject(String assetCostAccObject) {
        this.assetCostAccObject = assetCostAccObject;
    }

    public String getAssetCostAccSubsidiary() {
        return assetCostAccSubsidiary;
    }

    public void setAssetCostAccSubsidiary(String assetCostAccSubsidiary) {
        this.assetCostAccSubsidiary = assetCostAccSubsidiary;
    }

    public Integer getAccumulatedDepreciationAccBu() {
        return accumulatedDepreciationAccBu;
    }

    public void setAccumulatedDepreciationAccBu(Integer accumulatedDepreciationAccBu) {
        this.accumulatedDepreciationAccBu = accumulatedDepreciationAccBu;
    }

    public String getAccumulatedDepreciationAccObjct() {
        return accumulatedDepreciationAccObjct;
    }

    public void setAccumulatedDepreciationAccObjct(String accumulatedDepreciationAccObjct) {
        this.accumulatedDepreciationAccObjct = accumulatedDepreciationAccObjct;
    }

    public String getAccumulatedDepreciationAccSub() {
        return accumulatedDepreciationAccSub;
    }

    public void setAccumulatedDepreciationAccSub(String accumulatedDepreciationAccSub) {
        this.accumulatedDepreciationAccSub = accumulatedDepreciationAccSub;
    }

    public Integer getDepreciationExpenseBu() {
        return depreciationExpenseBu;
    }

    public void setDepreciationExpenseBu(Integer depreciationExpenseBu) {
        this.depreciationExpenseBu = depreciationExpenseBu;
    }

    public String getDepreciationExpenseObject() {
        return depreciationExpenseObject;
    }

    public void setDepreciationExpenseObject(String depreciationExpenseObject) {
        this.depreciationExpenseObject = depreciationExpenseObject;
    }

    public String getDepreciationExpenseSubsidiary() {
        return depreciationExpenseSubsidiary;
    }

    public void setDepreciationExpenseSubsidiary(String depreciationExpenseSubsidiary) {
        this.depreciationExpenseSubsidiary = depreciationExpenseSubsidiary;
    }

    public Integer getAssetRevenueBu() {
        return assetRevenueBu;
    }

    public void setAssetRevenueBu(Integer assetRevenueBu) {
        this.assetRevenueBu = assetRevenueBu;
    }

    public String getAssetRevenueObject() {
        return assetRevenueObject;
    }

    public void setAssetRevenueObject(String assetRevenueObject) {
        this.assetRevenueObject = assetRevenueObject;
    }

    public String getAssetRevenueSubsidiary() {
        return assetRevenueSubsidiary;
    }

    public void setAssetRevenueSubsidiary(String assetRevenueSubsidiary) {
        this.assetRevenueSubsidiary = assetRevenueSubsidiary;
    }

    public Integer getDisposalAcccumulatedDepreciationBu() {
        return disposalAcccumulatedDepreciationBu;
    }

    public void setDisposalAcccumulatedDepreciationBu(Integer disposalAcccumulatedDepreciationBu) {
        this.disposalAcccumulatedDepreciationBu = disposalAcccumulatedDepreciationBu;
    }

    public String getDisposalAccumulatedDepreciationObj() {
        return disposalAccumulatedDepreciationObj;
    }

    public void setDisposalAccumulatedDepreciationObj(String disposalAccumulatedDepreciationObj) {
        this.disposalAccumulatedDepreciationObj = disposalAccumulatedDepreciationObj;
    }

    public String getDisposalAccumulatedDepreciationSub() {
        return disposalAccumulatedDepreciationSub;
    }

    public void setDisposalAccumulatedDepreciationSub(String disposalAccumulatedDepreciationSub) {
        this.disposalAccumulatedDepreciationSub = disposalAccumulatedDepreciationSub;
    }

    public Double getAssetItemCurrentQuantity() {
        return assetItemCurrentQuantity;
    }

    public void setAssetItemCurrentQuantity(Double assetItemCurrentQuantity) {
        this.assetItemCurrentQuantity = assetItemCurrentQuantity;
    }

    public Double getAssetItemOriginalQuantity() {
        return assetItemOriginalQuantity;
    }

    public void setAssetItemOriginalQuantity(Double assetItemOriginalQuantity) {
        this.assetItemOriginalQuantity = assetItemOriginalQuantity;
    }

    public Integer getTaxEntityAdr() {
        return taxEntityAdr;
    }

    public void setTaxEntityAdr(Integer taxEntityAdr) {
        this.taxEntityAdr = taxEntityAdr;
    }

    public Double getAmountInvestmentTaxCredit() {
        return amountInvestmentTaxCredit;
    }

    public void setAmountInvestmentTaxCredit(Double amountInvestmentTaxCredit) {
        this.amountInvestmentTaxCredit = amountInvestmentTaxCredit;
    }

    public Double getAmountInvestmentTaxCreditPye() {
        return amountInvestmentTaxCreditPye;
    }

    public void setAmountInvestmentTaxCreditPye(Double amountInvestmentTaxCreditPye) {
        this.amountInvestmentTaxCreditPye = amountInvestmentTaxCreditPye;
    }

    public Integer getFinancingMethod() {
        return financingMethod;
    }

    public void setFinancingMethod(Integer financingMethod) {
        this.financingMethod = financingMethod;
    }

    public Integer getItcOwned() {
        return itcOwned;
    }

    public void setItcOwned(Integer itcOwned) {
        this.itcOwned = itcOwned;
    }

    public Integer getPurchaseOption() {
        return purchaseOption;
    }

    public void setPurchaseOption(Integer purchaseOption) {
        this.purchaseOption = purchaseOption;
    }

    public Double getAmountPurchaseOptionPrice() {
        return amountPurchaseOptionPrice;
    }

    public void setAmountPurchaseOptionPrice(Double amountPurchaseOptionPrice) {
        this.amountPurchaseOptionPrice = amountPurchaseOptionPrice;
    }

    public Double getPurchaseOptionCreditPercentage() {
        return purchaseOptionCreditPercentage;
    }

    public void setPurchaseOptionCreditPercentage(Double purchaseOptionCreditPercentage) {
        this.purchaseOptionCreditPercentage = purchaseOptionCreditPercentage;
    }

    public Double getAmountPurchaseOptionMaximumCredit() {
        return amountPurchaseOptionMaximumCredit;
    }

    public void setAmountPurchaseOptionMaximumCredit(Double amountPurchaseOptionMaximumCredit) {
        this.amountPurchaseOptionMaximumCredit = amountPurchaseOptionMaximumCredit;
    }

    public Integer getAddressNumberLessor() {
        return addressNumberLessor;
    }

    public void setAddressNumberLessor(Integer addressNumberLessor) {
        this.addressNumberLessor = addressNumberLessor;
    }

    public Date getDateContract() {
        return dateContract;
    }

    public void setDateContract(Date dateContract) {
        this.dateContract = dateContract;
    }

    public Date getDateExpired() {
        return dateExpired;
    }

    public void setDateExpired(Date dateExpired) {
        this.dateExpired = dateExpired;
    }

    public Double getAmountMonthlyPayment() {
        return amountMonthlyPayment;
    }

    public void setAmountMonthlyPayment(Double amountMonthlyPayment) {
        this.amountMonthlyPayment = amountMonthlyPayment;
    }

    public String getNameRemark() {
        return nameRemark;
    }

    public void setNameRemark(String nameRemark) {
        this.nameRemark = nameRemark;
    }

    public String getAdditionalRemark() {
        return additionalRemark;
    }

    public void setAdditionalRemark(String additionalRemark) {
        this.additionalRemark = additionalRemark;
    }

    public Integer getInsurancePolicyNumber() {
        return insurancePolicyNumber;
    }

    public void setInsurancePolicyNumber(Integer insurancePolicyNumber) {
        this.insurancePolicyNumber = insurancePolicyNumber;
    }

    public Integer getInsuranceCompany() {
        return insuranceCompany;
    }

    public void setInsuranceCompany(Integer insuranceCompany) {
        this.insuranceCompany = insuranceCompany;
    }

    public Integer getPolicyRenewalMonth() {
        return policyRenewalMonth;
    }

    public void setPolicyRenewalMonth(Integer policyRenewalMonth) {
        this.policyRenewalMonth = policyRenewalMonth;
    }

    public Double getAmountInsurancePremium() {
        return amountInsurancePremium;
    }

    public void setAmountInsurancePremium(Double amountInsurancePremium) {
        this.amountInsurancePremium = amountInsurancePremium;
    }

    public Double getAmountInsuranceValue() {
        return amountInsuranceValue;
    }

    public void setAmountInsuranceValue(Double amountInsuranceValue) {
        this.amountInsuranceValue = amountInsuranceValue;
    }

    public Integer getInsuranceValueIndex() {
        return insuranceValueIndex;
    }

    public void setInsuranceValueIndex(Integer insuranceValueIndex) {
        this.insuranceValueIndex = insuranceValueIndex;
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

    public Integer getBusinessUnitlocation() {
        return businessUnitlocation;
    }

    public void setBusinessUnitlocation(Integer businessUnitlocation) {
        this.businessUnitlocation = businessUnitlocation;
    }

    public String getProgramOd() {
        return programOd;
    }

    public void setProgramOd(String programOd) {
        this.programOd = programOd;
    }

    public Date getDateBeginningEffective() {
        return dateBeginningEffective;
    }

    public void setDateBeginningEffective(Date dateBeginningEffective) {
        this.dateBeginningEffective = dateBeginningEffective;
    }

    public Date getDateExpectedReturn() {
        return dateExpectedReturn;
    }

    public void setDateExpectedReturn(Date dateExpectedReturn) {
        this.dateExpectedReturn = dateExpectedReturn;
    }

    public String getNameExplanation() {
        return nameExplanation;
    }

    public void setNameExplanation(String nameExplanation) {
        this.nameExplanation = nameExplanation;
    }

    public String getNameRemarkExplanation() {
        return nameRemarkExplanation;
    }

    public void setNameRemarkExplanation(String nameRemarkExplanation) {
        this.nameRemarkExplanation = nameRemarkExplanation;
    }

    public Integer getAddressNumber() {
        return addressNumber;
    }

    public void setAddressNumber(Integer addressNumber) {
        this.addressNumber = addressNumber;
    }

    public Double getStandardFuelConsumption() {
        return standardFuelConsumption;
    }

    public void setStandardFuelConsumption(Double standardFuelConsumption) {
        this.standardFuelConsumption = standardFuelConsumption;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Integer getItemNumberShort() {
        return itemNumberShort;
    }

    public void setItemNumberShort(Integer itemNumberShort) {
        this.itemNumberShort = itemNumberShort;
    }

    public String getNdItemNumber() {
        return ndItemNumber;
    }

    public void setNdItemNumber(String ndItemNumber) {
        this.ndItemNumber = ndItemNumber;
    }

    public Integer getParentShortItemNumber() {
        return parentShortItemNumber;
    }

    public void setParentShortItemNumber(Integer parentShortItemNumber) {
        this.parentShortItemNumber = parentShortItemNumber;
    }

    public String getKitNdItemNumber() {
        return kitNdItemNumber;
    }

    public void setKitNdItemNumber(String kitNdItemNumber) {
        this.kitNdItemNumber = kitNdItemNumber;
    }

    public String getAFENumber() {
        return aFENumber;
    }

    public void setAFENumber(String aFENumber) {
        this.aFENumber = aFENumber;
    }

    public Integer getJobType() {
        return jobType;
    }

    public void setJobType(Integer jobType) {
        this.jobType = jobType;
    }

    public Integer getJobStep() {
        return jobStep;
    }

    public void setJobStep(Integer jobStep) {
        this.jobStep = jobStep;
    }

    public Integer getUnionCode() {
        return unionCode;
    }

    public void setUnionCode(Integer unionCode) {
        this.unionCode = unionCode;
    }

    public Integer getSubledgerInactive() {
        return subledgerInactive;
    }

    public void setSubledgerInactive(Integer subledgerInactive) {
        this.subledgerInactive = subledgerInactive;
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

    public Character getAllowWorkOrderYn() {
        return allowWorkOrderYn;
    }

    public void setAllowWorkOrderYn(Character allowWorkOrderYn) {
        this.allowWorkOrderYn = allowWorkOrderYn;
    }

    public Integer getCriticality() {
        return criticality;
    }

    public void setCriticality(Integer criticality) {
        this.criticality = criticality;
    }

    public Date getDatewarrantyexpirationJulian() {
        return datewarrantyexpirationJulian;
    }

    public void setDatewarrantyexpirationJulian(Date datewarrantyexpirationJulian) {
        this.datewarrantyexpirationJulian = datewarrantyexpirationJulian;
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
        if (!(object instanceof AssetMasterFile)) {
            return false;
        }
        AssetMasterFile other = (AssetMasterFile) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.asset.entity.AssetMasterFile[ id=" + id + " ]";
    }
    
}
