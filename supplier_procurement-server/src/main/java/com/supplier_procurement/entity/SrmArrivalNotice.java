package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 到货通知
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_arrival_notice")
public class SrmArrivalNotice extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 到货通知单号
     */
    private String arrivalNo;

    /**
     * 发货通知单ID
     */
    private Long noteId;

    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 到货时间
     */
    private LocalDateTime arrivalDate;

    /**
     * 收货仓库
     */
    private String warehouse;

    /**
     * 到货总数
     */
    private BigDecimal totalQty;

    /**
     * 收货经办人
     */
    private String handler;

    /**
     * 到货状态
     */
    private Integer arrivalStatus;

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