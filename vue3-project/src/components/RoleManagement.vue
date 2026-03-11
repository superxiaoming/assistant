<template>
  <div class="role-management">
    <div class="header">
      <el-button type="primary">新增角色</el-button>
    </div>
    <el-table :data="tableData" stripe style="width: 100%; margin-top: 20px;">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="角色名称" />
      <el-table-column prop="code" label="角色编码" />
      <el-table-column prop="description" label="描述" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.status === '启用' ? 'success' : 'info'">
            {{ scope.row.status }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default>
          <el-button link type="primary" size="small">编辑</el-button>
          <el-button link type="danger" size="small">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const tableData = ref([
  { id: 1, name: '管理员', code: 'admin', description: '拥有所有权限', status: '启用' },
  { id: 2, name: '普通用户', code: 'user', description: '普通操作权限', status: '启用' },
  { id: 3, name: '访客', code: 'guest', description: '只读权限', status: '禁用' },
])
</script>

<style lang="less" scoped>
.role-management {
  .header {
    display: flex;
    justify-content: flex-end;
  }
}
</style>
