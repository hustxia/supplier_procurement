package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商信息变更
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_change")
public class SrmSupplierChange extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 变更单号
     */
    private String changeNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 变更字段
     */
    private String changeField;

    /**
     * 变更前值
     */
    private String beforeValue;

    /**
     * 变更后值
     */
    private String afterValue;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 审批日期
     */
    private LocalDate approveDate;

    /**
     * 审批结果
     */
    private Integer approveResult;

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