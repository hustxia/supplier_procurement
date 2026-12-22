package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商资质
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_qualification")
public class SrmSupplierQualification extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 资质类型
     */
    private String qualType;

    /**
     * 资质证书编号
     */
    private String qualNo;

    /**
     * 资质名称
     */
    private String qualName;

    /**
     * 发证机关
     */
    private String issuingAuthority;

    /**
     * 发证日期
     */
    private LocalDate issueDate;

    /**
     * 有效期至
     */
    private LocalDate qualExpireDate;

    /**
     * 资质附件
     */
    private String fileUrl;

    /**
     * 复核状态
     */
    private Integer reviewStatus;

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