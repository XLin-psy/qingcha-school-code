<template>
	<div>
		<!-- 顶部 登陆及登陆用户信息 -->
		<div class="dy-index-top-container-div">
			<div v-if="true" class="dy-index-top-project-div">{{ projectName }}</div>
			<div style="display: flex;align-items: center;float: left;">
				<el-button v-if="!Token" @click="toLogin()" class="dy-index-top-login-button">登录/注册</el-button>
				<div v-if="Token" class="dy-index-top-usersinfo-div">
					用户名: {{ usersname }}；权限: {{ typename }}
				</div>
				<el-button v-if="Token" @click="goBackend" class="dy-index-top-logout-button">{{ type==0 ? "管理中心":"个人中心" }}</el-button>
				<el-button v-if="Token" @click="logout" class="dy-index-top-logout-button">退出</el-button>
			</div>
		</div>
		
		<!--主体-->
		<div class="dy-index-body-container-div">
			<!-- 顶部 系统水平导航组件 -->
			<system-menu></system-menu>
			<!-- 轮播图 -->
			<div class="banner-preview" :style='{"width":"100%","margin":"0 0 20px","height":"100%"}'>
				<!-- type="card"卡片形式 default 默认形式 horizontal 水平滚动 vertical 垂直滚动-->
				<el-carousel :style='{"width":"100%","margin":"0 auto","height":"100%","overflow-x":"hidden"}'  indicator-position="inside" arrow="always" type="card" direction="horizontal" height="360px" :autoplay="true" :interval="3000" :loop="true">
					<el-carousel-item :style='{"width":"50%","height":"100%"}' v-for="item in carouselList" :key="item.id" :label="item.id">
						<el-image class="dy-index-el-carousel-item-img" :src="baseUrl + item.image" fit="cover"></el-image>
					</el-carousel-item>
				</el-carousel>
			</div>
			<!--路由管理组件：各页面内容展示-->
			<router-view></router-view>
			<!-- 底部 友情链接 -->
			<div class="dy-index-bottom-container-div" v-if="lianjieList && lianjieList.length > 0">
				<div>友情链接</div>
				<div>
					<div v-for="item in lianjieList" :key="item.id" :style='{ "float": "left", "margin": "15px 10px" }'>
						<el-link class="dy-index-bottom-link" type="info" :underline="false" :href="item.url"
							target="_blank">{{ item.name }}</el-link></div>	
				</div>
			</div>
		</div>
		
	</div>
</template>

<script>
import Vue from 'vue'
export default {
	data() {
		return {
			activeIndex: '/index/home',
			baseUrl: this.$config.baseUrl,
			projectName: this.$config.projectName,
			carouselList: [],
			lianjieList: [],
			Token: localStorage.getItem('Token') ? localStorage.getItem('Token').replace('"', '').replace('"', '') : '',
			usersname: localStorage.getItem('usersname') ? localStorage.getItem('usersname').replace('"', '').replace('"', '') : '',
			typename: localStorage.getItem('typename') ? localStorage.getItem('typename').replace('"', '').replace('"', '') : '',
			type: localStorage.getItem('type')?localStorage.getItem('type').replace('"','').replace('"',''):'',
		}
	},
	created() {
		this.getCarousel();
		this.getAlLianjie();
		this.clearSession();
	},
	mounted() {
		this.activeIndex = localStorage.getItem('keyPath') || '/index/home';
	},
	watch: {
		$route(newValue) {
			let that = this
			let url = window.location.href
			let arr = url.split('#')
			// for (let x in this.menuList) {
			// 	if (newValue.path == this.menuList[x].url) {
			// 		this.activeIndex = x
			// 	}
			// }
			this.Token = localStorage.getItem('Token')
		},
	},
	methods: {
		handleSelect(keyPath) {
			if (keyPath) {
				localStorage.setItem('keyPath', keyPath)
			}
		},
		toLogin() {
			this.$router.push('/login');
		},
		logout() {
			localStorage.clear();
			this.clearSession();
			Vue.http.headers.common['Token'] = "";
			this.$router.push('/index/home');
			this.activeIndex = '0'
			localStorage.setItem('keyPath', '/index/home')
			this.Token = ''
			this.$forceUpdate()
			this.$message({
				message: '退出成功',
				type: 'success',
				duration: 1000,
			});
		},
		clearSession(){
			if(!localStorage.getItem('usersname'))
			{
				this.$http.get('logout').then(res => {
				if (res.data.code == 0) {
					console.log("退出成功");
				}
			});
			}
		},
		getCarousel() {
			this.$http.get('lunbo/all').then(res => {
				if (res.data.code == 0) {
					this.carouselList = res.data.data;
				}
			});
		},
		getAlLianjie() {
			this.$http.get('lianjie/all').then(res => {
				if (res.data.code == 0) {
					this.lianjieList = res.data.data;
				}
			});
		},
		goBackend() {
			// window.open(`${this.$config.baseUrl}admin/dist/index.html`, "_blank");
			window.location.href = `${this.$config.baseUrl}admin/dist/index.html`;
		},
		goMenu(path) {
			if (!localStorage.getItem('Token')) {
				this.toLogin();
			} else {
				this.$router.push(path);
			}
		},
	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	
</style>
