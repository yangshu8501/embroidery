<template>
  <div class="community-check">
    <el-card>
      <div slot="header" class="clearfix">
        <span>社区违规内容管控</span>
        <el-input
          v-model="searchKeyword"
          placeholder="输入内容关键词搜索"
          style="width: 200px; float: right"
          prefix-icon="el-icon-search"
        ></el-input>
      </div>

      <!-- 违规内容列表 -->
      <el-table
        :data="communityList"
        border
        stripe
        style="width: 100%; margin-top: 20px"
      >
        <el-table-column prop="id" label="内容ID" width="80"></el-table-column>
        <el-table-column prop="title" label="内容标题"></el-table-column>
        <el-table-column prop="username" label="发布人"></el-table-column>
        <el-table-column prop="createTime" label="发布时间"></el-table-column>
        <el-table-column prop="violationType" label="违规类型">
          <template slot-scope="scope">
            <el-tag type="danger">{{ scope.row.violationType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="viewContent(scope.row)"
            >
              查看详情
            </el-button>
            <el-button
              size="mini"
              type="danger"
              @click="deleteContent(scope.row)"
            >
              删除内容
            </el-button>
            <el-button
              size="mini"
              type="warning"
              @click="warnUser(scope.row)"
            >
              警告发布人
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

    <!-- 内容详情弹窗 -->
    <el-dialog
      title="社区内容详情"
      :visible.sync="contentDialogVisible"
      width="60%"
    >
      <div class="content-detail">
        <h3>{{ contentForm.title }}</h3>
        <div class="meta">
          发布人：{{ contentForm.username }} | 发布时间：{{ contentForm.createTime }}
        </div>
        <div class="content" v-html="contentForm.content"></div>
        <div class="violation" style="margin-top: 20px; color: red">
          违规类型：{{ contentForm.violationType }} | 违规描述：{{ contentForm.violationDesc }}
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="contentDialogVisible = false">关闭</el-button>
        <el-button type="danger" @click="deleteContentConfirm">删除该内容</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'CommunityCheck',
  data() {
    return {
      searchKeyword: '',
      communityList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      contentDialogVisible: false,
      contentForm: {
        id: '',
        title: '',
        username: '',
        createTime: '',
        content: '',
        violationType: '',
        violationDesc: ''
      }
    }
  },
  created() {
    this.loadCommunityList()
  },
  methods: {
    // 加载违规内容列表
    async loadCommunityList() {
      try {
        const res = await this.$http.get('/admin/community-violation', {
          params: {
            keyword: this.searchKeyword,
            page: this.currentPage,
            size: this.pageSize
          }
        })
        this.communityList = res.data.data.list
        this.total = res.data.data.total
      } catch (err) {
        this.$message.error('加载违规内容失败！')
      }
    },
    // 分页
    handleSizeChange(val) {
      this.pageSize = val
      this.loadCommunityList()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.loadCommunityList()
    },
    // 查看内容详情
    async viewContent(row) {
      try {
        const res = await this.$http.get(`/admin/community-violation/${row.id}`)
        this.contentForm = res.data.data
        this.contentDialogVisible = true
      } catch (err) {
        this.$message.error('加载内容详情失败！')
      }
    },
    // 删除内容
    async deleteContent(row) {
      this.$confirm('确定删除该违规内容？删除后无法恢复！', '提示', {
        type: 'warning'
      }).then(async () => {
        await this.$http.delete(`/admin/community-violation/${row.id}`)
        this.$message.success('删除成功！')
        this.loadCommunityList()
      })
    },
    // 弹窗删除确认
    async deleteContentConfirm() {
      await this.$http.delete(`/admin/community-violation/${this.contentForm.id}`)
      this.$message.success('删除成功！')
      this.contentDialogVisible = false
      this.loadCommunityList()
    },
    // 警告发布人
    async warnUser(row) {
      this.$prompt('请输入警告内容', '警告发布人', {
        confirmButtonText: '发送',
        cancelButtonText: '取消'
      }).then(async ({ value }) => {
        await this.$http.post(`/admin/community-violation/${row.id}/warn`, {
          warnContent: value
        })
        this.$message.success('警告已发送！')
      })
    }
  }
}
</script>

<style scoped>
.community-check {
  padding: 10px;
}
.content-detail {
  line-height: 1.8;
}
.content-detail .meta {
  color: #999;
  margin: 10px 0;
}
.content-detail .content {
  margin: 20px 0;
  border-top: 1px dashed #e6e6e6;
  border-bottom: 1px dashed #e6e6e6;
  padding: 10px 0;
}
</style>