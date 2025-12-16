<template>
  <el-card>
    <template #header>
      <span style="font-size: 18px; font-weight: bold;">健康记录</span>
    </template>
    <el-form :model="form" :rules="rules" ref="formRef" label-width="100px" size="large" style="max-width: 500px;">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="体重(kg)" prop="weight">
            <el-input v-model="form.weight" clearable />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="BMI" prop="bmi">
            <el-input v-model="form.bmi" clearable />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="年龄" prop="age">
            <el-input v-model="form.age" clearable />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="性别" prop="gender">
            <el-radio-group v-model="form.gender">
              <el-radio :label="1">男</el-radio>
              <el-radio :label="0">女</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="收缩压" prop="bloodPressureHigh">
            <el-input v-model="form.bloodPressureHigh" clearable />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="舒张压" prop="bloodPressureLow">
            <el-input v-model="form.bloodPressureLow" clearable />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="血糖" prop="bloodSugar">
            <el-input v-model="form.bloodSugar" clearable />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="血钾" prop="potassium">
            <el-input v-model="form.potassium" clearable />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="胆固醇" prop="cholesterol">
            <el-input v-model="form.cholesterol" clearable />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="肌酐" prop="creatinine">
            <el-input v-model="form.creatinine" clearable />
          </el-form-item>
        </el-col>
      </el-row>
      <el-form-item>
        <el-button type="primary" @click="submit" :loading="loading">提交</el-button>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
    </el-form>
    <el-divider>历史健康记录</el-divider>
    <el-table :data="records" style="width: 100%" size="large" border>
      <el-table-column prop="recordTime" label="时间" width="170"/>
      <el-table-column prop="weight" label="体重" />
      <el-table-column prop="bmi" label="BMI" />
      <el-table-column prop="bloodPressureHigh" label="收缩压" />
      <el-table-column prop="bloodPressureLow" label="舒张压" />
      <el-table-column prop="bloodSugar" label="血糖" />
      <el-table-column prop="potassium" label="血钾" />
      <el-table-column prop="cholesterol" label="胆固醇" />
      <el-table-column prop="creatinine" label="肌酐" />
    </el-table>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'

const form = ref({})
const formRef = ref()
const loading = ref(false)
const records = ref([])
const user = JSON.parse(localStorage.getItem('user') || '{}')
const rules = {
  weight: [{ required: true, message: '请输入体重', trigger: 'blur' }],
  bmi: [{ required: true, message: '请输入BMI', trigger: 'blur' }],
  age: [{ required: true, message: '请输入年龄', trigger: 'blur' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }]
}

function load() {
  request.get(`/healthRecord/user/${user.id}`).then(res => {
    records.value = res.data
  })
}
function submit() {
  formRef.value.validate(valid => {
    if (!valid) return
    loading.value = true
    form.value.userId = user.id
    form.value.gender = form.value.gender ?? user.gender
    request.post('/healthRecord', form.value).then(() => {
      ElMessage.success('健康记录提交成功')
      loading.value = false
      load()
      reset()
    }).catch(() => {
      loading.value = false
      ElMessage.error('提交失败，请稍后重试')
    })
  })
}
function reset() {
  form.value = {}
  formRef.value && formRef.value.clearValidate()
}
onMounted(load)
</script> 