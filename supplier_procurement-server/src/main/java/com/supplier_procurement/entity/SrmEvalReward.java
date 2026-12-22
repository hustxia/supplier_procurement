package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 供应商奖惩记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_eval_reward")
public class SrmEvalReward extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 奖惩单号
     */
    private String rewardNo;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 评估结果ID
     */
    private Long resultId;

    /**
     * 奖惩类型
     */
    private Integer rewardType;

    /**
     * 奖惩内容
     */
    private String rewardContent;

    /**
     * 奖惩金额
     */
    private BigDecimal rewardAmount;

    /**
     * 记录日期
     */
    private LocalDate recordDate;

    /**
     * 执行状态
     */
    private Integer rewardStatus;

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