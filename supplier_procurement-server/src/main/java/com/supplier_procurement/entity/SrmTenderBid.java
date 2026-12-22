package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 投标开标记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender_bid")
public class SrmTenderBid extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 招标项目ID
     */
    private Long tenderId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 投标编号
     */
    private String bidNo;

    /**
     * 投标文件提交时间
     */
    private LocalDateTime submitTime;

    /**
     * 投标报价
     */
    private BigDecimal bidAmount;

    /**
     * 密封状态
     */
    private Integer sealStatus;

    /**
     * 开标时间
     */
    private LocalDateTime openTime;

    /**
     * 开标报价
     */
    private BigDecimal openPrice;

    /**
     * 评标状态
     */
    private Integer bidStatus;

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