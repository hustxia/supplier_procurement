package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购员负责品类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_buyer_category")
public class SrmBuyerCategory extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购员ID
     */
    private Long buyerId;

    /**
     * 物料分类ID
     */
    private Long categoryId;

    /**
     * 授权类型
     */
    private Integer authType;

    /**
     * 授权金额上限
     */
    private BigDecimal limitAmount;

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