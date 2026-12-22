package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购合规制度
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_compliance_policy")
public class SrmCompliancePolicy extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 制度编号
     */
    private String policyNo;

    /**
     * 制度名称
     */
    private String policyName;

    /**
     * 制度类型
     */
    private Integer policyType;

    /**
     * 发布日期
     */
    private LocalDate publishDate;

    /**
     * 归口部门
     */
    private String issueDept;

    /**
     * 制度版本
     */
    private String policyVersion;

    /**
     * 制度摘要
     */
    private String policyContent;

    /**
     * 制度状态
     */
    private Integer policyStatus;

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