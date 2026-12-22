package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 寻源计划
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_sourcing_plan")
public class SrmSourcingPlan extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 寻源计划号
     */
    private String planNo;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 需求数量
     */
    private BigDecimal demandQty;

    /**
     * 寻源方式
     */
    private Integer sourceMode;

    /**
     * 预算金额
     */
    private BigDecimal budgetAmount;

    /**
     * 计划日期
     */
    private LocalDate planDate;

    /**
     * 计划完成日期
     */
    private LocalDate planEndDate;

    /**
     * 负责人
     */
    private String ownerName;

    /**
     * 寻源状态
     */
    private Integer sourceStatus;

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