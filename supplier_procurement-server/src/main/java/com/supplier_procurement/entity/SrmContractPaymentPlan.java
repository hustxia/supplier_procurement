package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同付款计划
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_contract_payment_plan")
public class SrmContractPaymentPlan extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购合同ID
     */
    private Long contractId;

    /**
     * 期次
     */
    private Integer periodNo;

    /**
     * 计划付款日期
     */
    private LocalDate planDate;

    /**
     * 付款比例
     */
    private BigDecimal payRatio;

    /**
     * 计划付款金额
     */
    private BigDecimal planAmount;

    /**
     * 款项性质
     */
    private String payType;

    /**
     * 付款状态
     */
    private Integer planStatus;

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