package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商注册申请
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_register")
public class SrmSupplierRegister extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 申请编号
     */
    private String applyNo;

    /**
     * 供应商名称
     */
    private String supplierName;

    /**
     * 统一社会信用代码
     */
    private String creditCode;

    /**
     * 法定代表人
     */
    private String legalPerson;

    /**
     * 联系人
     */
    private String contactName;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 申请品类
     */
    private String categoryName;

    /**
     * 申请日期
     */
    private LocalDate applyDate;

    /**
     * 来源渠道
     */
    private String sourceChannel;

    /**
     * 注册状态
     */
    private Integer registerStatus;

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