package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商来访登记
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_visit")
public class SrmSupplierVisit extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 来访单号
     */
    private String visitNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 来访人
     */
    private String visitorName;

    /**
     * 来访人数
     */
    private Integer visitorCount;

    /**
     * 来访日期
     */
    private LocalDate visitDate;

    /**
     * 来访事由
     */
    private String visitPurpose;

    /**
     * 接待人
     */
    private String hostName;

    /**
     * 会谈纪要
     */
    private String visitSummary;

    /**
     * 来访状态
     */
    private Integer visitStatus;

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