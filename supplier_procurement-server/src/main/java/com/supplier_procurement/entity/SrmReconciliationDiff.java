package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 对账差异处理
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_reconciliation_diff")
public class SrmReconciliationDiff extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商对账单ID
     */
    private Long settlementId;

    /**
     * 差异项编号
     */
    private String itemNo;

    /**
     * 差异描述
     */
    private String diffDesc;

    /**
     * 差异金额
     */
    private BigDecimal diffAmount;

    /**
     * 处理措施
     */
    private String handleMeasure;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 处理日期
     */
    private LocalDate handleDate;

    /**
     * 处理状态
     */
    private Integer diffStatus;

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