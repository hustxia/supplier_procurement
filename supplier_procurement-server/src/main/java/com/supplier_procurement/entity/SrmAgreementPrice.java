package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 框架协议价格
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_agreement_price")
public class SrmAgreementPrice extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 框架协议ID
     */
    private Long agreementId;

    /**
     * 物料ID
     */
    private Long materialId;

    /**
     * 协议单价
     */
    private BigDecimal agreedPrice;

    /**
     * 最小起订量
     */
    private BigDecimal minQty;

    /**
     * 单次上限
     */
    private BigDecimal maxQty;

    /**
     * 价格生效日
     */
    private LocalDate priceStartDate;

    /**
     * 价格失效日
     */
    private LocalDate priceEndDate;

    /**
     * 价格状态
     */
    private Integer priceStatus;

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