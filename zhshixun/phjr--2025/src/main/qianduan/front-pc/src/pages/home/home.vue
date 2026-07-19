<template>
	<div class="home-preview">
		<!-- 欢迎区域 -->
		<div class="welcome-section">
			<h1>欢迎使用普惠金融管理系统</h1>
			<p>为您提供专业、便捷的金融服务</p>
		</div>
		
		<!-- 首页功能模块 - 田字格展示 -->
		<div class="module-grid">
			<div class="grid-item news-item" @click="toModule('news')">
				<div class="item-content">
					<div class="icon-wrapper">
						<i class="icon iconfont icon-xinwen"></i>
					</div>
					<h3>活动资讯</h3>
					<p>最新活动和资讯信息</p>
				</div>
			</div>
			
			<div class="grid-item loan-item" @click="toModule('daikuanfuwu')">
				<div class="item-content">
					<div class="icon-wrapper">
						<i class="icon iconfont icon-daikuan"></i>
					</div>
					<h3>贷款服务推荐</h3>
					<p>优质贷款服务推荐</p>
				</div>
			</div>
			
			<div class="grid-item info-item" @click="toModule('xuanchuanxinxi')">
				<div class="item-content">
					<div class="icon-wrapper">
						<i class="icon iconfont icon-xuanchuan"></i>
					</div>
					<h3>宣传信息展示</h3>
					<p>最新宣传信息展示</p>
				</div>
			</div>
			
			<div class="grid-item link-item" @click="toModule('friendlink')">
				<div class="item-content">
					<div class="icon-wrapper">
						<i class="icon iconfont icon-lianjie"></i>
					</div>
					<h3>友情链接</h3>
					<p>合作伙伴链接</p>
				</div>
			</div>
		</div>
		
		<!-- 快速导航区域 -->
		<div class="quick-nav">
			<h2>快速导航</h2>
			<div class="nav-links">
				<el-button type="primary" plain @click="toModule('news')">查看最新活动</el-button>
				<el-button type="success" plain @click="toModule('daikuanfuwu')">了解贷款服务</el-button>
			</div>
		</div>
	</div>
</template>

<script>
export default {
	//数据集合
	data() {
		return {
			baseUrl: '',
		}
	},
	created() {
		this.baseUrl = this.$config.baseUrl;
	},
	mounted() {
	},
	beforeDestroy() {
	},
	//方法集合
	methods: {
		// 跳转到对应模块
		toModule(module) {
			if (module === 'news') {
				this.$router.push('/index/news');
			} else if (module === 'daikuanfuwu') {
				this.$router.push('/index/daikuanfuwu');
			} else if (module === 'xuanchuanxinxi') {
				this.$router.push('/index/xuanchuanxinxi');
			} else if (module === 'friendlink') {
				this.$router.push('/index/friendlink');
			}
		}
	}
}
</script>

<style scoped>
/* 全局样式重置 */
* {
	box-sizing: border-box;
	margin: 0;
	padding: 0;
}

.home-preview {
	padding: 40px 20px;
	margin: 0;
	background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
	min-height: 100vh;
	width: 100%;
	display: flex;
	flex-direction: column;
	align-items: center;
}

/* 欢迎区域 */
.welcome-section {
	text-align: center;
	margin-bottom: 60px;
	color: #fff;
	max-width: 1200px;
	width: 100%;
}

.welcome-section h1 {
	font-size: 36px;
	font-weight: bold;
	margin-bottom: 15px;
	text-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
}

.welcome-section p {
	font-size: 18px;
	opacity: 0.9;
}

/* 田字格布局 */
.module-grid {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
	gap: 40px;
	max-width: 1200px;
	width: 100%;
	margin-bottom: 60px;
}

/* 网格项样式 */
.grid-item {
	background: #fff;
	border-radius: 16px;
	box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
	cursor: pointer;
	transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
	position: relative;
	overflow: hidden;
	height: 320px;
	display: flex;
	align-items: center;
	justify-content: center;
}

