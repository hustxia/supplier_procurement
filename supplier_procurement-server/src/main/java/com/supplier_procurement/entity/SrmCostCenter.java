package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 成本中心
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_cost_center")
public class SrmCostCenter extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 成本中心编码
     */
    private String centerCode;

    /**
     * 成本中心名称
     */
    private String centerName;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 所属部门
     */
    private String deptName;

    /**
     * 负责人
     */
    private String manager;

    /**
     * 预算金额
     */
    private BigDecimal budgetAmount;

    /**
     * 已用金额
     */
    private BigDecimal usedAmount;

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