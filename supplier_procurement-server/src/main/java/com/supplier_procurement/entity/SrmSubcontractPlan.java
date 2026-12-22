package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 委外加工计划
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_subcontract_plan")
public class SrmSubcontractPlan extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 委外计划号
     */
    private String planNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 委外数量
     */
    private BigDecimal planQty;

    /**
     * 计划开始
     */
    private LocalDate planStartDate;

    /**
     * 计划完成
     */
    private LocalDate planEndDate;

    /**
     * 发料说明
     */
    private String issueMaterial;

    /**
     * 加工费
     */
    private BigDecimal processFee;

    /**
     * 计划状态
     */
    private Integer planStatus;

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