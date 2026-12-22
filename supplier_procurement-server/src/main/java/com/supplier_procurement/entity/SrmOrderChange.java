package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 订单变更记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_order_change")
public class SrmOrderChange extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 变更类型
     */
    private Integer changeType;

    /**
     * 变更前数量
     */
    private BigDecimal beforeQty;

    /**
     * 变更后数量
     */
    private BigDecimal afterQty;

    /**
     * 变更前单价
     */
    private BigDecimal beforePrice;

    /**
     * 变更后单价
     */
    private BigDecimal afterPrice;

    /**
     * 原交货日期
     */
    private LocalDate beforeDate;

    /**
     * 变更后交货日期
     */
    private LocalDate afterDate;

    /**
     * 变更原因
     */
    private String changeReason;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 确认状态
     */
    private Integer confirmStatus;

    /**
     * 确认时间
     */
    private LocalDateTime confirmTime;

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