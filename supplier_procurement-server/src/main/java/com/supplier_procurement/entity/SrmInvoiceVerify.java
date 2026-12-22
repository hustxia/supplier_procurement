package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 发票认证
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_invoice_verify")
public class SrmInvoiceVerify extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购发票ID
     */
    private Long invoiceId;

    /**
     * 认证流水号
     */
    private String verifyNo;

    /**
     * 认证方式
     */
    private Integer verifyType;

    /**
     * 认证日期
     */
    private LocalDate verifyDate;

    /**
     * 认证人
     */
    private String verifyPerson;

    /**
     * 认证税额
     */
    private BigDecimal verifyTaxAmount;

    /**
     * 认证结果
     */
    private Integer verifyResult;

    /**
     * 认证状态
     */
    private Integer verifyStat;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 责任人ID
     */
    private Long ownerId;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 来源
     */
    private String source;

    /**
     * 版本
     */
    private String version;

    /**
     * 生效日期
     */
    private LocalDate effectiveDate;

    /**
     * 失效日期
     */
    private LocalDate expireDate;

    /**
     * 附件数
     */
    private Integer attachmentCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}