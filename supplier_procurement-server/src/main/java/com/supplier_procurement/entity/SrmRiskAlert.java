package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 风险预警
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_risk_alert")
public class SrmRiskAlert extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 预警编号
     */
    private String alertNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 风险登记ID
     */
    private Long riskId;

    /**
     * 预警级别
     */
    private Integer alertLevel;

    /**
     * 预警内容
     */
    private String alertContent;

    /**
     * 预警日期
     */
    private LocalDate alertDate;

    /**
     * 触发规则
     */
    private String triggerRule;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 预警状态
     */
    private Integer alertStatus;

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