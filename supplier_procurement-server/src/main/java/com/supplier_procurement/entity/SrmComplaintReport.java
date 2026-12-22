package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采购举报投诉
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_complaint_report")
public class SrmComplaintReport extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 举报编号
     */
    private String reportNo;

    /**
     * 举报类型
     */
    private Integer reportType;

    /**
     * 举报来源
     */
    private Integer reportSource;

    /**
     * 被举报人
     */
    private String reportedPerson;

    /**
     * 举报内容
     */
    private String reportContent;

    /**
     * 举报日期
     */
    private LocalDate reportDate;

    /**
     * 调查结果
     */
    private String investigateResult;

    /**
     * 处理人
     */
    private String handler;

    /**
     * 举报状态
     */
    private Integer reportStatus;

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