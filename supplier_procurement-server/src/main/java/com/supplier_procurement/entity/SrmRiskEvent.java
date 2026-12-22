package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 风险事件登记
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_risk_event")
public class SrmRiskEvent extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 事件编号
     */
    private String eventNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 风险类型
     */
    private Integer riskType;

    /**
     * 发生日期
     */
    private LocalDate eventDate;

    /**
     * 事件描述
     */
    private String eventDesc;

    /**
     * 损失金额
     */
    private BigDecimal lossAmount;

    /**
     * 事件级别
     */
    private Integer eventLevel;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 事件状态
     */
    private Integer eventStatus;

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