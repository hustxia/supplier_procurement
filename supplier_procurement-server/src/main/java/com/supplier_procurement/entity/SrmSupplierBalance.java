package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商往来余额
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_balance")
public class SrmSupplierBalance extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 期间
     */
    private String period;

    /**
     * 应付余额
     */
    private BigDecimal payableBalance;

    /**
     * 预付余额
     */
    private BigDecimal prepayBalance;

    /**
     * 在途发票金额
     */
    private BigDecimal invoiceBalance;

    /**
     * 待扣款金额
     */
    private BigDecimal deductBalance;

    /**
     * 担保余额
     */
    private BigDecimal guaranteeBalance;

    /**
     * 余额日期
     */
    private LocalDate balanceDate;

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