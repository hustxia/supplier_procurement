package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 比价分析
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_price_comparison")
public class SrmPriceComparison extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 询价单ID
     */
    private Long rfqId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 报价单价
     */
    private BigDecimal quotePrice;

    /**
     * 平均报价
     */
    private BigDecimal avgPrice;

    /**
     * 最低报价
     */
    private BigDecimal lowestPrice;

    /**
     * 偏离度
     */
    private BigDecimal diffRate;

    /**
     * 价格排名
     */
    private Integer priceRank;

    /**
     * 是否推荐
     */
    private Integer recommendFlag;

    /**
     * 推荐理由
     */
    private String recommendReason;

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