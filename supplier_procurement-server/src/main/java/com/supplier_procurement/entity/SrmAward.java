package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 定标结果
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_award")
public class SrmAward extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 定标单号
     */
    private String awardNo;

    /**
     * 询价单ID
     */
    private Long rfqId;

    /**
     * 中标供应商ID
     */
    private Long supplierId;

    /**
     * 中标数量
     */
    private BigDecimal awardQty;

    /**
     * 中标金额
     */
    private BigDecimal awardAmount;

    /**
     * 定标日期
     */
    private LocalDate awardDate;

    /**
     * 审批人
     */
    private String approver;

    /**
     * 定标状态
     */
    private Integer awardStatus;

    /**
     * 定标理由
     */
    private String awardReason;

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