<template>
  <div class="inheritor-audit">
    <el-card>
      <div slot="header" class="clearfix">
        <span>传承人资质审核</span>
        <el-select
          v-model="auditStatus"
          placeholder="审核状态"
          style="width: 150px; float: right"
        >
          <el-option label="待审核" value="pending"></el-option>
          <el-option label="已通过" value="passed"></el-option>
          <el-option label="已驳回" value="rejected"></el-option>
        </el-select>
      </div>

      <!-- 审核列表 -->
      <el-table
        :data="auditList"
        border
        stripe
        style="width: 100%; margin-top: 20px"
      >
        <el-table-column prop="id" label="申请人ID" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名"></el-table-column>
        <el-table-column prop="nickname" label="昵称"></el-table-column>
        <el-table-column prop="applyTime" label="申请时间"></el-table-column>
        <el-table-column prop="auditStatus" label="审核状态">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.auditStatus === 'pending'" type="warning">待审核</el-tag>
            <el-tag v-else-if="scope.row.auditStatus === 'passed'" type="success">已通过</el-tag>
            <el-tag v-else type="danger">已驳回</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="viewDetail(scope.row)"
              v-if="scope.row.auditStatus === 'pending'"
            >
              查看详情
            </el-button>
            <el-button
              size="mini"
              type="success"
              @click="passAudit(scope.row)"
              v-if="scope.row.auditStatus === 'pending'"
            >
              审核通过
            </el-button>
            <el-button
              size="mini"
              type="danger"
              @click="rejectAudit(scope.row)"
              v-if="scope.row.auditStatus === 'pending'"
            >
              驳回申请
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="currentPage"
        :page-sizes="[10, 20, 50]"
        :page-size="pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        style="margin-top: 20px; text-align: right"
      >
      </el-pagination>
    </el-card>

    <!-- 审核详情弹窗 -->
    <el-dialog
      title="传承人资质审核详情"
      :visible.sync="detailDialogVisible"
      width="50%"
    >
      <el-form :model="auditForm" label-width="100px" disabled>
        <el-form-item label="用户名">
          <span>{{ auditForm.username }}</span>
        </el-form-item>
        <el-form-item label="昵称">
          <span>{{ auditForm.nickname }}</span>
        </el-form-item>
        <el-form-item label="申请时间">
          <span>{{ auditForm.applyTime }}</span>
        </el-form-item>
        <el-form-item label="资质文件">
          <el-image
            :src="auditForm.fileUrl"
            style="width: 200px; height: 200px"
            fit="contain"
          ></el-image>
        </el-form-item>
        <el-form-item label="审核意见" v-if="!auditForm.disabled">
          <el-input
            v-model="auditForm.opinion"
            type="textarea"
            placeholder="输入审核意见"
            rows="3"
          ></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">取消</el-button>
        <el-button type="success" @click="submitPass">通过</el-button>
        <el-button type="danger" @click="submitReject">驳回</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'InheritorAudit',
  data() {
    return {
      auditStatus: 'pending', // 默认查待审核
      auditList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      detailDialogVisible: false,
      auditForm: {
        id: '',
        username: '',
        nickname: '',
        applyTime: '',
        fileUrl: '',
        opinion: '',
        disabled: true
      }
    }
  },
  created() {
    this.loadAuditList()
  },
  methods: {
    // 加载审核列表
    async loadAuditList() {
      try {
        const res = await this.$http.get('/admin/inheritor-audit', {
          params: {
            status: this.auditStatus,
            page: this.currentPage,
            size: this.pageSize
          }
        })
        this.auditList = res.data.data.list
        this.total = res.data.data.total
      } catch (err) {
        this.$message.error('加载审核列表失败！')
      }
    },
    // 分页
    handleSizeChange(val) {
      this.pageSize = val
      this.loadAuditList()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.loadAuditList()
    },
    // 查看详情
    async viewDetail(row) {
      try {
        const res = await this.$http.get(`/admin/inheritor-audit/${row.id}`)
        this.auditForm = res.data.data
        this.auditForm.disabled = false // 可输入审核意见
        this.detailDialogVisible = true
      } catch (err) {
        this.$message.error('加载审核详情失败！')
      }
    },
    // 直接通过
    async passAudit(row) {
      this.$confirm('确定通过该传承人申请？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        await this.$http.post(`/admin/inheritor-audit/${row.id}/pass`)
        this.$message.success('审核通过！')
        this.loadAuditList()
      })
    },
    // 直接驳回
    async rejectAudit(row) {
      this.$prompt('请输入驳回理由', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async ({ value }) => {
        await this.$http.post(`/admin/inheritor-audit/${row.id}/reject`, {
          opinion: value
        })
        this.$message.success('驳回成功！')
        this.loadAuditList()
      })
    },
    // 弹窗提交通过
    async submitPass() {
      await this.$http.post(`/admin/inheritor-audit/${this.auditForm.id}/pass`, {
        opinion: this.auditForm.opinion
      })
      this.$message.success('审核通过！')
      this.detailDialogVisible = false
      this.loadAuditList()
    },
    // 弹窗提交驳回
    async submitReject() {
      await this.$http.post(`/admin/inheritor-audit/${this.auditForm.id}/reject`, {
        opinion: this.auditForm.opinion
      })
      this.$message.success('驳回成功！')
      this.detailDialogVisible = false
      this.loadAuditList()
    }
  }
}
</script>

<style scoped>
.inheritor-audit {
  padding: 10px;
}
</style>