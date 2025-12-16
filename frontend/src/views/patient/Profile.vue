<template>
  <el-card>
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center;">
        <span style="font-size: 18px; font-weight: bold;">个人信息</span>
        <el-button type="primary" @click="showEditDialog">修改信息</el-button>
      </div>
    </template>
    
    <el-descriptions :column="2" border>
      <el-descriptions-item label="姓名">{{ userInfo.name }}</el-descriptions-item>
      <el-descriptions-item label="性别">{{ userInfo.gender === 1 ? '男' : '女' }}</el-descriptions-item>
      <el-descriptions-item label="年龄">{{ userInfo.age }}</el-descriptions-item>
      <el-descriptions-item label="手机号">{{ userInfo.phone }}</el-descriptions-item>
      <!-- <el-descriptions-item label="邮箱">{{ userInfo.email }}</el-descriptions-item> -->
      <el-descriptions-item label="注册时间">{{ userInfo.createTime }}</el-descriptions-item>
    </el-descriptions>

    <!-- 修改信息对话框 -->
    <el-dialog
      v-model="dialogVisible"
      title="修改个人信息"
      width="500px"
    >
      <el-form :model="editForm" label-width="100px">
        <el-form-item label="姓名">
          <el-input v-model="editForm.name"/>
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="editForm.gender">
            <el-radio :label="1">男</el-radio>
            <el-radio :label="0">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input-number v-model="editForm.age" :min="1" :max="120"/>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="editForm.phone"/>
        </el-form-item>
        <!-- <el-form-item label="邮箱">
          <el-input v-model="editForm.email"/>
        </el-form-item> -->
        <el-form-item label="密码">
          <el-input v-model="editForm.password" type="password" placeholder="不修改请留空"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitEdit">确认</el-button>
        </span>
      </template>
    </el-dialog>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'

const userInfo = ref({})
const dialogVisible = ref(false)
const editForm = ref({
  name: '',
  gender: 1,
  age: 0,
  phone: '',
  // email: '',
  password: ''
})

function loadUserInfo() {
  const userId = JSON.parse(localStorage.getItem('user')).id
  request.get(`/user/${userId}`).then(res => {
    userInfo.value = res.data
  })
}

function showEditDialog() {
  editForm.value = {
    name: userInfo.value.name,
    gender: userInfo.value.gender,
    age: userInfo.value.age,
    phone: userInfo.value.phone,
    // email: userInfo.value.email,
    password: ''
  }
  dialogVisible.value = true
}

function submitEdit() {
  const userId = JSON.parse(localStorage.getItem('user')).id
  const data = { ...editForm.value }
  data.id = userId
  if (!data.password) {
    delete data.password
  }
  
  request.put(`/user`, data).then(res => {
    if (res.data) {
      ElMessage.success('修改成功')
      dialogVisible.value = false
      loadUserInfo()
    }
  })
}

onMounted(() => {
  loadUserInfo()
})
</script> 