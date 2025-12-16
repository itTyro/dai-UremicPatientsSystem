<template>
  <div>
    <el-row justify="center" align="middle" style="height: 100vh;">
      <el-col :span="8">
        <el-card shadow="hover">
          <div style="text-align:center; margin-bottom: 20px;">
            <el-icon size="40"><UserFilled /></el-icon>
            <h2>尿毒症患者健康管理系统</h2>
          </div>
          <el-form :model="form" :rules="rules" ref="formRef" label-width="80px" size="large">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="form.username" placeholder="请输入用户名" clearable />
            </el-form-item>
            <el-form-item label="密码" prop="password">
              <el-input v-model="form.password" type="password" placeholder="请输入密码" show-password clearable />
            </el-form-item>
            <el-form-item label="身份" prop="role">
              <el-radio-group v-model="form.role">
                <el-radio :label="0">患者</el-radio>
                <el-radio :label="1">管理员</el-radio>
                <el-radio :label="2">医生</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="login" :loading="loading" style="width: 100%;">登录</el-button>
            </el-form-item>
            <el-form-item>
              <el-button @click="showRegisterDialog" style="width: 100%;">注册</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
    </el-row>

    <!-- 注册对话框 -->
    <el-dialog
      v-model="registerDialogVisible"
      title="用户注册"
      width="500px"
      :close-on-click-modal="false"
    >
      <el-form
        :model="registerForm"
        :rules="registerRules"
        ref="registerFormRef"
        label-width="100px"
        size="large"
      >
        <el-form-item label="用户名" prop="username">
          <el-input v-model="registerForm.username" placeholder="请输入用户名" clearable />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="registerForm.password" type="password" placeholder="请输入密码" show-password clearable />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input v-model="registerForm.confirmPassword" type="password" placeholder="请再次输入密码" show-password clearable />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="registerForm.name" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="registerForm.gender">
            <el-radio :label="0">女</el-radio>
            <el-radio :label="1">男</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="registerForm.age" :min="1" :max="120" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="registerForm.phone" placeholder="请输入手机号" clearable />
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="registerDialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitRegister" :loading="registerLoading">
            注册
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import request from '@/api/request'
import { ElMessage } from 'element-plus'
import { UserFilled } from '@element-plus/icons-vue'

const router = useRouter()
const form = ref({ username: '', password: '', role: 0 })
const loading = ref(false)
const formRef = ref()
const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

// 注册相关
const registerDialogVisible = ref(false)
const registerForm = ref({
  username: '',
  password: '',
  confirmPassword: '',
  name: '',
  gender: 0,
  age: 18,
  phone: ''
})
const registerFormRef = ref()
const registerLoading = ref(false)

const validatePass = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请输入密码'))
  } else {
    if (registerForm.value.confirmPassword !== '') {
      registerFormRef.value.validateField('confirmPassword')
    }
    callback()
  }
}

const validatePass2 = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请再次输入密码'))
  } else if (value !== registerForm.value.password) {
    callback(new Error('两次输入密码不一致!'))
  } else {
    callback()
  }
}

const validatePhone = (rule, value, callback) => {
  if (value === '') {
    callback(new Error('请输入手机号'))
  } else if (!/^1[3-9]\d{9}$/.test(value)) {
    callback(new Error('请输入正确的手机号'))
  } else {
    callback()
  }
}

const registerRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '长度在 3 到 20 个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, validator: validatePass, trigger: 'blur' },
    { min: 6, max: 20, message: '长度在 6 到 20 个字符', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, validator: validatePass2, trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  age: [
    { required: true, message: '请输入年龄', trigger: 'blur' }
  ],
  phone: [
    { required: true, validator: validatePhone, trigger: 'blur' }
  ]
}

function showRegisterDialog() {
  registerDialogVisible.value = true
  registerForm.value = {
    username: '',
    password: '',
    confirmPassword: '',
    name: '',
    gender: 0,
    age: 18,
    phone: ''
  }
}

function submitRegister() {
  registerFormRef.value.validate(valid => {
    if (!valid) return
    registerLoading.value = true
    
    const registerData = {
      username: registerForm.value.username,
      password: registerForm.value.password,
      name: registerForm.value.name,
      gender: registerForm.value.gender,
      age: registerForm.value.age,
      phone: registerForm.value.phone,
      role: 0 // 默认为患者角色
    }
    
    request.post('/user', registerData).then(res => {
      registerLoading.value = false
      if (res.data.code === 0) {
        ElMessage.success('注册成功，请登录')
        registerDialogVisible.value = false
      } else {
        ElMessage.warning(res.data.msg)
      }
    }).catch(() => {
      registerLoading.value = false
      ElMessage.error('网络错误，请稍后重试')
    })
  })
}

function login() {
  formRef.value.validate(valid => {
    if (!valid) return
    loading.value = true
    request.post('/user/login', form.value).then(res => {
      loading.value = false
      if (res.data.code === 0) {
        ElMessage.success('登录成功')
        localStorage.setItem('user', JSON.stringify(res.data.user))
        if (res.data.user.role === 1) {
          router.push('/admin')
        } else if (res.data.user.role === 2) {
          router.push('/doctor')
        } else {
          router.push('/patient')
        }
      } else {
        ElMessage.error(res.data.msg)
      }
    }).catch(() => {
      loading.value = false
      ElMessage.error('网络错误，请稍后重试')
    })
  })
}
</script>

<style>
.login-card { width: 400px; margin: 100px auto; }
</style> 