.grid-item:hover {
	transform: translateY(-12px) scale(1.02);
	box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
}

/* 顶部颜色条 */
.grid-item::before {
	content: '';
	position: absolute;
	top: 0;
	left: 0;
	width: 100%;
	height: 6px;
}

.news-item::before {
	background: linear-gradient(90deg, #fdd922 0%, #ffb347 100%);
}

.loan-item::before {
	background: linear-gradient(90deg, #007aff 0%, #5ac8fa 100%);
}

.info-item::before {
	background: linear-gradient(90deg, #ff9500 0%, #ff6b6b 100%);
}

.link-item::before {
	background: linear-gradient(90deg, #34c759 0%, #5856d6 100%);
}

/* 内容区域 */
.item-content {
	display: flex;
	flex-direction: column;
	justify-content: center;
	align-items: center;
	text-align: center;
	padding: 40px 30px;
	transition: all 0.3s ease;
}

/* 图标容器 */
.icon-wrapper {
	width: 100px;
	height: 100px;
	border-radius: 50%;
	background: #f8f9fa;
	display: flex;
	align-items: center;
	justify-content: center;
	margin-bottom: 25px;
	transition: all 0.3s ease;
}

.grid-item:hover .icon-wrapper {
	transform: scale(1.1) rotate(5deg);
}

.news-item:hover .icon-wrapper {
	background: rgba(253, 217, 34, 0.1);
}

.loan-item:hover .icon-wrapper {
	background: rgba(0, 122, 255, 0.1);
}

.info-item:hover .icon-wrapper {
	background: rgba(255, 149, 0, 0.1);
}

.link-item:hover .icon-wrapper {
	background: rgba(52, 199, 89, 0.1);
}

/* 图标样式 */
.item-content i {
	font-size: 50px;
	color: #666;
	transition: color 0.3s ease;
}

.news-item:hover i {
	color: #fdd922;
}

.loan-item:hover i {
	color: #007aff;
}

.info-item:hover i {
	color: #ff9500;
}

.link-item:hover i {
	color: #34c759;
}

/* 标题样式 */
.item-content h3 {
	font-size: 24px;
	font-weight: 700;
	margin-bottom: 12px;
	color: #333;
	transition: color 0.3s ease;
}

.grid-item:hover h3 {
	color: #4a5568;
}

/* 描述文字 */
.item-content p {
	font-size: 16px;
	color: #718096;
	line-height: 1.6;
	margin: 0;
}

/* 快速导航区域 */
.quick-nav {
	text-align: center;
	max-width: 1200px;
	width: 100%;
	background: rgba(255, 255, 255, 0.1);
	padding: 40px;
	border-radius: 16px;
	backdrop-filter: blur(10px);
	border: 1px solid rgba(255, 255, 255, 0.2);
}

.quick-nav h2 {
	color: #fff;
	font-size: 24px;
	margin-bottom: 30px;
}

.nav-links {
	display: flex;
	gap: 20px;
	justify-content: center;
	flex-wrap: wrap;
}

/* 响应式设计 */
@media (max-width: 768px) {
	.home-preview {
		padding: 30px 15px;
	}
	
	.welcome-section h1 {
		font-size: 28px;
	}
	
	.welcome-section p {
		font-size: 16px;
	}
	
	.module-grid {
		grid-template-columns: 1fr;
		gap: 30px;
	}
	
	.grid-item {
		height: 280px;
	}
	
	.icon-wrapper {
		width: 80px;
		height: 80px;
	}
	
	.item-content i {
		font-size: 40px;
	}
	
	.item-content h3 {
		font-size: 22px;
	}
	
	.quick-nav {
		padding: 30px 20px;
	}
	
	.nav-links {
		flex-direction: column;
		align-items: center;
	}
}

@media (min-width: 769px) and (max-width: 1024px) {
	.module-grid {
		grid-template-columns: repeat(2, 1fr);
	}
}
</style>