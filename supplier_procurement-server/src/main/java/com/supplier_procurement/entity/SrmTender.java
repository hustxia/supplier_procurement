package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 招标项目
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender")
public class SrmTender extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 招标编号
     */
    private String tenderNo;

    /**
     * 招标项目名称
     */
    private String tenderName;

    /**
     * 招标方式
     */
    private Integer tenderType;

    /**
     * 预算金额
     */
    private BigDecimal budgetAmount;

    /**
     * 采购组织ID
     */
    private Long orgId;

    /**
     * 发布日期
     */
    private LocalDate publishDate;

    /**
     * 投标截止时间
     */
    private LocalDateTime bidDeadline;

    /**
     * 开标时间
     */
    private LocalDateTime openDate;

    /**
     * 项目负责人
     */
    private String ownerName;

    /**
     * 招标状态
     */
    private Integer tenderStatus;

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