<template>
  <el-card>
    <template #header>
      <div style="display: flex; justify-content: space-between; align-items: center;">
        <span style="font-size: 18px; font-weight: bold;">消息通知</span>
      </div>
    </template>

    <el-tabs v-model="activeTab">
      <!-- 健康建议 -->
      <el-tab-pane label="健康建议" name="advice">
        <el-table :data="adviceList" border stripe>
          <el-table-column prop="content" label="建议内容" min-width="300"/>
          <el-table-column prop="createTime" label="发布时间" width="180">
            <template #default="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column prop="readFlag" label="状态" width="100">
            <template #default="scope">
              <el-tag :type="scope.row.readFlag ? 'info' : 'warning'">
                {{ scope.row.readFlag ? '已读' : '未读' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="100" fixed="right">
            <template #default="scope">
              <el-button
                v-if="!scope.row.readFlag"
                type="primary"
                link
                @click="markAsRead(scope.row)"
              >
                标记已读
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>

      <!-- 数据预警 -->
      <el-tab-pane label="数据预警" name="warning">
        <el-table :data="warningList" border stripe>
          <el-table-column prop="warningType" label="预警类型" width="120">
            <template #default="scope">
              {{ getWarningTypeText(scope.row.warningType) }}
            </template>
          </el-table-column>
          <el-table-column prop="content" label="预警内容" min-width="300">
            <template #default="scope">
              <div>
                <div>{{ scope.row.content }}</div>
                <div style="color: #909399; font-size: 12px; margin-top: 5px;">
                  {{ getNormalRange(scope.row.warningType) }}
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="value" label="当前值" width="100">
            <template #default="scope">
              <span :style="{ color: getValueColor(scope.row) }">
                {{ formatValue(scope.row) }}
              </span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="预警时间" width="180">
            <template #default="scope">
              {{ formatDate(scope.row.createTime) }}
            </template>
          </el-table-column>
          <!-- <el-table-column prop="readFlag" label="状态" width="100">
            <template #default="scope">
              <el-tag :type="scope.row.readFlag ? 'info' : 'danger'">
                {{ scope.row.readFlag ? '已读' : '未读' }}
              </el-tag>
            </template>
          </el-table-column> -->
        </el-table>
      </el-tab-pane>
    </el-tabs>
  </el-card>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/api/request'
import { ElMessage } from 'element-plus'

const activeTab = ref('advice')
const adviceList = ref([])
const warningList = ref([])

function loadAdvice() {
  const userId = JSON.parse(localStorage.getItem('user')).id
  request.get(`/message/user/${userId}`).then(res => {
    adviceList.value = res.data.filter(msg => msg.type === 0) // 0表示健康建议
  })
}

function loadWarnings() {
  const userId = JSON.parse(localStorage.getItem('user')).id
  // 获取最近一次健康记录
  request.get(`/healthRecord/user/${userId}`).then(res => {
    const records = res.data
    if (records && records.length > 0) {
      const latestRecord = records[0] // 按时间倒序排列，第一条就是最新的
      const warnings = []
      
      // 检查BMI
      if (latestRecord.bmi < 18.5 || latestRecord.bmi > 23.9) {
        warnings.push({
          warningType: 'BMI',
          content: `您的BMI指数${latestRecord.bmi < 18.5 ? '偏低' : '偏高'}`,
          value: latestRecord.bmi,
          createTime: latestRecord.recordTime,
          readFlag: false
        })
      }
      
      // 检查血压
      if (latestRecord.bloodPressureHigh >= 120 || latestRecord.bloodPressureLow >= 80) {
        warnings.push({
          warningType: 'BP',
          content: '您的血压偏高',
          valueHigh: latestRecord.bloodPressureHigh,
          valueLow: latestRecord.bloodPressureLow,
          createTime: latestRecord.recordTime,
          readFlag: false
        })
      }
      
      // 检查血糖
      if (latestRecord.bloodSugar < 3.9 || latestRecord.bloodSugar > 6.1) {
        warnings.push({
          warningType: 'SUGAR',
          content: `您的血糖${latestRecord.bloodSugar < 3.9 ? '偏低' : '偏高'}`,
          value: latestRecord.bloodSugar,
          createTime: latestRecord.recordTime,
          readFlag: false
        })
      }
      
      // 检查血钾
      if (latestRecord.potassium < 3.5 || latestRecord.potassium > 5.5) {
        warnings.push({
          warningType: 'POTASSIUM',
          content: `您的血钾${latestRecord.potassium < 3.5 ? '偏低' : '偏高'}`,
          value: latestRecord.potassium,
          createTime: latestRecord.recordTime,
          readFlag: false
        })
      }
      
      // 检查胆固醇
      if (latestRecord.cholesterol < 3.0 || latestRecord.cholesterol > 5.2) {
        warnings.push({
          warningType: 'CHOLESTEROL',
          content: `您的胆固醇${latestRecord.cholesterol < 3.0 ? '偏低' : '偏高'}`,
          value: latestRecord.cholesterol,
          createTime: latestRecord.recordTime,
          readFlag: false
        })
      }
      
      // 检查肌酐
      const gender = latestRecord.gender // 0-女性，1-男性
      const isCreaAbnormal = gender === 1 ? 
        (latestRecord.creatinine < 100 || latestRecord.creatinine > 110) : 
        (latestRecord.creatinine < 90 || latestRecord.creatinine > 100)
      
      if (isCreaAbnormal) {
        warnings.push({
          warningType: 'CREATININE',
          content: `您的肌酐${gender === 1 ? 
            (latestRecord.creatinine < 100 ? '偏低' : '偏高') : 
            (latestRecord.creatinine < 90 ? '偏低' : '偏高')}`,
          value: latestRecord.creatinine,
          gender: gender,
          createTime: latestRecord.recordTime,
          readFlag: false
        })
      }
      
      warningList.value = warnings
    } else {
      warningList.value = []
    }
  })
}

function getWarningTypeText(type) {
  const types = {
    'BMI': 'BMI指数',
    'BP': '血压',
    'SUGAR': '血糖',
    'POTASSIUM': '血钾',
    'CHOLESTEROL': '胆固醇',
    'CREATININE': '肌酐'
  }
  return types[type] || type
}

function getNormalRange(type) {
  const ranges = {
    'BMI': '正常范围：18.5-23.9',
    'BP': '正常范围：收缩压<120mmHg，舒张压<80mmHg',
    'SUGAR': '正常范围：3.9-6.1mmol/L',
    'POTASSIUM': '正常范围：3.5-5.5mmol/L',
    'CHOLESTEROL': '正常范围：3.0-5.20mmol/L',
    'CREATININE': '正常范围：男性100-110umol/L，女性90-100umol/L'
  }
  return ranges[type] || ''
}

function formatValue(row) {
  if (row.warningType === 'BP') {
    return `${row.valueHigh}/${row.valueLow} mmHg`
  }
  const units = {
    'BMI': '',
    'SUGAR': ' mmol/L',
    'POTASSIUM': ' mmol/L',
    'CHOLESTEROL': ' mmol/L',
    'CREATININE': ' umol/L'
  }
  return row.value + (units[row.warningType] || '')
}

function getValueColor(row) {
  if (!row.value) return ''
  
  let isAbnormal = false
  switch (row.warningType) {
    case 'BMI':
      isAbnormal = row.value < 18.5 || row.value > 23.9
      break
    case 'BP':
      isAbnormal = row.valueHigh >= 120 || row.valueLow >= 80
      break
    case 'SUGAR':
      isAbnormal = row.value < 3.9 || row.value > 6.1
      break
    case 'POTASSIUM':
      isAbnormal = row.value < 3.5 || row.value > 5.5
      break
    case 'CHOLESTEROL':
      isAbnormal = row.value < 3.0 || row.value > 5.2
      break
    case 'CREATININE':
      const gender = row.gender // 0-女性，1-男性
      isAbnormal = gender === 1 ? 
        (row.value < 100 || row.value > 110) : 
        (row.value < 90 || row.value > 100)
      break
  }
  return isAbnormal ? '#F56C6C' : '#67C23A'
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

function markAsRead(message) {
  request.put(`/message/read/${message.id}`).then(() => {
    ElMessage.success('标记已读成功')
    loadAdvice() // 重新加载列表
  })
}

onMounted(() => {
  loadAdvice()
  loadWarnings()
})
</script>

<style scoped>
.el-table {
  margin-top: 20px;
}
</style> 