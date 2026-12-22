package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合规检查
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_compliance_check")
public class SrmComplianceCheck extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 检查单号
     */
    private String checkNo;

    /**
     * 检查名称
     */
    private String checkName;

    /**
     * 检查类型
     */
    private Integer checkType;

    /**
     * 检查日期
     */
    private LocalDate checkDate;

    /**
     * 检查范围
     */
    private String checkScope;

    /**
     * 检查组长
     */
    private String checkLead;

    /**
     * 检查结果
     */
    private Integer checkResult;

    /**
     * 问题数量
     */
    private Integer issueCount;

    /**
     * 检查状态
     */
    private Integer checkStatus;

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