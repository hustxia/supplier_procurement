package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商产能申报
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_capacity")
public class SrmSupplierCapacity extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料分类ID
     */
    private Long categoryId;

    /**
     * 产能月份
     */
    private String capacityMonth;

    /**
     * 月产能
     */
    private BigDecimal capacityQty;

    /**
     * 自产数量
     */
    private BigDecimal selfQty;

    /**
     * 外协数量
     */
    private BigDecimal outsourceQty;

    /**
     * 产能利用率
     */
    private BigDecimal utilizationRate;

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