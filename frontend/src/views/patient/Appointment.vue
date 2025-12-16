<template>
  <el-card>
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center;">
        <span style="font-size: 18px; font-weight: bold;">预约挂号</span>
        <el-button type="primary" @click="showAppointmentDialog">新增预约</el-button>
      </div>
    </template>
    
    <el-table :data="appointments" border stripe>
      <el-table-column prop="doctorName" label="医生姓名" width="120"/>
      <el-table-column prop="date" label="预约时间" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.date) }}
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">
            {{ getStatusText(scope.row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" width="180">
        <template #default="scope">
          {{ formatDate(scope.row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button 
            v-if="scope.row.status === 0"
            type="danger" 
            link
            @click="cancelAppointment(scope.row.id)"
          >
            取消预约
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 预约对话框 -->
    <el-dialog
      v-model="dialogVisible"
      title="新增预约"
      width="500px"
    >
      <el-form :model="appointmentForm" label-width="100px">
        <el-form-item label="医生" prop="doctorId">
          <el-select v-model="appointmentForm.doctorId" placeholder="请选择医生" style="width: 100%;">
            <el-option
              v-for="doctor in doctors"
              :key="doctor.id"
              :label="doctor.name"
              :value="doctor.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="预约时间">
          <el-date-picker
            v-model="appointmentForm.date"
            type="datetime"
            placeholder="选择预约时间"
            :disabled-date="disabledDate"
            :disabled-hours="disabledHours"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitAppointment">确认</el-button>
        </span>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/api/request'
import { ElMessage, ElMessageBox } from 'element-plus'

const appointments = ref([])
const doctors = ref([])
const dialogVisible = ref(false)
const appointmentForm = ref({
  doctorId: '',
  date: '',
  status: 0
})

function loadDoctors() {
  request.get('/user/doctors').then(res => {
    if (res.data.code === 0) {
      doctors.value = res.data.data
    }
  })
}

function loadAppointments() {
  const userId = JSON.parse(localStorage.getItem('user')).id
  request.get(`/appointment/user/${userId}`).then(res => {
    if (res.data.code === 0) {
      appointments.value = res.data.data
    }
  })
}

function showAppointmentDialog() {
  appointmentForm.value = {
    doctorId: '',
    date: '',
    status: 0
  }
  dialogVisible.value = true
}

function submitAppointment() {
  if (!appointmentForm.value.doctorId) {
    ElMessage.warning('请选择医生')
    return
  }
  if (!appointmentForm.value.date) {
    ElMessage.warning('请选择预约时间')
    return
  }

  const userId = JSON.parse(localStorage.getItem('user')).id
  request.post('/appointment', {
    ...appointmentForm.value,
    userId
  }).then(res => {
    if (res.data.code === 0) {
      ElMessage.success('预约成功')
      dialogVisible.value = false
      loadAppointments()
    } else {
      ElMessage.warning(res.data.msg)
    }
  })
}

function cancelAppointment(id) {
  ElMessageBox.confirm('确定要取消这个预约吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    request.delete(`/appointment/${id}`).then(res => {
      if (res.data) {
        ElMessage.success('取消成功')
        loadAppointments()
      }
    })
  })
}

function getStatusType(status) {
  const types = {
    0: 'warning',  // 待就诊
    1: 'success',  // 已完成
    2: 'info'      // 已取消
  }
  return types[status] || 'info'
}

function getStatusText(status) {
  const texts = {
    0: '待就诊',
    1: '已完成',
    2: '已取消'
  }
  return texts[status] || '未知'
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

function disabledDate(time) {
  return time.getTime() < Date.now() - 8.64e7
}

function disabledHours() {
  const hours = []
  for (let i = 0; i < 24; i++) {
    if (i < 8 || i > 17) {
      hours.push(i)
    }
  }
  return hours
}

onMounted(() => {
  loadAppointments()
  loadDoctors()
})
</script>

<style scoped>
.el-table {
  margin-top: 20px;
}
</style>