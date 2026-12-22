package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 履约担保
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_contract_guarantee")
public class SrmContractGuarantee extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购合同ID
     */
    private Long contractId;

    /**
     * 担保类型
     */
    private Integer guaranteeType;

    /**
     * 保函编号
     */
    private String guaranteeNo;

    /**
     * 担保金额
     */
    private BigDecimal guaranteeAmount;

    /**
     * 担保比例
     */
    private BigDecimal guaranteeRatio;

    /**
     * 担保开始
     */
    private LocalDate startDate;

    /**
     * 担保结束
     */
    private LocalDate endDate;

    /**
     * 担保人
     */
    private String guarantor;

    /**
     * 担保状态
     */
    private Integer guaranteeStatus;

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