package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 投标保证金
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender_deposit")
public class SrmTenderDeposit extends BaseEntity {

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
     * 保证金单号
     */
    private String depositNo;

    /**
     * 保证金金额
     */
    private BigDecimal depositAmount;

    /**
     * 缴纳日期
     */
    private LocalDate payDate;

    /**
     * 退还日期
     */
    private LocalDate refundDate;

    /**
     * 退还金额
     */
    private BigDecimal refundAmount;

    /**
     * 保证金状态
     */
    private Integer depositStatus;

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