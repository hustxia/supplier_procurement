package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合同条款
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_contract_term")
public class SrmContractTerm extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购合同ID
     */
    private Long contractId;

    /**
     * 条款号
     */
    private String termNo;

    /**
     * 条款类型
     */
    private Integer termType;

    /**
     * 条款标题
     */
    private String termTitle;

    /**
     * 条款内容
     */
    private String termContent;

    /**
     * 是否关键条款
     */
    private Integer isKeyTerm;

    /**
     * 条款状态
     */
    private Integer termStatus;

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