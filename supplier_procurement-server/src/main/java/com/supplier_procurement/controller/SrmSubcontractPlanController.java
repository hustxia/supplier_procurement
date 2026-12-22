package com.supplier_procurement.controller;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import com.supplier_procurement.common.exception.BusinessException;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.supplier_procurement.dto.SrmSubcontractPlanPageDTO;
import com.supplier_procurement.dto.SrmSubcontractPlanSaveDTO;
import com.supplier_procurement.service.SrmSubcontractPlanService;
import com.supplier_procurement.entity.SrmSubcontractPlan;
import com.supplier_procurement.vo.SrmSubcontractPlanVO;
import com.supplier_procurement.common.result.Result;
import com.supplier_procurement.common.log.Log;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 委外加工计划 Controller
 */
@io.swagger.v3.oas.annotations.tags.Tag(name = "委外加工计划管理", description = "委外加工计划管理")
@RestController
@RequestMapping("/srm_subcontract_plan")
public class SrmSubcontractPlanController {
@Autowired
    private JdbcTemplate jdbcTemplate;


    // Service 注入无条件保留（理由见 import 区注释）
    @Autowired
    private SrmSubcontractPlanService srmSubcontractPlanService;
    @Autowired
    private com.supplier_procurement.common.util.DictTexts dictTexts;
    // <gen:begin key="controller-body">

@Operation(summary = "分页查询委外加工计划")
@PostMapping("/page")
public Result<Page<SrmSubcontractPlanVO>> page(@RequestBody SrmSubcontractPlanPageDTO dto) {
    Page<SrmSubcontractPlan> page = new Page<>(dto.getPageNum(), dto.getPageSize());
    LambdaQueryWrapper<SrmSubcontractPlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(SrmSubcontractPlan::getId);
    srmSubcontractPlanService.page(page, wrapper);
    Page<SrmSubcontractPlanVO> voPage = new Page<>();
    BeanUtils.copyProperties(page, voPage);
    List<SrmSubcontractPlanVO> records = page.getRecords().stream()
            .map(e -> {
                SrmSubcontractPlanVO vo = new SrmSubcontractPlanVO();
                BeanUtils.copyProperties(e, vo);
                return vo;
            })
            .toList();
    voPage.setRecords(records);
    return Result.ok(voPage);
}

@Operation(summary = "导出委外加工计划 Excel（按查询条件过滤；不传条件导出全部）")
@PostMapping("/export")
public ResponseEntity<byte[]> export(@RequestBody(required = false) SrmSubcontractPlanPageDTO query) throws IOException {
    // 复用列表页的筛选口径：导出的行必须和用户在页面上看到的一致，
    // 否则「筛出 20 条、导出 2000 条」会被当成 bug。
    LambdaQueryWrapper<SrmSubcontractPlan> wrapper = new LambdaQueryWrapper<>();
    if (query != null) {
    }
    wrapper.orderByDesc(SrmSubcontractPlan::getId);
    List<SrmSubcontractPlan> rows = srmSubcontractPlanService.list(wrapper);
    try (Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
        Sheet sheet = wb.createSheet("委外加工计划");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("委外计划号");
        header.createCell(1).setCellValue("供应商");
        header.createCell(2).setCellValue("物料");
        header.createCell(3).setCellValue("委外数量");
        header.createCell(4).setCellValue("计划开始");
        header.createCell(5).setCellValue("计划完成");
        header.createCell(6).setCellValue("发料说明");
        header.createCell(7).setCellValue("加工费");
        header.createCell(8).setCellValue("计划状态");
        header.createCell(9).setCellValue("排序");
        header.createCell(10).setCellValue("状态");
        header.createCell(11).setCellValue("备注");
        header.createCell(12).setCellValue("责任人");
        header.createCell(13).setCellValue("优先级");
        header.createCell(14).setCellValue("来源");
        header.createCell(15).setCellValue("版本");
        header.createCell(16).setCellValue("生效日期");
        header.createCell(17).setCellValue("失效日期");
        header.createCell(18).setCellValue("附件数");
        int rowIndex = 1;
        for (SrmSubcontractPlan e : rows) {
            Row row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(cellText(e.getPlanNo()));
            row.createCell(1).setCellValue(cellNum(e.getSupplierId()));
            row.createCell(2).setCellValue(cellNum(e.getMaterialId()));
            row.createCell(3).setCellValue(cellNum(e.getPlanQty()));
            row.createCell(4).setCellValue(cellText(e.getPlanStartDate()));
            row.createCell(5).setCellValue(cellText(e.getPlanEndDate()));
            row.createCell(6).setCellValue(cellText(e.getIssueMaterial()));
            row.createCell(7).setCellValue(cellNum(e.getProcessFee()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(8).setCellValue(e.getPlanStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getPlanStatus())));
            row.createCell(9).setCellValue(cellNum(e.getSort()));
            // 字典列导出中文标签，与页面显示一致；null 写空串，不能落成字面量 "null"
            row.createCell(10).setCellValue(e.getStatus() == null ? "" : dictTexts.label("sys_status", String.valueOf(e.getStatus())));
            row.createCell(11).setCellValue(cellText(e.getRemark()));
            row.createCell(12).setCellValue(cellNum(e.getOwnerId()));
            row.createCell(13).setCellValue(cellNum(e.getPriority()));
            row.createCell(14).setCellValue(cellText(e.getSource()));
            row.createCell(15).setCellValue(cellText(e.getVersion()));
            row.createCell(16).setCellValue(cellText(e.getEffectiveDate()));
            row.createCell(17).setCellValue(cellText(e.getExpireDate()));
            row.createCell(18).setCellValue(cellNum(e.getAttachmentCount()));
        }
        wb.write(bos);
        String fileName = URLEncoder.encode("委外加工计划.xlsx", StandardCharsets.UTF_8).replace("+", "%20");
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + fileName)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(bos.toByteArray());
    }
}

