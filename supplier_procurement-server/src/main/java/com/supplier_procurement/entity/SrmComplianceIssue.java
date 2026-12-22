package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合规问题整改
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_compliance_issue")
public class SrmComplianceIssue extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 合规问题编号
     */
    private String issueNo;

    /**
     * 合规检查ID
     */
    private Long checkId;

    /**
     * 问题级别
     */
    private Integer issueLevel;

    /**
     * 问题描述
     */
    private String issueDesc;

    /**
     * 整改要求
     */
    private String rectifyReq;

    /**
     * 整改责任人
     */
    private String ownerName;

    /**
     * 整改期限
     */
    private LocalDate deadline;

    /**
     * 整改结果
     */
    private String rectifyResult;

    /**
     * 整改进度
     */
    private Integer rectifyStatus;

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