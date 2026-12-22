package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购风险登记册
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_risk_register")
public class SrmRiskRegister extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 风险编号
     */
    private String riskNo;

    /**
     * 风险名称
     */
    private String riskName;

    /**
     * 风险类型
     */
    private Integer riskType;

    /**
     * 风险等级
     */
    private Integer riskLevel;

    /**
     * 发生概率
     */
    private Integer occurProbability;

    /**
     * 风险描述
     */
    private String riskDesc;

    /**
     * 应对策略
     */
    private Integer responseStrategy;

    /**
     * 风险责任人
     */
    private String ownerName;

    /**
     * 风险状态
     */
    private Integer riskStatus;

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