package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商体系证书
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_supplier_cert")
public class SrmSupplierCert extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 证书类型
     */
    private String certType;

    /**
     * 证书编号
     */
    private String certNo;

    /**
     * 认证机构
     */
    private String certBody;

    /**
     * 发证日期
     */
    private LocalDate issueDate;

    /**
     * 到期日期
     */
    private LocalDate certExpireDate;

    /**
     * 认证范围
     */
    private String certScope;

    /**
     * 证书状态
     */
    private Integer certStatus;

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