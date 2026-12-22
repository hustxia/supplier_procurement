package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 询价单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_rfq")
public class SrmRfq extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 询价单号
     */
    private String rfqNo;

    /**
     * 询价标题
     */
    private String rfqTitle;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 询价数量
     */
    private BigDecimal qty;

    /**
     * 计量单位
     */
    private String unit;

    /**
     * 质量要求
     */
    private String qualityReq;

    /**
     * 交货地点
     */
    private String deliveryPlace;

    /**
     * 要求交货日期
     */
    private LocalDate deliveryDate;

    /**
     * 报价截止时间
     */
    private LocalDateTime quoteDeadline;

    /**
     * 采购员
     */
    private String buyerName;

    /**
     * 询价状态
     */
    private Integer rfqStatus;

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