package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 应付账款台账
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_account_payable")
public class SrmAccountPayable extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 账款期间
     */
    private String period;

    /**
     * 期初应付
     */
    private BigDecimal payableBegin;

    /**
     * 本期新增
     */
    private BigDecimal payableAdd;

    /**
     * 本期已付
     */
    private BigDecimal payablePaid;

    /**
     * 期末应付
     */
    private BigDecimal payableEnd;

    /**
     * 账龄1-30天
     */
    @TableField("aging_1_30")
    private BigDecimal aging130;

    /**
     * 账龄31-60天
     */
    @TableField("aging_31_60")
    private BigDecimal aging3160;

    /**
     * 账龄61-90天
     */
    @TableField("aging_61_90")
    private BigDecimal aging6190;

    /**
     * 账龄90天以上
     */
    @TableField("aging_over_90")
    private BigDecimal agingOver90;

    /**
     * 对账日期
     */
    private LocalDate statementDate;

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