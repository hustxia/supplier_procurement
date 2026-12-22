package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 框架协议
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_framework_agreement")
public class SrmFrameworkAgreement extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 协议编号
     */
    private String agreementNo;

    /**
     * 协议名称
     */
    private String agreementName;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料分类ID
     */
    private Long categoryId;

    /**
     * 协议总额度
     */
    private BigDecimal totalLimit;

    /**
     * 已用额度
     */
    private BigDecimal usedAmount;

    /**
     * 生效日期
     */
    private LocalDate startDate;

    /**
     * 到期日期
     */
    private LocalDate endDate;

    /**
     * 价格调整机制
     */
    private String priceMechanism;

    /**
     * 协议状态
     */
    private Integer agreementStatus;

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