<template>
  <div class="admin-complaints">
    <el-card>
      <template #header>
        <span>投诉管理</span>
      </template>

      <el-table :data="complaints" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="orderId" label="订单ID" width="100" />
        <el-table-column prop="complainantId" label="投诉人ID" width="100" />
        <el-table-column prop="respondentId" label="被投诉人ID" width="120" />
        <el-table-column label="投诉类型" width="120">
          <template #default="{ row }">
            {{ getComplaintTypeText(row.complaintType) }}
          </template>
        </el-table-column>
        <el-table-column prop="description" label="投诉描述" width="200" show-overflow-tooltip />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'warning'">
              {{ row.status === 1 ? '已处理' : '待处理' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="投诉时间" width="180" />
        <el-table-column label="操作" fixed="right" width="150">
          <template #default="{ row }">
            <el-button 
              v-if="row.status === 0" 
              type="primary" 
              size="small" 
              @click="showHandleDialog(row)"
            >
              处理
            </el-button>
            <el-button 
              v-else 
              type="info" 
              size="small" 
              @click="viewHandleResult(row)"
            >
              查看处理结果
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadComplaints"
        style="margin-top: 20px; justify-content: center;"
      />
    </el-card>

    <el-dialog v-model="handleDialogVisible" title="处理投诉" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="投诉类型">
          {{ getComplaintTypeText(currentComplaint?.complaintType) }}
        </el-descriptions-item>
        <el-descriptions-item label="投诉描述">
          {{ currentComplaint?.description }}
        </el-descriptions-item>
      </el-descriptions>
      <el-form-item label="处理结果" style="margin-top: 20px;">
        <el-input type="textarea" v-model="handleResult" :rows="4" placeholder="请输入处理结果" />
      </el-form-item>
      <template #footer>
        <el-button @click="handleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmHandle">确定</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="resultDialogVisible" title="处理结果" width="500px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="投诉类型">
          {{ getComplaintTypeText(currentComplaint?.complaintType) }}
        </el-descriptions-item>
        <el-descriptions-item label="投诉描述">
          {{ currentComplaint?.description }}
        </el-descriptions-item>
        <el-descriptions-item label="处理结果">
          {{ currentComplaint?.handleResult }}
        </el-descriptions-item>
        <el-descriptions-item label="处理时间">
          {{ currentComplaint?.handleTime }}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getComplaintList, handleComplaint } from '@/api/admin'
import { ElMessage } from 'element-plus'

const page = ref(1)
const size = ref(10)
const total = ref(0)
const complaints = ref([])
const handleDialogVisible = ref(false)
const resultDialogVisible = ref(false)
const handleResult = ref('')
const currentComplaint = ref(null)

const getComplaintTypeText = (type) => {
  const map = {
    'QUALITY': '质量问题',
    'SERVICE': '服务问题',
    'BEHAVIOR': '行为问题',
    'OTHER': '其他'
  }
  return map[type] || type
}

const loadComplaints = async () => {
  try {
    const res = await getComplaintList({ page: page.value, size: size.value })
    complaints.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error(error)
  }
}

const showHandleDialog = (complaint) => {
  currentComplaint.value = complaint
  handleResult.value = ''
  handleDialogVisible.value = true
}

const confirmHandle = async () => {
  if (!handleResult.value.trim()) {
    ElMessage.warning('请输入处理结果')
    return
  }
  try {
    await handleComplaint(currentComplaint.value.id, { handleResult: handleResult.value })
    ElMessage.success('处理成功')
    handleDialogVisible.value = false
    handleResult.value = ''
    loadComplaints()
  } catch (error) {
    console.error(error)
  }
}

const viewHandleResult = (complaint) => {
  currentComplaint.value = complaint
  resultDialogVisible.value = true
}

onMounted(() => {
  loadComplaints()
})
</script>

<style scoped>
</style>






