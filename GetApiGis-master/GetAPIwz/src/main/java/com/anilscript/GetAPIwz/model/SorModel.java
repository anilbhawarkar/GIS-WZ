package com.anilscript.GetAPIwz.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "sor_data", schema = "mpwz")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // monetary fields
    @Column(name = "amount_total", precision = 19, scale = 2)
    private BigDecimal amountTotal;

    @Column(name = "base_amount", precision = 19, scale = 2)
    private BigDecimal baseAmount;

    // centages fields
    @Column(name = "centages")
    private String centages;

    @Column(name = "centages_amount", precision = 19, scale = 2)
    private BigDecimal centagesAmount;

    // date field
    @Column(name = "creation_date")
    @JsonFormat(pattern = "M/d/yyyy")
    private LocalDate creationDate;

    // 'Y' / 'N' fields converted to boolean
    @Column(name = "departmental_yn", length = 1)
//    @Convert(converter = YnBooleanConverter.class)
    private Boolean departmentalYn;

    @Column(name = "enable", length = 1)
//    @Convert(converter = YnBooleanConverter.class)
    private Boolean enable;

    // general item details
    @Column(name = "expenditure_type")
    private String expenditureType;

    @Column(name = "item_code")
    private String itemCode;

    @Column(name = "item_desc", columnDefinition = "text")
    private String itemDesc;

    @Column(name = "item_id_uniq")
    private String itemIdUniq;

    @Column(name = "item_num")
    private Integer itemNum;

    @Column(name = "item_price", precision = 19, scale = 4)
    private BigDecimal itemPrice;

    @Column(name = "item_qty")
    private double itemQty;

    @Column(name = "item_type")
    private String itemType;

    @Column(name = "item_unit")
    private String itemUnit;

    // labor fields
    @Column(name = "labor_tran")
    private String laborTran;

    @Column(name = "labor_transp_amt", precision = 19, scale = 2)
    private BigDecimal laborTranspAmt;

    // other optional fields
    @Column(name = "main_item")
    private String mainItem;

    @Column(name = "mapped_expd_type")
    private String mappedExpdType;

    @Column(name = "non_purchase_item")
    private String nonPurchaseItem;

    @Column(name = "resource_alias")
    private String resourceAlias;

    @Column(name = "resource_name")
    private String resourceName;

    @Column(name = "sch_desc", columnDefinition = "text")
    private String schDesc;

    @Column(name = "sch_no")
    private String schNo;

    @Column(name = "sch_unit")
    private String schUnit;

    @Column(name = "tk_inst_unit_rate", precision = 19, scale = 4)
    private BigDecimal tkInstUnitRate;

    @Column(name = "tk_supply_unit_rate", precision = 19, scale = 4)
    private BigDecimal tkSupplyUnitRate;

    @Column(name = "trans_type")
    private String transType;
}
