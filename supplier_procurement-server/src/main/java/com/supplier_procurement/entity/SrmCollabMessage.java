package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 协同消息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_collab_message")
public class SrmCollabMessage extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 接收供应商ID
     */
    private Long supplierId;

    /**
     * 消息类型
     */
    private Integer msgType;

    /**
     * 消息标题
     */
    private String msgTitle;

    /**
     * 消息内容
     */
    private String msgContent;

    /**
     * 关联单据号
     */
    private String bizNo;

    /**
     * 发送时间
     */
    private LocalDateTime sendTime;

    /**
     * 是否已读
     */
    private Integer readFlag;

    /**
     * 阅读时间
     */
    private LocalDateTime readTime;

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