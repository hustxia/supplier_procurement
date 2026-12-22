package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 一揽子订单释放
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_blanket_release")
public class SrmBlanketRelease extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 释放单号
     */
    private String releaseNo;

    /**
     * 释放日期
     */
    private LocalDate releaseDate;

    /**
     * 释放数量
     */
    private BigDecimal releaseQty;

    /**
     * 释放金额
     */
    private BigDecimal releaseAmount;

    /**
     * 关联合同ID
     */
    private Long contractId;

    /**
     * 释放人
     */
    private String releaser;

    /**
     * 释放状态
     */
    private Integer releaseStatus;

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