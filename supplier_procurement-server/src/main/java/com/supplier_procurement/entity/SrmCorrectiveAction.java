package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 纠正措施单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_corrective_action")
public class SrmCorrectiveAction extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 整改单号
     */
    private String scarNo;

    /**
     * 质量问题ID
     */
    private Long issueId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 提出日期
     */
    private LocalDate requireDate;

    /**
     * 回复截止日期
     */
    private LocalDate replyDeadline;

    /**
     * 根本原因
     */
    private String rootCause;

    /**
     * 纠正措施
     */
    private String correctiveAction;

    /**
     * 预防措施
     */
    private String preventiveAction;

    /**
     * 供应商回复
     */
    private String supplierReply;

    /**
     * 验证结果
     */
    private Integer verifyResult;

    /**
     * 验证日期
     */
    private LocalDate verifyDate;

    /**
     * 整改进度
     */
    private Integer scarStatus;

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