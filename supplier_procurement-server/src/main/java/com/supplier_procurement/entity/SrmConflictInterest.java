package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 利益冲突申报
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_conflict_interest")
public class SrmConflictInterest extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 申报编号
     */
    private String declareNo;

    /**
     * 申报人
     */
    private String employeeName;

    /**
     * 所属部门
     */
    private String deptName;

    /**
     * 关联供应商ID
     */
    private Long supplierId;

    /**
     * 关联关系
     */
    private String relationship;

    /**
     * 申报日期
     */
    private LocalDate declareDate;

    /**
     * 申报内容
     */
    private String declareContent;

    /**
     * 审核人
     */
    private String handler;

    /**
     * 申报状态
     */
    private Integer declareStatus;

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