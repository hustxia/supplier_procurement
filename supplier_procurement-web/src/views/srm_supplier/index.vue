<template>
  <div class="app-container">
    <!-- <gen:begin key="vue-template"> -->
    <!-- 页头：一眼看清「我在哪个页面、这页能干什么」 -->
    <div class="page-head">
      <div class="page-head__main">
        <h2 class="page-title">供应商档案</h2>
        <p class="page-desc">维护供应商档案数据，可按条件筛选、编辑与导出</p>
      </div>
      <div class="page-head__meta">
        <span class="meta-pill">{{ total }} 条记录</span>
      </div>
    </div>
    <!-- 列表 -->
    <el-card shadow="never" class="table-card">
      <template #header><div class="card-header">
        <div class="card-title">
          <span class="title">供应商档案</span>
          <span class="subtitle">共 {{ total }} 条</span>
        </div>
        <div class="card-actions">
          <el-button v-hasPermi="['supplier_procurement_srm_supplier:add']" type="primary" icon="Plus" size="small" @click="openDialog()">新增供应商档案</el-button>
          <el-button icon="Download" size="small" @click="handleExport">导出</el-button>
        </div>
      </div></template>

      <el-table
        v-loading="loading"
        :data="list"
        class="data-table"
        stripe
        header-cell-class-name="table-head-cell"
        empty-text="暂无数据"
      >
        <el-table-column prop="supplierNo" label="供应商编码" min-width="140" show-overflow-tooltip />
        <el-table-column prop="supplierName" label="供应商名称" min-width="140" show-overflow-tooltip />
        <el-table-column prop="shortName" label="供应商简称" min-width="140" show-overflow-tooltip />
        <el-table-column prop="categoryId" label="供应商分类" width="138" align="right" show-overflow-tooltip  :formatter="(r)=>refText('categoryId', r.categoryId)" />
        <el-table-column prop="supplierType" label="供应商类型" width="130" align="right" show-overflow-tooltip  :formatter="(r)=>enumText('supplierType', r.supplierType)" />
        <el-table-column prop="creditCode" label="统一社会信用代码" min-width="152" show-overflow-tooltip />
        <el-table-column prop="legalPerson" label="法定代表人" min-width="140" show-overflow-tooltip />
        <el-table-column prop="registeredCapital" label="注册资本" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="regAddress" label="注册地址" min-width="140" show-overflow-tooltip />
        <el-table-column prop="contactName" label="联系人" min-width="140" show-overflow-tooltip />
        <el-table-column prop="contactPhone" label="联系电话" min-width="140" show-overflow-tooltip />
        <el-table-column prop="email" label="电子邮箱" min-width="140" show-overflow-tooltip />
        <el-table-column prop="bankName" label="开户银行" min-width="140" show-overflow-tooltip />
        <el-table-column prop="bankAccount" label="银行账号" min-width="140" show-overflow-tooltip />
        <el-table-column prop="taxNo" label="纳税人识别号" min-width="140" show-overflow-tooltip />
        <el-table-column prop="cooperationLevel" label="合作等级" width="130" align="right" show-overflow-tooltip />
        <el-table-column prop="firstCoopDate" label="首次合作日期" width="124" align="center" />
        <el-table-column prop="auditStatus" label="准入状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => enumText('auditStatus', row.auditStatus)" />
        <el-table-column prop="sort" label="排序" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => enumText('status', row.status)" />
        <el-table-column prop="remark" label="备注" min-width="140" show-overflow-tooltip />
        <el-table-column prop="ownerId" label="责任人" width="110" align="right" show-overflow-tooltip :formatter="(r)=>refText('ownerId', r.ownerId)" />
        <el-table-column prop="priority" label="优先级" width="110" align="right" show-overflow-tooltip  :formatter="(r)=>enumText('priority', r.priority)" />
        <el-table-column prop="source" label="来源" min-width="140" show-overflow-tooltip />
        <el-table-column prop="version" label="版本" min-width="140" show-overflow-tooltip />
        <el-table-column prop="effectiveDate" label="生效日期" width="120" align="center" />
        <el-table-column prop="expireDate" label="失效日期" width="120" align="center" />
        <el-table-column prop="attachmentCount" label="附件数" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="updateTime" label="更新时间" width="170" align="center" />
        <el-table-column label="操作" width="216" fixed="right" align="center">
          <template #default="{ row }">
            <el-button type="text" @click="openDetail(row)">详情</el-button>
            <el-button v-hasPermi="['supplier_procurement_srm_supplier:edit']" type="text" @click="openDialog(row)">编辑</el-button>
            <el-button v-hasPermi="['supplier_procurement_srm_supplier:remove']" type="text" class="danger-btn" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        class="pagination"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        :page-sizes="[10, 20, 50]"
        :page-size="query.size"
        v-model:current-page="query.page"
        @size-change="handleSizeChange"
        @current-change="fetchList"
      />
    </el-card>

    <!-- 新增/编辑弹窗 -->
    <el-dialog :title="form.id ? '编辑供应商档案' : '新增供应商档案'" v-model="dialogVisible" width="760px" top="6vh" class="form-dialog">
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="20">
          <el-col :span="12">
        <el-form-item label="供应商编码" prop="supplierNo">
          <el-input v-model="form.supplierNo" placeholder="请输入供应商编码" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商名称" prop="supplierName">
          <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商简称" prop="shortName">
          <el-input v-model="form.shortName" placeholder="请输入供应商简称" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商分类" prop="categoryId">
          <el-select v-model="form.categoryId" clearable filterable remote style="width: 100%" placeholder="输入关键字搜索" :remote-method="kw => vvSearchRef('categoryId', 'srm_supplier_category', 'category_name', kw)" :loading="vvRefLoading['categoryId']"><el-option v-for="o in vvRefOptions['categoryId'] || []" :key="o.id" :label="o.label" :value="o.id" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="供应商类型" prop="supplierType">
          <el-select v-model="form.supplierType" placeholder="请选择供应商类型" clearable style="width: 100%">
            <el-option v-for="d in []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="统一社会信用代码" prop="creditCode">
          <el-input v-model="form.creditCode" placeholder="请输入统一社会信用代码" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="法定代表人" prop="legalPerson">
          <el-input v-model="form.legalPerson" placeholder="请输入法定代表人" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="注册资本" prop="registeredCapital">
          <el-input-number v-model="form.registeredCapital" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="注册地址" prop="regAddress">
          <el-input v-model="form.regAddress" placeholder="请输入注册地址" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="联系人" prop="contactName">
          <el-input v-model="form.contactName" placeholder="请输入联系人" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="联系电话" prop="contactPhone">
          <el-input v-model="form.contactPhone" placeholder="请输入联系电话" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="电子邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入电子邮箱" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="开户银行" prop="bankName">
          <el-input v-model="form.bankName" placeholder="请输入开户银行" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="银行账号" prop="bankAccount">
          <el-input v-model="form.bankAccount" placeholder="请输入银行账号" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="纳税人识别号" prop="taxNo">
          <el-input v-model="form.taxNo" placeholder="请输入纳税人识别号" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="合作等级" prop="cooperationLevel">
          <el-select v-model="form.cooperationLevel" placeholder="请选择合作等级" clearable style="width: 100%">
            <el-option v-for="d in []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="首次合作日期" prop="firstCoopDate">
          <el-date-picker v-model="form.firstCoopDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择首次合作日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="准入状态" prop="auditStatus">
          <el-select v-model="form.auditStatus" placeholder="请选择准入状态" clearable style="width: 100%">
            <el-option v-for="d in enumMap.auditStatus || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="排序" prop="sort">
          <el-input-number v-model="form.sort" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态" clearable style="width: 100%">
            <el-option v-for="d in enumMap.status || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入备注" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="责任人" prop="ownerId">
          <el-select v-model="form.ownerId" clearable filterable remote style="width: 100%" placeholder="输入关键字搜索" :remote-method="kw => vvSearchRef('ownerId', 'srm_buyer', 'buyer_name', kw)" :loading="vvRefLoading['ownerId']"><el-option v-for="o in vvRefOptions['ownerId'] || []" :key="o.id" :label="o.label" :value="o.id" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="优先级" prop="priority">
          <el-select v-model="form.priority" clearable filterable style="width: 100%" placeholder="请选择"><el-option v-for="d in enumMap.priority || []" :key="d.value" :label="d.label" :value="d.value" /></el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="来源" prop="source">
          <el-input v-model="form.source" placeholder="请输入来源" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="版本" prop="version">
          <el-input v-model="form.version" placeholder="请输入版本" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="生效日期" prop="effectiveDate">
          <el-date-picker v-model="form.effectiveDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择生效日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="失效日期" prop="expireDate">
          <el-date-picker v-model="form.expireDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择失效日期" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="附件数" prop="attachmentCount">
          <el-input-number v-model="form.attachmentCount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
        </el-row>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>

    <!-- 详情抽屉（只读）。主子表：宽抽屉 + el-tabs，tab1 主表字段，tab2..N 每张明细一张只读表；
         数据复用 /with-children 一次拉全，不逐 tab 发请求 -->
    <el-drawer title="供应商档案详情" v-model="detailVisible" size="420px">
      <div class="detail-body">
        <div class="detail-row">
          <span class="detail-label">供应商编码</span>
          <span class="detail-value">{{ detail.supplierNo }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商名称</span>
          <span class="detail-value">{{ detail.supplierName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商简称</span>
          <span class="detail-value">{{ detail.shortName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商分类</span>
          <span class="detail-value">{{ refText('categoryId', detail.categoryId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">供应商类型</span>
          <span class="detail-value">{{ enumText('supplierType', detail.supplierType) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">统一社会信用代码</span>
          <span class="detail-value">{{ detail.creditCode }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">法定代表人</span>
          <span class="detail-value">{{ detail.legalPerson }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">注册资本</span>
          <span class="detail-value">{{ detail.registeredCapital }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">注册地址</span>
          <span class="detail-value">{{ detail.regAddress }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">联系人</span>
          <span class="detail-value">{{ detail.contactName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">联系电话</span>
          <span class="detail-value">{{ detail.contactPhone }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">电子邮箱</span>
          <span class="detail-value">{{ detail.email }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">开户银行</span>
          <span class="detail-value">{{ detail.bankName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">银行账号</span>
          <span class="detail-value">{{ detail.bankAccount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">纳税人识别号</span>
          <span class="detail-value">{{ detail.taxNo }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">合作等级</span>
          <span class="detail-value">{{ detail.cooperationLevel }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">首次合作日期</span>
          <span class="detail-value">{{ detail.firstCoopDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">准入状态</span>
          <span class="detail-value">{{ enumText('auditStatus', detail.auditStatus) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">排序</span>
          <span class="detail-value">{{ detail.sort }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">状态</span>
          <span class="detail-value">{{ enumText('status', detail.status) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">备注</span>
          <span class="detail-value">{{ detail.remark }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">责任人</span>
          <span class="detail-value">{{ refText('ownerId', detail.ownerId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">优先级</span>
          <span class="detail-value">{{ enumText('priority', detail.priority) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">来源</span>
          <span class="detail-value">{{ detail.source }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">版本</span>
          <span class="detail-value">{{ detail.version }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">生效日期</span>
          <span class="detail-value">{{ detail.effectiveDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">失效日期</span>
          <span class="detail-value">{{ detail.expireDate }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">附件数</span>
          <span class="detail-value">{{ detail.attachmentCount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">创建时间</span>
          <span class="detail-value">{{ detail.createTime }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">更新时间</span>
          <span class="detail-value">{{ detail.updateTime }}</span>
        </div>
      </div>
    </el-drawer>

    <!-- <gen:end key="vue-template"> -->
  </div>
</template>

<script>
import {
  getSrmSupplierList,
  exportSrmSupplier,
  createSrmSupplier,
  updateSrmSupplier,
  deleteSrmSupplier
} from '@/api/srm_supplier'
// 字典兜底、唯一性查重、导入失败明细下载都直接用通用 request，不依赖宿主是否提供专用 api 模块
import request from '@/utils/request'

const defaultForm = () => ({
  id: undefined,
  supplierNo: '',
  supplierName: '',
  shortName: '',
  categoryId: undefined,
  supplierType: '',
  creditCode: '',
  legalPerson: '',
  registeredCapital: undefined,
  regAddress: '',
  contactName: '',
  contactPhone: '',
  email: '',
  bankName: '',
  bankAccount: '',
  taxNo: '',
  cooperationLevel: '',
  firstCoopDate: undefined,
  auditStatus: '',
  sort: undefined,
  status: '',
  remark: '',
  ownerId: undefined,
  priority: undefined,
  source: '',
  version: '',
  effectiveDate: undefined,
  expireDate: undefined,
  attachmentCount: undefined,
})

export default {
  name: 'SrmSupplier',
  data() {
    return {
      // <gen:begin key="vue-data">
      loading: false,
      list: [],
      total: 0,
      query: { page: 1, size: 10 },
      dialogVisible: false,
      submitting: false,
      detailVisible: false,
      detail: {},
      dicts: { sys_status: [] },
      // <codegen-polish:data>
      enumMap: {
        auditStatus: [{ value: 0, label: '待审核' }, { value: 1, label: '审核中' }, { value: 2, label: '已通过' }, { value: 3, label: '已驳回' }],
        priority: [{ value: 0, label: '低' }, { value: 1, label: '中' }, { value: 2, label: '高' }, { value: 3, label: '紧急' }],
        status: [{ value: 0, label: '停用' }, { value: 1, label: '正常' }],
        supplierType: [{ value: 1, label: '生产厂家' }, { value: 2, label: '代理商' }, { value: 3, label: '贸易商' }, { value: 4, label: '服务商' }]
      },
      vvRefOptions: {},
      vvRefLoading: {},
      // </codegen-polish:data>

      rules: {
        supplierNo: [{ max: 64, message: '供应商编码长度不能超过64个字符', trigger: 'blur' }],
        supplierName: [{ max: 128, message: '供应商名称长度不能超过128个字符', trigger: 'blur' }],
        shortName: [{ max: 64, message: '供应商简称长度不能超过64个字符', trigger: 'blur' }],
        creditCode: [{ max: 64, message: '统一社会信用代码长度不能超过64个字符', trigger: 'blur' }],
        legalPerson: [{ max: 64, message: '法定代表人长度不能超过64个字符', trigger: 'blur' }],
        regAddress: [{ max: 255, message: '注册地址长度不能超过255个字符', trigger: 'blur' }],
        contactName: [{ max: 64, message: '联系人长度不能超过64个字符', trigger: 'blur' }],
        contactPhone: [{ max: 20, message: '联系电话长度不能超过20个字符', trigger: 'blur' }],
        email: [{ max: 64, message: '电子邮箱长度不能超过64个字符', trigger: 'blur' }],
        bankName: [{ max: 128, message: '开户银行长度不能超过128个字符', trigger: 'blur' }],
        bankAccount: [{ max: 64, message: '银行账号长度不能超过64个字符', trigger: 'blur' }],
        taxNo: [{ max: 64, message: '纳税人识别号长度不能超过64个字符', trigger: 'blur' }],
        remark: [{ max: 512, message: '备注长度不能超过512个字符', trigger: 'blur' }],
        source: [{ max: 64, message: '来源长度不能超过64个字符', trigger: 'blur' }],
        version: [{ max: 32, message: '版本长度不能超过32个字符', trigger: 'blur' }],
      },
      form: defaultForm()
      // <gen:end key="vue-data">
    }
  },
  created() {
    if (this.vvLoadRefs) this.vvLoadRefs()
    this.loadDicts()
    this.fetchList()
  },
  methods: {
    // <gen:begin key="vue-methods">
    async loadDicts() {
      const codes = ['sys_status']
      await Promise.all(codes.map(async code => {
        try {
          // 直接走通用 request，不依赖宿主工程是否提供 @/api/dict；
          // 宿主没有字典接口时这里会抛错，下面 catch 把选项降级为空数组，页面照常可用
          const res = await request({ url: '/api/demo/system/dict/data/type/' + code, method: 'get' })
          this.dicts[code] = (res && res.data) || []
        } catch (e) {
          this.dicts[code] = []
        }
      }))
    },
    dictText(code, value) {
      const hit = (this.dicts[code] || []).find(d => String(d.value) === String(value))
      return hit ? hit.label : (value === undefined || value === null ? '' : value)
    },
    async fetchList() {
      this.loading = true
      try {
        const res = await getSrmSupplierList(this.query)
        // api 层 getSrmSupplierList 以 toPageData 包装：data 里是 {list,total}，不是 MP 原始 {records,total}
        this.list = res.data.list || res.data.records || []
        this.total = res.data.total || 0
      } catch (e) {
        this.list = []
        this.total = 0
      } finally {
        this.loading = false
      }
    },
    handleSearch() {
      this.query.page = 1
      this.fetchList()
    },
    handleReset() {
      this.query = { page: 1, size: this.query.size }
      this.fetchList()
    },
    handleSizeChange(size) {
      this.query.size = size
      this.query.page = 1
      this.fetchList()
    },
    openDetail(row) {
      this.detail = row || {}
      this.detailVisible = true
    },
    openDialog(row) {
      this.form = row ? { ...defaultForm(), ...row } : defaultForm()
      this.dialogVisible = true
      this.$nextTick(() => {
        if (this.$refs.form) this.$refs.form.clearValidate()
      })
    },
    async submitForm() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.submitting = true
      try {
        if (this.form.id) {
          await updateSrmSupplier(this.form.id, this.form)
        } else {
          await createSrmSupplier(this.form)
        }
        this.$message.success(this.form.id ? '更新成功' : '创建成功')
        this.dialogVisible = false
        this.fetchList()
      } catch (e) {
        // 拦截器已提示；V9.17 唯一冲突(400)时按 data.field 把红字落到对应表单项，弹窗不关

      } finally {
        this.submitting = false
      }
    },
    handleDelete(row) {
      this.$confirm(`确定删除该供应商档案吗？`, '提示', { type: 'warning' })
        .then(async () => {
          await deleteSrmSupplier(row.id)
          this.$message.success('删除成功')
          if (this.list.length === 1 && this.query.page > 1) this.query.page--
          this.fetchList()
        })
        .catch(() => {})
    },
    async handleExport() {
      try {
        const res = await exportSrmSupplier(this.query)
        const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
        const url = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = url
        a.download = '供应商档案.xlsx'
        a.click()
        window.URL.revokeObjectURL(url)
      } catch (e) { /* 拦截器已提示 */ }
    },

    // <codegen-polish:methods>
    enumText(field, value) {
  const list = (this.enumMap && this.enumMap[field]) || []
  const hit = list.find(d => String(d.value) === String(value))
  return hit ? hit.label : (value === undefined || value === null ? '' : value)
},
    async vvSearchRef(field, refTable, label, keyword) {
  // Vue3 没有 this.$set：对象新增属性直接赋值即可响应
  this.vvRefLoading[field] = true
  try {
    const res = await request({ url: '/' + this.$options.name.replace(/([a-z0-9])([A-Z])/g, '$1_$2').toLowerCase() + '/options', method: 'get', params: { refTable, label, keyword: keyword || '' } })
    this.vvRefOptions[field] = (res && res.data) || []
  } catch (e) {
    this.vvRefOptions[field] = []
  } finally {
    this.vvRefLoading[field] = false
  }
},
    refText(field, value) {
  if (value === undefined || value === null || value === '') return ''
  const hit = (this.vvRefOptions[field] || []).find(o => String(o.id) === String(value))
  return hit ? hit.label : String(value)
},
    vvLoadRefs() {
  const all = {ownerId: ['srm_buyer', 'buyer_name'], categoryId: ['srm_supplier_category', 'category_name']}
  Object.keys(all).forEach(f => this.vvSearchRef(f, all[f][0], all[f][1], ''))
},
    // </codegen-polish:methods>
    // <gen:end key="vue-methods">
    // ===== 以下为手写区：自定义方法写在这里，重新生成不会被覆盖 =====
  }
}
</script>

<style scoped>
/* <gen:begin key="vue-style"> */
/* ===== 语义变量：全局 :global(:root) 兜底 teleport 弹窗，组件根再定义一次保证 scoped 生效 ===== */
:global(:root){
  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

.app-container {
  padding: 0;
  background: transparent;

  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

/* ===== 页头 ===== */
.page-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 14px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--app-border);
}

.page-title {
  margin: 0;
  font-size: 21px;
  font-weight: 700;
  color: var(--app-text);
  letter-spacing: 0.2px;
}

.page-desc {
  margin: 6px 0 0;
  font-size: 12px;
  color: var(--app-text-secondary);
}

.page-head__meta {
  display: flex;
  align-items: center;
  gap: 8px;
  padding-top: 4px;
}

.meta-pill {
  padding: 3px 10px;
  border: 1px solid var(--app-border);
  border-radius: 4px;
  background: transparent;
  color: var(--app-primary);
  font-family: var(--app-mono);
  font-size: 12px;
  font-weight: 500;
}

/* ===== 卡片：去阴影，1px 边框建层级 ===== */
.filter-card,
.table-card {
  border: 1px solid var(--app-border);
  border-radius: 6px;
  box-shadow: none;
}

.filter-card {
  margin-bottom: 14px;
}

.filter-card :deep(.el-card__body) {
  padding: 16px 18px 2px;
}

.filter-card :deep(.el-form-item) {
  margin-right: 16px;
  margin-bottom: 14px;
}

.filter-card :deep(.el-form-item__label) {
  color: var(--app-text-secondary);
  font-size: 13px;
}

.table-card :deep(.el-card__header) {
  padding: 12px 18px;
  border-bottom: 1px solid var(--app-border);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-title {
  display: flex;
  align-items: baseline;
}

.card-title .title {
  font-size: 15px;
  font-weight: 700;
  color: var(--app-text);
}

.card-title .subtitle {
  margin-left: 10px;
  font-size: 12px;
  color: var(--app-text-placeholder);
}

.card-actions :deep(.el-button + .el-button) {
  margin-left: 8px;
}

/* ===== 表格 ===== */
.data-table :deep(.table-head-cell) {
  background: var(--app-bg-hover) !important;
  color: var(--app-text-secondary);
  font-weight: 600;
}

.data-table :deep(td) {
  padding: 10px 0;
}

.data-table :deep(.el-table__row:hover > td) {
  background: var(--app-bg-hover);
}

/* 状态标签：色点 + 文字 + 边框三重编码，色点跟随 currentColor */
.data-table :deep(.el-tag) {
  border-radius: 3px;
  border: 1px solid currentColor;
}

.data-table :deep(.el-tag::before) {
  content: '';
  display: inline-block;
  width: 6px;
  height: 6px;
  margin-right: 5px;
  border-radius: 50%;
  background: currentColor;
  vertical-align: 1px;
}

/* 数据列等宽：ID/数字/日期 */
.data-table :deep(.cell) {
  font-variant-numeric: tabular-nums;
}

.data-table :deep(.el-button--text) {
  padding: 3px 6px;
  color: var(--app-primary);
  font-weight: 400;
}

/* ===== 分页：细边框，选中态实心 ===== */
.pagination {
  margin-top: 16px;
  text-align: right;
}

.pagination :deep(.el-pager li) {
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-family: var(--app-mono);
}

.pagination :deep(.el-pager li.is-active) {
  border-color: var(--app-primary);
  color: var(--app-primary);
}

.danger-btn {
  color: var(--app-danger);
}

/* ===== 子表 / 详情 / 导入 ===== */
.child-bar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.child-tip {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.import-summary {
  margin-bottom: 8px;
}

.import-tpl-tip {
  margin-bottom: 10px;
  padding: 8px 12px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-size: 12px;
  line-height: 1.7;
  color: var(--app-text-secondary);
}

.import-summary .ok {
  color: var(--app-success);
}

.import-summary .bad {
  color: var(--app-danger);
}

.import-fail-box {
  max-height: 200px;
  overflow: auto;
  padding: 8px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
}

.import-fail-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
  font-weight: 600;
}

.import-fail {
  color: var(--app-danger);
  font-size: 12px;
  line-height: 20px;
}

.import-fail-more {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.child-table {
  margin-bottom: 8px;
}

.detail-body {
  padding: 0 20px;
}

.detail-row {
  display: flex;
  padding: 8px 0;
  border-bottom: 1px solid var(--app-border);
  font-size: 13px;
}

.detail-label {
  width: 110px;
  color: var(--app-text-secondary);
  flex-shrink: 0;
}

.detail-value {
  color: var(--app-text);
  word-break: break-all;
}

.import-result {
  margin-top: 12px;
  font-size: 13px;
}

</style>
<!-- <gen:end key="vue-style"> -->