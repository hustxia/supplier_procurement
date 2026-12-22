package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 贸易条款
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_incoterm")
public class SrmIncoterm extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 条款编码
     */
    private String termCode;

    /**
     * 条款名称
     */
    private String termName;

    /**
     * 英文名称
     */
    private String termNameEn;

    /**
     * 交货规则
     */
    private String deliveryRule;

    /**
     * 风险转移说明
     */
    private String riskTransfer;

    /**
     * 条款说明
     */
    private String termDesc;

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