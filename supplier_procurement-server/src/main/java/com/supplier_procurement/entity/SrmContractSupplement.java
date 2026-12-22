package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同补充协议
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_contract_supplement")
public class SrmContractSupplement extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购合同ID
     */
    private Long contractId;

    /**
     * 补充协议编号
     */
    private String supplementNo;

    /**
     * 补充协议名称
     */
    private String supplementName;

    /**
     * 补充金额
     */
    private BigDecimal supplementAmount;

    /**
     * 签订日期
     */
    private LocalDate signDate;

    /**
     * 变更说明
     */
    private String changeDesc;

    /**
     * 补充协议状态
     */
    private Integer supplementStatus;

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