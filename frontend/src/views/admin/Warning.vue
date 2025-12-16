<template>
  <el-card>
    <template #header>
      <span style="font-size:18px;font-weight:bold;">数据预警</span>
    </template>
    <el-tabs v-model="activeTab">
      <el-tab-pane label="BMI异常" name="bmi">
        <el-table :data="warnings.bmiWarning" border stripe>
          <el-table-column prop="userName" label="患者姓名"/>
          <el-table-column prop="bmi" label="BMI"/>
          <el-table-column prop="recordTime" label="时间"/>
        </el-table>
      </el-tab-pane>
      <el-tab-pane label="血压异常" name="bp">
        <el-table :data="warnings.bpWarning" border stripe>
          <el-table-column prop="userName" label="患者姓名"/>
          <el-table-column prop="bloodPressureHigh" label="收缩压"/>
          <el-table-column prop="bloodPressureLow" label="舒张压"/>
          <el-table-column prop="recordTime" label="时间"/>
        </el-table>
      </el-tab-pane>
      <el-tab-pane label="血糖异常" name="sugar">
        <el-table :data="warnings.sugarWarning" border stripe>
          <el-table-column prop="userName" label="患者姓名"/>
          <el-table-column prop="bloodSugar" label="血糖"/>
          <el-table-column prop="recordTime" label="时间"/>
        </el-table>
      </el-tab-pane>
      <el-tab-pane label="血钾异常" name="potassium">
        <el-table :data="warnings.potassiumWarning" border stripe>
          <el-table-column prop="userName" label="患者姓名"/>
          <el-table-column prop="potassium" label="血钾"/>
          <el-table-column prop="recordTime" label="时间"/>
        </el-table>
      </el-tab-pane>
      <el-tab-pane label="胆固醇异常" name="chol">
        <el-table :data="warnings.cholWarning" border stripe>
          <el-table-column prop="userName" label="患者姓名"/>
          <el-table-column prop="cholesterol" label="胆固醇"/>
          <el-table-column prop="recordTime" label="时间"/>
        </el-table>
      </el-tab-pane>
      <el-tab-pane label="肌酐异常" name="crea">
        <el-table :data="warnings.creaWarning" border stripe>
          <el-table-column prop="userName" label="患者姓名"/>
          <el-table-column prop="creatinine" label="肌酐"/>
          <el-table-column prop="recordTime" label="时间"/>
        </el-table>
      </el-tab-pane>
    </el-tabs>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import request from '@/api/request'
const warnings = ref({
  bmiWarning: [], bpWarning: [], sugarWarning: [], potassiumWarning: [], cholWarning: [], creaWarning: []
})
const activeTab = ref('bmi')
function load() {
  request.get('/analysis/warning-list').then(res => {
    warnings.value = res.data
  })
}
load()
</script>
