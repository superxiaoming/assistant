<template>
  <div class="model-management">
    <div class="toolbar">
      <el-button type="primary" @click="handleSync" :loading="syncing">
        同步Ollama模型
      </el-button>
    </div>

    <el-table
      :data="tableData"
      stripe
      style="width: 100%; margin-top: 20px"
      v-loading="loading">
      <el-table-column prop="name" label="模型名称" show-overflow-tooltip />
      <el-table-column prop="size" label="大小" width="150">
        <template #default="{ row }">
          {{ formatSize(row.size) }}
        </template>
      </el-table-column>
      <el-table-column prop="modifiedAt" label="修改时间" width="180">
        <template #default="{ row }">
          {{ formatDate(row.modifiedAt) }}
        </template>
      </el-table-column>
      <el-table-column prop="digest" label="Digest" show-overflow-tooltip />
    </el-table>

    <el-pagination
      v-if="total > 0"
      class="pagination"
      :current-page="pagination.pageNum"
      :page-size="pagination.pageSize"
      :page-sizes="[10, 20, 50, 100]"
      :total="total"
      layout="total, sizes, prev, pager, next, jumper"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getModels, syncModels } from '../api/model'

const loading = ref(false)
const syncing = ref(false)
const tableData = ref([])
const total = ref(0)
const pagination = ref({
  pageNum: 1,
  pageSize: 10,
})

const loadData = async () => {
  loading.value = true
  try {
    const res = await getModels(pagination.value)
    if (res.code === 200) {
      tableData.value = res.data.list || []
      total.value = res.data.total || 0
    }
  } catch (error) {
    console.error('获取模型列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSync = async () => {
  syncing.value = true
  try {
    const res = await syncModels()
    if (res.code === 200) {
      ElMessage.success('同步成功')
      loadData()
    } else {
      ElMessage.error(res.message || '同步失败')
    }
  } catch (error) {
    ElMessage.error('同步失败')
  } finally {
    syncing.value = false
  }
}

const handleSizeChange = () => {
  loadData()
}

const handleCurrentChange = () => {
  loadData()
}

const formatSize = (bytes) => {
  if (!bytes) return '-'
  const sizes = ['B', 'KB', 'MB', 'GB', 'TB']
  const i = Math.floor(Math.log(bytes) / Math.log(1024))
  return (bytes / Math.pow(1024, i)).toFixed(2) + ' ' + sizes[i]
}

const formatDate = (dateStr) => {
  if (!dateStr) return '-'
  const date = new Date(dateStr)
  return date.toLocaleString('zh-CN')
}

onMounted(() => {
  loadData()
})
</script>

<style lang="less" scoped>
.model-management {
  .toolbar {
    margin-bottom: 16px;
  }

  .pagination {
    margin-top: 20px;
    justify-content: flex-end;
  }
}
</style>
