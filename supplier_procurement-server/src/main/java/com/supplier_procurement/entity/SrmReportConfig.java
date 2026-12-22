package com.supplier_procurement.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.supplier_procurement.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 报表配置
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("srm_report_config")
public class SrmReportConfig extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 报表编码
     */
    private String reportCode;

    /**
     * 报表名称
     */
    private String reportName;

    /**
     * 报表类型
     */
    private Integer reportType;

    /**
     * 统计维度
     */
    private String dimensionDesc;

    /**
     * 图表类型
     */
    private String chartType;

    /**
     * 刷新周期
     */
    private String refreshCycle;

    /**
     * 报表状态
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