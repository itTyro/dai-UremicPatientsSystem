<template>
  <BaseLayout>
    <template #menu>
      <el-menu-item index="/patient/health">
        <el-icon><Document /></el-icon>
        <span>健康记录</span>
      </el-menu-item>
      <el-menu-item index="/patient/message">
        <el-icon><Bell /></el-icon>
        <span>消息通知</span>
      </el-menu-item>
      <el-menu-item index="/patient/knowledge">
        <el-icon><Reading /></el-icon>
        <span>健康知识</span>
      </el-menu-item>
      <el-menu-item index="/patient/appointment">
        <el-icon><Calendar /></el-icon>
        <span>预约挂号</span>
      </el-menu-item>
      <el-menu-item index="/patient/profile">
        <el-icon><User /></el-icon>
        <span>个人信息</span>
      </el-menu-item>
    </template>
    <template #header>
      患者端
    </template>
  </BaseLayout>
</template>
<script setup>
import BaseLayout from '@/layouts/BaseLayout.vue'
import { Document, Bell, Reading, Calendar, User } from '@element-plus/icons-vue'
</script> 