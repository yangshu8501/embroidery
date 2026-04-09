<template>
  <div class="user-manage">
    <el-card>
      <div slot="header" class="clearfix">
        <span>平台用户账号管控</span>
        <el-input
          v-model="searchKeyword"
          placeholder="输入用户名搜索"
          style="width: 200px; float: right"
          prefix-icon="el-icon-search"
        ></el-input>
      </div>

      <!-- 用户列表 -->
      <el-table
        :data="userList"
        border
        stripe
        style="width: 100%; margin-top: 20px"
        @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55"></el-table-column>
        <el-table-column prop="id" label="用户ID" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名"></el-table-column>
        <el-table-column prop="nickname" label="昵称"></el-table-column>
        <el-table-column prop="radio" label="角色">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.radio === '1'">普通用户</el-tag>
            <el-tag v-else type="primary">传承人</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间"></el-table-column>
        <el-table-column label="管控操作" width="180">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="primary"
              @click="handleControl(scope.row)"
            >
              管控账号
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

    <!-- 管控操作弹窗 -->
    <el-dialog
      title="账号管控"
      :visible.sync="controlDialogVisible"
      width="30%"
    >
      <el-form :model="controlForm" label-width="80px">
        <el-form-item label="管控操作">
          <el-select v-model="controlForm.operation" placeholder="选择操作">
            <el-option label="禁用账号" value="disable"></el-option>
            <el-option label="启用账号" value="enable"></el-option>
            <el-option label="修改角色" value="changeRole"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="新角色" v-if="controlForm.operation === 'changeRole'">
          <el-select v-model="controlForm.newRole" placeholder="选择新角色">
            <el-option label="普通用户" value="1"></el-option>
            <el-option label="传承人" value="2"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="controlDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitControl">确认执行</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'UserManage',
  data() {
    return {
      searchKeyword: '',
      userList: [], // 用户列表数据
      currentPage: 1,
      pageSize: 10,
      total: 0,
      controlDialogVisible: false, // 管控弹窗
      controlForm: {
        operation: '', // 管控操作类型
        newRole: '',   // 新角色
        userId: ''     // 被管控用户ID
      },
      multipleSelection: [] // 批量选择的用户
    }
  },
  created() {
    this.loadUserList()
  },
  methods: {
    // 加载用户列表
    async loadUserList() {
      try {
        const res = await this.$http.get('/admin/users', {
          params: {
            keyword: this.searchKeyword,
            page: this.currentPage,
            size: this.pageSize
          }
        })
        this.userList = res.data.data.list
        this.total = res.data.data.total
      } catch (err) {
        this.$message.error('加载用户列表失败！')
      }
    },
    // 分页相关
    handleSizeChange(val) {
      this.pageSize = val
      this.loadUserList()
    },
    handleCurrentChange(val) {
      this.currentPage = val
      this.loadUserList()
    },
    // 选择用户
    handleSelectionChange(val) {
      this.multipleSelection = val
    },
    // 打开管控弹窗
    handleControl(row) {
      this.controlForm.userId = row.id
      this.controlDialogVisible = true
    },
    // 提交管控操作
    async submitControl() {
      try {
        await this.$http.post('/admin/control-user', {
          userId: this.controlForm.userId,
          operation: this.controlForm.operation,
          newRole: this.controlForm.newRole
        })
        this.$message.success('账号管控操作成功！')
        this.controlDialogVisible = false
        this.loadUserList() // 刷新列表
      } catch (err) {
        this.$message.error('管控操作失败！')
      }
    }
  }
}
</script>

<style scoped>
.user-manage {
  padding: 10px;
}
</style>