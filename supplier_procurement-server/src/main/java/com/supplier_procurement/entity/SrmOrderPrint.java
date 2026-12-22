package com.supplier_procurement.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 订单打印记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_order_print")
public class SrmOrderPrint extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 采购订单ID
     */
    private Long orderId;

    /**
     * 打印类型
     */
    private Integer printType;

    /**
     * 打印时间
     */
    private LocalDateTime printTime;

    /**
     * 打印人
     */
    private String printBy;

    /**
     * 打印份数
     */
    private Integer copies;

    /**
     * 打印机名称
     */
    private String printerName;

    /**
     * 打印状态
     */
    private Integer printStatus;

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