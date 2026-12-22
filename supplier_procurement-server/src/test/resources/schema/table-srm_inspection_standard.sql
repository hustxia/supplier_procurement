-- 检验标准 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS srm_inspection_standard (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  standard_code varchar(32) DEFAULT NULL COMMENT '标准编码',
  material_id bigint DEFAULT NULL COMMENT '物料ID',
  check_item varchar(128) DEFAULT NULL COMMENT '检验项目',
  standard_value varchar(64) DEFAULT NULL COMMENT '标准值',
  tolerance varchar(32) DEFAULT NULL COMMENT '允差',
  check_method varchar(64) DEFAULT NULL COMMENT '检验方法',
  inspect_level tinyint DEFAULT NULL COMMENT '检验水平',
  standard_status tinyint DEFAULT NULL COMMENT '标准状态',
  sort int DEFAULT NULL COMMENT '排序',
  status tinyint DEFAULT NULL COMMENT '状态',
  remark varchar(512) DEFAULT NULL COMMENT '备注',
  owner_id bigint DEFAULT NULL COMMENT '责任人ID',
  priority tinyint DEFAULT NULL COMMENT '优先级',
  source varchar(64) DEFAULT NULL COMMENT '来源',
  version varchar(32) DEFAULT NULL COMMENT '版本',
  effective_date date DEFAULT NULL COMMENT '生效日期',
  expire_date date DEFAULT NULL COMMENT '失效日期',
  attachment_count int DEFAULT NULL COMMENT '附件数',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
