package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商回避名单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_avoid")
public class SrmSupplierAvoid extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 回避编号
     */
    private String avoidNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 回避类型
     */
    private Integer avoidType;

    /**
     * 回避原因
     */
    private String avoidReason;

    /**
     * 开始日期
     */
    private LocalDate startDate;

    /**
     * 结束日期
     */
    private LocalDate endDate;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 回避状态
     */
    private Integer avoidStatus;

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