package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商供货目录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_product")
public class SrmSupplierProduct extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 供货价
     */
    private BigDecimal supplyPrice;

    /**
     * 税率
     */
    private BigDecimal taxRate;

    /**
     * 交货周期天数
     */
    private Integer leadTime;

    /**
     * 最小起订量
     */
    private BigDecimal moq;

    /**
     * 月产能
     */
    private BigDecimal capacityMonth;

    /**
     * 供货状态
     */
    private Integer supplyStatus;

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