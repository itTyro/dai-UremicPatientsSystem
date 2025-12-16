<template>
  <div>
    <div style="margin-bottom: 20px; text-align: right;">
      <el-button type="primary" @click="exportToWord">导出Word</el-button>
    </div>
    <div style="display: flex; gap: 20px;">
      <el-card style="flex: 1;">
        <div ref="barChart" style="width: 100%; height: 300px;"></div>
      </el-card>
      <el-card style="flex: 1;">
        <div ref="pieChart" style="width: 100%; height: 300px;"></div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'
import request from '@/api/request'
import { ElMessage } from 'element-plus'
import { Document, Packer, Paragraph, ImageRun, HeadingLevel } from 'docx'

const barChart = ref(null)
const pieChart = ref(null)
let barChartInstance = null
let pieChartInstance = null

// 导出到Word功能
async function exportToWord() {
  try {
    // 获取图表图片
    const barChartImage = barChartInstance.getDataURL({
      type: 'png',
      pixelRatio: 3,
      backgroundColor: '#fff',
      width: 800,
      height: 500
    })
    const pieChartImage = pieChartInstance.getDataURL({
      type: 'png',
      pixelRatio: 3,
      backgroundColor: '#fff',
      width: 800,
      height: 500
    })

    // 将base64图片转换为Uint8Array
    const barChartData = base64ToUint8Array(barChartImage)
    const pieChartData = base64ToUint8Array(pieChartImage)

    // 创建Word文档
    const doc = new Document({
      sections: [{
        properties: {},
        children: [
          new Paragraph({
            text: '患者健康数据分析报告',
            heading: HeadingLevel.HEADING_1,
            alignment: 'center'
          }),
          new Paragraph({
            text: '健康指标合格率',
            heading: HeadingLevel.HEADING_2
          }),
          new Paragraph({
            children: [
              new ImageRun({
                data: barChartData,
                transformation: {
                  width: 500,
                  height: 312.5
                }
              })
            ],
            alignment: 'center'
          }),
          new Paragraph({
            text: '整体健康状况分布',
            heading: HeadingLevel.HEADING_2
          }),
          new Paragraph({
            children: [
              new ImageRun({
                data: pieChartData,
                transformation: {
                  width: 500,
                  height: 312.5
                }
              })
            ],
            alignment: 'center'
          })
        ]
      }]
    })

    // 生成文档并下载
    const blob = await Packer.toBlob(doc)
    const url = window.URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = '患者健康数据分析报告.docx'
    link.click()
    window.URL.revokeObjectURL(url)

    ElMessage.success('Word文档已导出，请查看下载文件夹')
  } catch (error) {
    console.error('导出失败:', error)
    ElMessage.error('导出失败，请重试')
  }
}

// 辅助函数：将base64转换为Uint8Array
function base64ToUint8Array(base64) {
  const binaryString = window.atob(base64.split(',')[1])
  const bytes = new Uint8Array(binaryString.length)
  for (let i = 0; i < binaryString.length; i++) {
    bytes[i] = binaryString.charCodeAt(i)
  }
  return bytes
}

onMounted(() => {
  // 加载柱状图数据
  request.get('/analysis/overview').then(res => {
    const data = res.data
    barChartInstance = echarts.init(barChart.value)
    barChartInstance.setOption({
      title: { text: '健康指标合格率' },
      tooltip: {},
      legend: { data: ['合格', '不合格'] },
      dataset: {
        source: [
          ['指标', '合格', '不合格'],
          ['BMI', data.bmiOk, data.bmiNotOk],
          ['血压', data.bpOk, data.bpNotOk],
          ['血糖', data.sugarOk, data.sugarNotOk],
          ['血钾', data.potassiumOk, data.potassiumNotOk],
          ['胆固醇', data.cholOk, data.cholNotOk],
          ['肌酐', data.creaOk, data.creaNotOk]
        ]
      },
      xAxis: { type: 'category' },
      yAxis: {},
      series: [{ type: 'bar' }, { type: 'bar' }]
    })
  })

  // 加载饼图数据
  request.get('/analysis/health-distribution').then(res => {
    const data = res.data
    pieChartInstance = echarts.init(pieChart.value)
    pieChartInstance.setOption({
      title: { text: '整体健康状况分布' },
      tooltip: {
        trigger: 'item',
        formatter: '{b}: {c}人 ({d}%)'
      },
      legend: {
        orient: 'vertical',
        left: '5%',
        top: 'middle',
        itemWidth: 10,
        itemHeight: 10,
        textStyle: {
          fontSize: 12
        }
      },
      series: [
        {
          type: 'pie',
          radius: '45%',
          center: ['65%', '50%'],
          data: [
            { value: data.normal, name: '各项指标正常' },
            { value: data.abnormal, name: '存在异常指标' }
          ],
          emphasis: {
            itemStyle: {
              shadowBlur: 10,
              shadowOffsetX: 0,
              shadowColor: 'rgba(0, 0, 0, 0.5)'
            }
          },
          label: {
            show: true,
            position: 'outside',
            formatter: '{b}: {d}%'
          }
        }
      ]
    })
  })
})
</script> 