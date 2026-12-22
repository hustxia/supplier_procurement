-- 协同消息 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS srm_collab_message (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  supplier_id bigint DEFAULT NULL COMMENT '接收供应商ID',
  msg_type tinyint DEFAULT NULL COMMENT '消息类型',
  msg_title varchar(128) DEFAULT NULL COMMENT '消息标题',
  msg_content varchar(512) DEFAULT NULL COMMENT '消息内容',
  biz_no varchar(64) DEFAULT NULL COMMENT '关联单据号',
  send_time datetime DEFAULT NULL COMMENT '发送时间',
  read_flag tinyint DEFAULT NULL COMMENT '是否已读',
  read_time datetime DEFAULT NULL COMMENT '阅读时间',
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
