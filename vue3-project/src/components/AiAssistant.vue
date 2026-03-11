<template>
  <div class="ai-assistant">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>智能助手</span>
        </div>
      </template>
      <div class="content-placeholder">
        <el-icon :size="48" color="#409EFF"><ChatDotRound /></el-icon>
        <p>智能助手功能开发中...</p>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ChatDotRound } from '@element-plus/icons-vue'
</script>

<style lang="less" scoped>
.ai-assistant {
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
