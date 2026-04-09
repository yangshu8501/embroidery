<template>
  <div class="trade-audit">
    <el-card>
      <div slot="header" class="clearfix">
        <span>交易数据审计</span>
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          style="float: right; width: 300px"
          @change="loadTradeList"
        ></el-date-picker>
      </div>

      <!-- 审计筛选 -->
      <el-form :inline="true" :model="searchForm" class="demo-form-inline" style="margin-top: 20px">
        <el-form-item label="交易类型">
          <el-select v-model="searchForm.tradeType" placeholder="全部">
            <el-option label="全部" value=""></el-option>
            <el-option label="商品交易" value="goods"></el-option>
            <el-option label="服务交易" value="service"></el-option>
            <el-option label="打赏" value="reward"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="交易状态">
          <el-select v-model="searchForm.tradeStatus" placeholder="全部">
            <el-option label="全部" value=""></el-option>
            <el-option label="成功" value="success"></el-option>
            <el-option label="失败" value="fail"></el-option>
            <el-option label="待支付" value="pending"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="loadTradeList">查询</el-button>
          <el-button @click="exportTradeData">导出报表</el-button>
        </el-form-item>
      </el-form>

      <!-- 交易列表 -->
      <el-table
        :data="tradeList"
        border
        stripe
        style="width: 100%; margin-top: 20px"
      >
        <el-table-column prop="id" label="交易ID" width="100"></el-table-column>
        <el-table-column prop="tradeNo" label="交易单号"></el-table-column>
        <el-table-column prop="username" label="交易用户"></el-table-column>
        <el-table-column prop="tradeType" label="交易类型"></el-table-column>
        <el-table-column prop="amount" label="交易金额" width="100">
          <template slot-scope="scope">¥{{ scope.row.amount }}</template>
        </el-table-column>
        <el-table-column prop="tradeTime" label="交易时间"></el-table-column>
        <el-table-column prop="tradeStatus" label="交易状态">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.tradeStatus === 'success'" type="success">成功</el-tag>
            <el-tag v-else-if="scope.row.tradeStatus === 'fail'" type="danger">失败</el-tag>
            <el-tag v-else type="warning">待支付</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="viewTradeDetail(scope.row)"
            >
              详情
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

    <!-- 交易详情弹窗 -->
    <el-dialog
      title="交易详情"
      :visible.sync="tradeDialogVisible"
      width="50%"
    >
      <el-descriptions :column="2" border>
        <el-descriptions-item label="交易ID">{{ tradeForm.id }}</el-descriptions-item>
        <el-descriptions-item label="交易单号">{{ tradeForm.tradeNo }}</el-descriptions-item>
        <el-descriptions-item label="交易用户">{{ tradeForm.username }}</el-descriptions-item>
        <el-descriptions-item label="交易类型">{{ tradeForm.tradeType }}</el-descriptions-item>
        <el-descriptions-item label="交易金额">¥{{ tradeForm.amount }}</el-descriptions-item>
        <el-descriptions-item label="交易时间">{{ tradeForm.tradeTime }}</el-descriptions-item>
        <el-descriptions-item label="交易状态">
          <el-tag v-if="tradeForm.tradeStatus === 'success'" type="success">成功</el-tag>
          <el-tag v-else-if="tradeForm.tradeStatus === 'fail'" type="danger">失败</el-tag>
          <el-tag v-else type="warning">待支付</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="备注">{{ tradeForm.remark || '无' }}</el-descriptions-item>
      </el-descriptions>
      <div slot="footer" class="dialog-footer">
        <el-button @click="tradeDialogVisible = false">关闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'TradeAudit',
  data() {
    return {
      dateRange: [], // 日期范围
      searchForm: {
        tradeType: '',
        tradeStatus: ''
      },
      tradeList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      tradeDialogVisible: false,
      tradeForm: {}
    }
  },
  created() {
    this.loadTradeList()
  },
  methods: {
    // 加载交易列表
    async loadTradeList() {
      try {
        const params = {
          page: this.currentPage,
          size: this.pageSize,
          tradeType: this.searchForm.tradeType,
          tradeStatus: this.searchForm.tradeStatus
        }
        // 日期范围
        if (this.dateRange && this.dateRange.length === 2) {
          params.startTime = this.dateRange[0]
          params.endTime = this.dateRange[1]
        }
        const res = await this.$http.get('/admin/trade-audit', { params })
        this.tradeList = res.data.data.list
        this.total = res.data.data.total
      } catch (err) {
        this.$message.error('加载交易数据失败！')
      }
    },
    // 分页
    handleSizeChange(val) {
      this.pageSize = val
      this.loadTradeList()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.loadTradeList()
    },
    // 查看交易详情
    async viewTradeDetail(row) {
      try {
        const res = await this.$http.get(`/admin/trade-audit/${row.id}`)
        this.tradeForm = res.data.data
        this.tradeDialogVisible = true
      } catch (err) {
        this.$message.error('加载交易详情失败！')
      }
    },
    // 导出报表
    async exportTradeData() {
      try {
        const params = {
          tradeType: this.searchForm.tradeType,
          tradeStatus: this.searchForm.tradeStatus
        }
        if (this.dateRange && this.dateRange.length === 2) {
          params.startTime = this.dateRange[0]
          params.endTime = this.dateRange[1]
        }
        // 导出接口（返回文件流）
        const res = await this.$http.get('/admin/trade-audit/export', {
          params,
          responseType: 'blob'
        })
        // 下载文件
        const blob = new Blob([res.data])
        const downloadUrl = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = downloadUrl
        a.download = `交易审计报表_${new Date().getTime()}.xlsx`
        a.click()
        window.URL.revokeObjectURL(downloadUrl)
        this.$message.success('报表导出成功！')
      } catch (err) {
        this.$message.error('导出报表失败！')
      }
    }
  }
}
</script>

<style scoped>
.trade-audit {
  padding: 10px;
}
</style>