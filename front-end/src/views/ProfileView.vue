
<template>
	<div class="profile-container">
		<h2>個人檔案</h2>
		<div class="profile-info">
			<p><strong>使用者名稱：</strong>{{ username }}</p>
			<p><strong>電子郵件：</strong>{{ email }}</p>
		</div>
		<button @click="logout">登出</button>
	</div>
</template>

<script>
export default {
	name: 'ProfileView',
	data() {
		return {
			username: 'DemoUser', // 這裡可改為從 store 或 API 取得
			email: 'demo@example.com',
		}
	},
	methods: {
		logout() {
			// 這裡可加入實際的登出邏輯
			alert('已登出！');
			this.$router.push('/login');
		}
	}
}
</script>

<style scoped>
.profile-container {
	max-width: 400px;
	margin: 40px auto;
	padding: 24px;
	border: 1px solid #eee;
	border-radius: 8px;
	background: #fff;
	box-shadow: 0 2px 8px rgba(0,0,0,0.05);
}
.profile-info {
	margin-bottom: 20px;
}
button {
	padding: 8px 24px;
	background: #42b983;
	color: #fff;
	border: none;
	border-radius: 4px;
	cursor: pointer;
	font-size: 16px;
}
button:hover {
	background: #369870;
}
</style>
