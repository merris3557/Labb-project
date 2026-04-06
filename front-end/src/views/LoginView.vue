<template>
  <div class="login-container">
    <h1>登入頁面</h1>
    <p>請輸入您的帳號密碼</p>
    <form @submit.prevent="handleLogin">
      <input v-model="email" type="email" placeholder="信箱 (test@test.com)" required />
      <input v-model="password" type="password" placeholder="密碼" required />
      <button type="submit">登入</button>
    </form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router' // 1. 引入

const router = useRouter() // 2. 實例化 (這一行最重要！)

// 1. 定義響應式變數，用來接收輸入框的值
const email = ref('')
const password = ref('')

const handleLogin = async () => {
  // // 檢查變數是否正確拿到值
  // console.log('正在登入...', email.value)

  // try {
  //   const response = await axios.post('http://localhost:8080/api/auth/login', {
  //     email: email.value,    // 會拿到 ref 盒子裡的值
  //     password: password.value
  //   });
    
  //   // 2. 取得 Token 並儲存
  //   const token = response.data.token;
  //   localStorage.setItem('token', token);
    
  //   alert('登入成功！歡迎 ' + response.data.name);
    
  //   登入成功後通常會跳轉到首頁
  //   window.location.href = '/'; 
  // } catch (error) {
  //   console.error('錯誤詳情:', error);
  //   alert('登入失敗：' + (error.response?.data || '伺服器錯誤'));
  // }

  console.log('嘗試登入:', email.value)
  
  try {
    // 3. 發送請求給後端
    const response = await axios.post('http://localhost:8080/api/auth/login', {
      email: email.value,
      password: password.value
    });
    
    // 4. 成功後拆解資料
    const { token, name } = response.data;
    
    // 5. 存入 localStorage (這樣重新整理頁面才不會消失)
    localStorage.setItem('token', token);
    localStorage.setItem('userName', name);
    
    alert(`登入成功！歡迎回來 ${name}`);

    // 6. 執行跳轉：去到你的「首頁」或「後台」
    // 假設你的首頁路由名稱是 'home' 或路徑是 '/'
    router.push('/') 
    
  } catch (error) {
    console.error('登入報錯:', error);
    // 這裡可以根據後端回傳的 401 或 403 給出不同提示
    const errorMsg = error.response?.data || '帳號或密碼錯誤';
    alert('登入失敗：' + errorMsg);
  }
}
</script>

<style scoped>
/* 你的樣式很棒，先維持原樣 */
.login-container {
  padding: 20px;
  text-align: center;
}
input {
  display: block;
  margin: 10px auto;
  padding: 8px;
  width: 250px;
}
button {
  padding: 8px 20px;
  cursor: pointer;
  background-color: #42b983;
  color: white;
  border: none;
  border-radius: 4px;
}
</style>