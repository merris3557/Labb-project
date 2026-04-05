<template>
  <div>
    <h1>測試後端連線</h1>
    <p>後端訊息：{{ message }}</p>
    <button @click="fetchData">點我抓取資料</button>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import axios from 'axios'

const message = ref('尚未連線')

const fetchData = async () => {
  try {
    const response = await axios.get('http://localhost:8080/api/test')
    message.value = response.data.message
  } catch (error) {
    message.value = '連線失敗：' + error.message
  }
}
</script>