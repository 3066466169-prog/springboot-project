<template>
  <div class="admin-withdrawals">
    <el-card>
      <template #header>
        <span>提现审核</span>
      </template>

      <el-table :data="withdrawals" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="withdrawalNo" label="提现单号" width="180" />
        <el-table-column prop="userId" label="用户ID" width="100" />
        <el-table-column prop="amount" label="提现金额" width="120">
          <template #default="{ row }">
            ¥{{ row.amount || 0 }}
          </template>
        </el-table-column>
        <el-table-column prop="fee" label="手续费" width="100">
          <template #default="{ row }">
            ¥{{ row.fee || 0 }}
          </template>
        </el-table-column>
        <el-table-column prop="actualAmount" label="实际到账" width="120">
          <template #default="{ row }">
            ¥{{ row.actualAmount || 0 }}
          </template>
        </el-table-column>
        <el-table-column label="提现方式" width="100">
          <template #default="{ row }">
            {{ getWithdrawTypeText(row.withdrawType) }}
          </template>
        </el-table-column>
        <el-table-column prop="accountName" label="账户姓名" width="120" />
        <el-table-column prop="accountNo" label="账户号" width="180" />
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="申请时间" width="180" />
        <el-table-column label="操作" fixed="right" width="200">
          <template #default="{ row }">
            <el-button 
              v-if="row.status === 0" 
              type="success" 
              size="small" 
              @click="handleAudit(row.id, 1)"
            >
              通过
            </el-button>
            <el-button 
              v-if="row.status === 0" 
              type="danger" 
              size="small" 
              @click="showRejectDialog(row.id)"
            >
              拒绝
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadWithdrawals"
        style="margin-top: 20px; justify-content: center;"
      />
    </el-card>

    <el-dialog v-model="rejectDialogVisible" title="拒绝原因" width="400px">
      <el-input type="textarea" v-model="rejectReason" :rows="4" placeholder="请输入拒绝原因" />
      <template #footer>
        <el-button @click="rejectDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmReject">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getWithdrawalList, auditWithdrawal } from '@/api/admin'
import { ElMessage } from 'element-plus'

const page = ref(1)
const size = ref(10)
const total = ref(0)
const withdrawals = ref([])
const rejectDialogVisible = ref(false)
const rejectReason = ref('')
const currentWithdrawalId = ref(null)

const getWithdrawTypeText = (type) => {
  const map = {
    'ALIPAY': '支付宝',
    'WECHAT': '微信',
    'BANK': '银行卡'
  }
  return map[type] || type
}

const getStatusText = (status) => {
  const map = {
    0: '待审核',
    1: '已通过',
    2: '已拒绝',
    3: '已到账'
  }
  return map[status] || '未知'
}

const getStatusType = (status) => {
  const map = {
    0: 'warning',
    1: 'success',
    2: 'danger',
    3: 'info'
  }
  return map[status] || ''
}

const loadWithdrawals = async () => {
  try {
    const res = await getWithdrawalList({ page: page.value, size: size.value })
    withdrawals.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error(error)
  }
}

const handleAudit = async (id, status) => {
  try {
    await auditWithdrawal(id, { status })
    ElMessage.success('审核成功')
    loadWithdrawals()
  } catch (error) {
    console.error(error)
  }
}

const showRejectDialog = (id) => {
  currentWithdrawalId.value = id
  rejectDialogVisible.value = true
}

const confirmReject = async () => {
  try {
    await auditWithdrawal(currentWithdrawalId.value, { 
      status: 2, 
      rejectReason: rejectReason.value 
    })
    ElMessage.success('已拒绝')
    rejectDialogVisible.value = false
    rejectReason.value = ''
    loadWithdrawals()
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  loadWithdrawals()
})
</script>

<style scoped>
</style>






