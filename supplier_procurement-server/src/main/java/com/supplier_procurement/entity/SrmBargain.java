package com.supplier_procurement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 议价谈判记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_bargain")
public class SrmBargain extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 询价单ID
     */
    private Long rfqId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    /**
     * 谈判轮次
     */
    private Integer bargainRound;

    /**
     * 谈判时间
     */
    private LocalDateTime bargainTime;

    /**
     * 议价前单价
     */
    private BigDecimal beforePrice;

    /**
     * 议价后单价
     */
    private BigDecimal afterPrice;

    /**
     * 降幅
     */
    private BigDecimal discountRate;

    /**
     * 记录人
     */
    private String recorder;

    /**
     * 谈判结果
     */
    private String bargainResult;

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