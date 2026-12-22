package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评标专家
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_tender_expert")
public class SrmTenderExpert extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 专家编号
     */
    private String expertNo;

    /**
     * 专家姓名
     */
    private String expertName;

    /**
     * 所属单位
     */
    private String orgName;

    /**
     * 专业领域
     */
    private String specialty;

    /**
     * 职称
     */
    private String title;

    /**
     * 专家证书号
     */
    private String certNo;

    /**
     * 回避单位
     */
    private String avoidSupplier;

    /**
     * 专家状态
     */
    private Integer expertStatus;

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