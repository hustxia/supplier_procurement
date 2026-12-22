package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购员档案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_buyer")
public class SrmBuyer extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购员工号
     */
    private String buyerNo;

    /**
     * 采购员姓名
     */
    private String buyerName;

    /**
     * 所属采购组织ID
     */
    private Long orgId;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 电子邮箱
     */
    private String email;

    /**
     * 采购职级
     */
    private Integer buyerLevel;

    /**
     * 擅长品类
     */
    private String specialty;

    /**
     * 审批额度
     */
    private BigDecimal maxAmount;

    /**
     * 入职日期
     */
    private LocalDate entryDate;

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