<template>
  <BaseLayout>
    <template #menu>
      <el-menu-item index="/admin/analysis">
        <el-icon><PieChart /></el-icon>
        <span>数据分析</span>
      </el-menu-item>
      <el-menu-item index="/admin/users">
        <el-icon><User /></el-icon>
        <span>用户管理</span>
      </el-menu-item>
      <el-menu-item index="/admin/records">
        <el-icon><Document /></el-icon>
        <span>健康档案</span>
      </el-menu-item>
      <!-- <el-menu-item index="/admin/appointments">
        <el-icon><Calendar /></el-icon>
        <span>预约管理</span>
      </el-menu-item> -->
      <el-menu-item index="/admin/knowledge">
        <el-icon><Reading /></el-icon>
        <span>健康知识</span>
      </el-menu-item>
      <el-menu-item index="/admin/message">
        <el-icon><Bell /></el-icon>
        <span>健康建议</span>
      </el-menu-item>
      <el-menu-item index="/admin/warning">
        <el-icon><Warning /></el-icon>
        <span>数据预警</span>
      </el-menu-item>
    </template>
    <template #header>
      管理端
    </template>
  </BaseLayout>
</template>
<script setup>
import BaseLayout from '@/layouts/BaseLayout.vue'
import { PieChart, User, Document, Calendar, Reading, Bell, Warning } from '@element-plus/icons-vue'
</script> 