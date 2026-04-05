<template>
  <header>
    <nav>
      <RouterLink to="/">首頁</RouterLink> |
      <RouterLink to="/login">登入</RouterLink>
    </nav>
  </header>

  <main>
    <RouterView />
  </main>
</template>

<style scoped>
/* 簡單加一點樣式讓它好看一點 */
nav {
  padding: 1rem;
  background-color: #f8f9fa;
  border-bottom: 1px solid #ddd;
}
nav a {
  margin: 0 10px;
  text-decoration: none;
  color: #42b983;
}
nav a.router-link-active {
  font-weight: bold;
  text-decoration: underline;
}
</style>