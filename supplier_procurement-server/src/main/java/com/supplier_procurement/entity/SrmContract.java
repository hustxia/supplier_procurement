package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购合同
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_contract")
public class SrmContract extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 合同编号
     */
    private String contractNo;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 合同类型
     */
    private Integer contractType;

    /**
     * 合同金额
     */
    private BigDecimal contractAmount;

    /**
     * 税率
     */
    private BigDecimal taxRate;

    /**
     * 签订日期
     */
    private LocalDate signDate;

    /**
     * 生效日期
     */
    private LocalDate startDate;

    /**
     * 到期日期
     */
    private LocalDate endDate;

    /**
     * 付款条件
     */
    private String paymentTerm;

    /**
     * 交货地点
     */
    private String deliveryPlace;

    /**
     * 合同负责人
     */
    private String ownerName;

    /**
     * 签订状态
     */
    private Integer signStatus;

    /**
     * 履约状态
     */
    private Integer contractStatus;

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