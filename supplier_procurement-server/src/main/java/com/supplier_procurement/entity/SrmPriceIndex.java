package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 物料价格指数
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_price_index")
public class SrmPriceIndex extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 指数期间
     */
    private String indexPeriod;

    /**
     * 价格指数
     */
    private BigDecimal priceIndex;

    /**
     * 基准价
     */
    private BigDecimal basePrice;

    /**
     * 当期价
     */
    private BigDecimal currentPrice;

    /**
     * 环比涨跌
     */
    private BigDecimal changeRate;

    /**
     * 发布日
     */
    private LocalDate indexDate;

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