package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 请购明细
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_requisition_item")
public class SrmRequisitionItem extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 请购单ID
     */
    private Long reqId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 请购数量
     */
    private BigDecimal qty;

    /**
     * 计量单位
     */
    private String unit;

    /**
     * 期望到货日期
     */
    private LocalDate hopeDate;

    /**
     * 预算单价
     */
    private BigDecimal budgetPrice;

    /**
     * 明细备注
     */
    private String itemRemark;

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