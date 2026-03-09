<template>
  <div class="admin-orders">
    <el-card>
      <template #header>
        <span>订单管理</span>
      </template>

      <el-table :data="orders" border>
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="orderNo" label="订单号" width="180" />
        <el-table-column label="订单类型" width="100">
          <template #default="{ row }">
            {{ getOrderTypeText(row.orderType) }}
          </template>
        </el-table-column>
        <el-table-column prop="itemTitle" label="物品/服务" width="150" />
        <el-table-column prop="userId" label="用户ID" width="100" />
        <el-table-column label="订单状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.orderStatus)">
              {{ getStatusText(row.orderStatus) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="支付状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.paymentStatus === 1 ? 'success' : 'warning'">
              {{ row.paymentStatus === 1 ? '已支付' : '未支付' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="totalAmount" label="总金额" width="100">
          <template #default="{ row }">
            ¥{{ row.totalAmount || 0 }}
          </template>
        </el-table-column>
        <el-table-column prop="platformFee" label="平台费" width="100">
          <template #default="{ row }">
            ¥{{ row.platformFee || 0 }}
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" />
        <el-table-column label="操作" fixed="right" width="120">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="viewDetail(row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-model:current-page="page"
        v-model:page-size="size"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadOrders"
        style="margin-top: 20px; justify-content: center;"
      />
    </el-card>

    <el-dialog v-model="detailDialogVisible" title="订单详情" width="600px">
      <el-descriptions v-if="currentOrder" :column="2" border>
        <el-descriptions-item label="订单号" :span="2">{{ currentOrder.orderNo }}</el-descriptions-item>
        <el-descriptions-item label="订单类型">{{ getOrderTypeText(currentOrder.orderType) }}</el-descriptions-item>
        <el-descriptions-item label="订单状态">
          <el-tag :type="getStatusType(currentOrder.orderStatus)">
            {{ getStatusText(currentOrder.orderStatus) }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="用户ID">{{ currentOrder.userId }}</el-descriptions-item>
        <el-descriptions-item label="提供者ID">{{ currentOrder.providerId || '-' }}</el-descriptions-item>
        <el-descriptions-item label="物品/服务" :span="2">{{ currentOrder.itemTitle || '-' }}</el-descriptions-item>
        <el-descriptions-item label="开始时间">{{ currentOrder.startTime || '-' }}</el-descriptions-item>
        <el-descriptions-item label="结束时间">{{ currentOrder.endTime || '-' }}</el-descriptions-item>
        <el-descriptions-item label="租金">¥{{ currentOrder.rentalFee || 0 }}</el-descriptions-item>
        <el-descriptions-item label="押金">¥{{ currentOrder.depositAmount || 0 }}</el-descriptions-item>
        <el-descriptions-item label="平台费">¥{{ currentOrder.platformFee || 0 }}</el-descriptions-item>
        <el-descriptions-item label="总金额">¥{{ currentOrder.totalAmount || 0 }}</el-descriptions-item>
        <el-descriptions-item label="支付状态">
          <el-tag :type="currentOrder.paymentStatus === 1 ? 'success' : 'warning'">
            {{ currentOrder.paymentStatus === 1 ? '已支付' : '未支付' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="创建时间">{{ currentOrder.createTime }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getOrderList } from '@/api/admin'

const page = ref(1)
const size = ref(10)
const total = ref(0)
const orders = ref([])
const detailDialogVisible = ref(false)
const currentOrder = ref(null)

const getOrderTypeText = (type) => {
  const map = {
    'SHARED': '共享物品',
    'IDLE': '闲置租赁',
    'SKILL': '技能服务'
  }
  return map[type] || type
}

const getStatusText = (status) => {
  const map = {
    0: '待支付',
    1: '进行中',
    2: '待归还',
    3: '待评价',
    4: '已完成',
    5: '已取消',
    6: '异常'
  }
  return map[status] || '未知'
}

const getStatusType = (status) => {
  const map = {
    0: 'warning',
    1: 'primary',
    2: 'warning',
    3: 'success',
    4: 'info',
    5: 'info',
    6: 'danger'
  }
  return map[status] || ''
}

const loadOrders = async () => {
  try {
    const res = await getOrderList({ page: page.value, size: size.value })
    orders.value = res.data.records
    total.value = res.data.total
  } catch (error) {
    console.error(error)
  }
}

const viewDetail = (order) => {
  currentOrder.value = order
  detailDialogVisible.value = true
}

onMounted(() => {
  loadOrders()
})
</script>

<style scoped>
</style>






