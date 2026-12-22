package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购方付款账户
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_bank_account")
public class SrmBankAccount extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 账户名称
     */
    private String accountName;

    /**
     * 开户银行
     */
    private String bankName;

    /**
     * 银行账号
     */
    private String accountNo;

    /**
     * 币种
     */
    private String currency;

    /**
     * 账户类型
     */
    private Integer accountType;

    /**
     * 开户日期
     */
    private LocalDate openingDate;

    /**
     * 账户负责人
     */
    private String accountOwner;

    /**
     * 账户状态
     */
    private Integer accountStatus;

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