<template>
  <div class="login-container">
    <h1>登入頁面</h1>
    <p>這是未來的登入表單位置</p>
    <form @submit.prevent>
      <input type="text" placeholder="帳號" />
      <input type="password" placeholder="密碼" />
      <button>登入</button>
    </form>
  </div>
</template>

<script setup>
// 目前先留空，之後練習 Spring Security 登入時會在這裡寫程式碼
</script>

<style scoped>
.login-container {
  padding: 20px;
  text-align: center;
}
input {
  display: block;
  margin: 10px auto;
  padding: 8px;
}
</style>