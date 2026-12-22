package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商对账单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_settlement")
public class SrmSettlement extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 对账单号
     */
    private String statementNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 对账期间
     */
    private String period;

    /**
     * 起始日期
     */
    private LocalDate startDate;

    /**
     * 截止日期
     */
    private LocalDate endDate;

    /**
     * 订单金额
     */
    private BigDecimal orderAmount;

    /**
     * 发票金额
     */
    private BigDecimal invoiceAmount;

    /**
     * 已付金额
     */
    private BigDecimal paidAmount;

    /**
     * 差异金额
     */
    private BigDecimal diffAmount;

    /**
     * 供应商确认状态
     */
    private Integer confirmStatus;

    /**
     * 供应商确认日期
     */
    private LocalDate supplierConfirmDate;

    /**
     * 对账状态
     */
    private Integer statementStatus;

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