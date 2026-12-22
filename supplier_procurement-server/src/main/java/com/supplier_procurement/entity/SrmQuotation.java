package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商报价
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_quotation")
public class SrmQuotation extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 报价单号
     */
    private String quoteNo;

    /**
     * 询价单ID
     */
    private Long rfqId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 报价日期
     */
    private LocalDate quoteDate;

    /**
     * 币种
     */
    private String currency;

    /**
     * 税率
     */
    private BigDecimal taxRate;

    /**
     * 含税总价
     */
    private BigDecimal totalPrice;

    /**
     * 付款条件
     */
    private String paymentTerm;

    /**
     * 交货天数
     */
    private Integer deliveryDays;

    /**
     * 报价有效期至
     */
    private LocalDate validUntil;

    /**
     * 报价状态
     */
    private Integer quoteStatus;

    /**
     * 是否中标
     */
    private Integer isWin;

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