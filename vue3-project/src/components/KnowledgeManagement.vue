<template>
  <div class="knowledge-management">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>知识管理</span>
        </div>
      </template>
      <div class="content-placeholder">
        <el-icon :size="48" color="#409EFF"><Reading /></el-icon>
        <p>知识管理功能开发中...</p>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { Reading } from '@element-plus/icons-vue'
</script>

<style lang="less" scoped>
.knowledge-management {
  padding: 24px;

  .card-header {
    font-size: 18px;
    font-weight: 600;
  }

  .content-placeholder {
    text-align: center;
    padding: 60px 0;
    color: #909399;

    p {
      margin-top: 16px;
      font-size: 16px;
    }
  }
}
</style>
