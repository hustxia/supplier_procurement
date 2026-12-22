package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 多轮报价
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quote_round")
public class SrmQuoteRound extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 询价单ID
     */
    private Long rfqId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 报价轮次
     */
    private Integer roundNo;

    /**
     * 本轮单价
     */
    private BigDecimal quotePrice;

    /**
     * 本轮总价
     */
    private BigDecimal quoteTotal;

    /**
     * 提交时间
     */
    private LocalDateTime submitTime;

    /**
     * 报价轮次状态
     */
    private Integer roundStatus;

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