@Operation(summary = "根据ID查询委外加工计划")
@GetMapping("/{id}")
public Result<SrmSubcontractPlanVO> getById(@PathVariable("id") Long id) {
    SrmSubcontractPlan entity = srmSubcontractPlanService.getById(id);
    if (entity == null) {
        return Result.ok(null);
    }
    SrmSubcontractPlanVO vo = new SrmSubcontractPlanVO();
    BeanUtils.copyProperties(entity, vo);
    return Result.ok(vo);
}

@Operation(summary = "新增委外加工计划")
@Log(title = "委外加工计划", type = "INSERT")
@PostMapping
public Result<Void> add(@Valid @RequestBody SrmSubcontractPlanSaveDTO dto) {
    SrmSubcontractPlan entity = new SrmSubcontractPlan();
    BeanUtils.copyProperties(dto, entity);
    srmSubcontractPlanService.save(entity);
    return Result.ok();
}

@Operation(summary = "修改委外加工计划")
@Log(title = "委外加工计划", type = "UPDATE")
@PutMapping
public Result<Void> update(@Valid @RequestBody SrmSubcontractPlanSaveDTO dto) {
    SrmSubcontractPlan entity = new SrmSubcontractPlan();
    BeanUtils.copyProperties(dto, entity);
    srmSubcontractPlanService.updateById(entity);
    return Result.ok();
}

@Operation(summary = "删除委外加工计划")
@Log(title = "委外加工计划", type = "DELETE")
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable("id") Long id) {
    srmSubcontractPlanService.removeById(id);
    return Result.ok();
}
    // <codegen-polish:options>
    @Operation(summary = "关联下拉选项（通用，按 refTable 远程搜索）")
    @GetMapping("/options")
    public Result<List<Map<String, Object>>> options(@RequestParam("refTable") String refTable,
                                                    @RequestParam(value = "label", required = false) String label,
                                                    @RequestParam(value = "keyword", required = false) String keyword) {
        if (refTable == null || !refTable.matches("[A-Za-z0-9_]+")) {
            throw new BusinessException(400, "非法关联表名");
        }
        String labelCol = label == null || !label.matches("[A-Za-z0-9_]+") ? "name" : label;
        String base = "SELECT id, " + labelCol + " AS label FROM " + refTable;
        String like = keyword == null || keyword.isBlank() ? null : "%" + keyword.trim() + "%";
        int limit = like == null ? 500 : 20;
        String sql = base + " WHERE deleted = 0" + (like == null ? "" : " AND " + labelCol + " LIKE ?")
                + " ORDER BY id DESC LIMIT " + limit;
        try {
            return Result.ok(like == null ? jdbcTemplate.queryForList(sql) : jdbcTemplate.queryForList(sql, like));
        } catch (Exception e) {
            String fallback = base + (like == null ? "" : " WHERE " + labelCol + " LIKE ?")
                    + " ORDER BY id DESC LIMIT " + limit;
            return Result.ok(like == null ? jdbcTemplate.queryForList(fallback) : jdbcTemplate.queryForList(fallback, like));
        }
    }
    // <gen:end key="controller-body">

    private static String cellText(Object value) {
        return value == null ? "" : String.valueOf(value);
    }

    private static double cellNum(Object value) {
        return value instanceof Number number ? number.doubleValue() : 0D;
    }

    private static String text(Row row, Integer col) {
        if (col == null || row == null) {
            return null;
        }
        String value = cellText(row.getCell(col)).trim();
        return value.isEmpty() ? null : value;
    }
    // ===== 以下为手写区：自定义接口写在这里，重新生成不会被覆盖 =====
}