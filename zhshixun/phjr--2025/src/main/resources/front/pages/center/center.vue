<template>
	<view class="content">
		<view :style='{"minHeight":"100vh","width":"100%","padding":"40rpx 0 0","position":"relative","background":"url(http://codegen.caihongy.cn/20250811/9b967684b4b14b0798885cba72ff0840.jpg) no-repeat center top / 100% auto,#ffffff","height":"auto"}'>
			<view v-if="user&&user.id" :style='{"minHeight":"auto","padding":"48rpx 24rpx 0","margin":"0 0 20rpx 0","borderRadius":"0","background":"none","display":"flex","width":"100%","position":"unset","height":"auto"}' @tap="onPageTap('../user-info/user-info')" class="header" v-bind:class="{'status':isH5Plus}">
				<view :style='{"width":"100%","position":"relative","flexWrap":"wrap","display":"flex","height":"auto"}' v-if="tableName=='qiye'" class="userinfo">
					<image :style='{"width":"120rpx","padding":"0","margin":"0 10rpx 0 0","borderRadius":"100%","float":"left","height":"120rpx"}' :src="user.touxiang?baseUrl+user.touxiang:require('../../static/gen/upload.png')"></image>
					<view :style='{"width":"calc(100% - 130rpx)","flexDirection":"column","background":"none","justifyContent":"center","display":"flex"}' class="info">
						<view :style='{"width":"100%","padding":"0 40rpx 0 0","lineHeight":"48rpx","fontSize":"28rpx","color":"#333","textAlign":"left"}'>{{user.qiyebianhao}}<text v-if="user.vip&& user.vip=='是'">(VIP)</text></view>
					</view>
					
					<view :style='{"padding":"20rpx 40rpx","margin":"0px 0 0","color":"#fff","borderRadius":"20rpx","flexWrap":"wrap","background":"rgba(0,0,0,.5)","display":"flex","width":"100%","clear":"both","fontSize":"28rpx","justifyContent":"center","order":"5"}' class="info">
						<view :style='{"width":"auto","margin":"0 20rpx 0 0","lineHeight":"48rpx","fontSize":"inherit","display":"flex"}'>
							<span :style='{"color":"inherit","whiteSpace":"nowrap"}'>联系方式：</span>
							<span :style='{"color":"inherit"}'>{{user.lianxifangshi}}</span>
						</view>
					</view>
					<view :style='{"border":"0px solid #ffffff80","padding":"0px","margin":"30rpx 0","borderRadius":"20rpx","background":"rgba(255,255,255,0)","display":"flex","width":"100%"}'>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-zan10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>点赞 {{user.thumbsnum}}</text>
					  </view>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-shoucang10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>收藏 {{user.storenum}}</text>
					  </view>
					</view>
				</view>
				<view :style='{"width":"100%","position":"relative","flexWrap":"wrap","display":"flex","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" class="userinfo">
					<image :style='{"width":"120rpx","padding":"0","margin":"0 10rpx 0 0","borderRadius":"100%","float":"left","height":"120rpx"}' :src="user.touxiang?baseUrl+user.touxiang:require('../../static/gen/upload.png')"></image>
					<view :style='{"width":"calc(100% - 130rpx)","flexDirection":"column","background":"none","justifyContent":"center","display":"flex"}' class="info">
						<view :style='{"width":"100%","padding":"0 40rpx 0 0","lineHeight":"48rpx","fontSize":"28rpx","color":"#333","textAlign":"left"}'>{{user.yinxingzhanghao}}<text v-if="user.vip&& user.vip=='是'">(VIP)</text></view>
					</view>
					
					<view :style='{"padding":"20rpx 40rpx","margin":"0px 0 0","color":"#fff","borderRadius":"20rpx","flexWrap":"wrap","background":"rgba(0,0,0,.5)","display":"flex","width":"100%","clear":"both","fontSize":"28rpx","justifyContent":"center","order":"5"}' class="info">
						<view :style='{"width":"auto","margin":"0 20rpx 0 0","lineHeight":"48rpx","fontSize":"inherit","display":"flex"}'>
							<span :style='{"color":"inherit","whiteSpace":"nowrap"}'>联系方式：</span>
							<span :style='{"color":"inherit"}'>{{user.lianxifangshi}}</span>
						</view>
					</view>
					<view :style='{"border":"0px solid #ffffff80","padding":"0px","margin":"30rpx 0","borderRadius":"20rpx","background":"rgba(255,255,255,0)","display":"flex","width":"100%"}'>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-zan10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>点赞 {{user.thumbsnum}}</text>
					  </view>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-shoucang10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>收藏 {{user.storenum}}</text>
					  </view>
					</view>
				</view>
				<view :style='{"width":"100%","position":"relative","flexWrap":"wrap","display":"flex","height":"auto"}' v-if="tableName=='users'" class="userinfo">
					<view :style='{"width":"calc(100% - 130rpx)","flexDirection":"column","background":"none","justifyContent":"center","display":"flex"}' class="info">
						<view :style='{"width":"100%","padding":"0 40rpx 0 0","lineHeight":"48rpx","fontSize":"28rpx","color":"#333","textAlign":"left"}'>{{user.username}}<text v-if="user.vip&& user.vip=='是'">(VIP)</text></view>
					</view>
					
					<view :style='{"padding":"20rpx 40rpx","margin":"0px 0 0","color":"#fff","borderRadius":"20rpx","flexWrap":"wrap","background":"rgba(0,0,0,.5)","display":"flex","width":"100%","clear":"both","fontSize":"28rpx","justifyContent":"center","order":"5"}' class="info">
					</view>
					<view :style='{"border":"0px solid #ffffff80","padding":"0px","margin":"30rpx 0","borderRadius":"20rpx","background":"rgba(255,255,255,0)","display":"flex","width":"100%"}'>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-zan10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>点赞 {{user.thumbsnum}}</text>
					  </view>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-shoucang10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>收藏 {{user.storenum}}</text>
					  </view>
					</view>
				</view>
				<view :style='{"width":"100%","position":"relative","flexWrap":"wrap","display":"flex","height":"auto"}' v-if="tableName=='fengkongguanliyuan'" class="userinfo">
					<image :style='{"width":"120rpx","padding":"0","margin":"0 10rpx 0 0","borderRadius":"100%","float":"left","height":"120rpx"}' :src="user.touxiang?baseUrl+user.touxiang:require('../../static/gen/upload.png')"></image>
					<view :style='{"width":"calc(100% - 130rpx)","flexDirection":"column","background":"none","justifyContent":"center","display":"flex"}' class="info">
						<view :style='{"width":"100%","padding":"0 40rpx 0 0","lineHeight":"48rpx","fontSize":"28rpx","color":"#333","textAlign":"left"}'>{{user.guanliyuanzhanghao}}<text v-if="user.vip&& user.vip=='是'">(VIP)</text></view>
					</view>
					
					<view :style='{"padding":"20rpx 40rpx","margin":"0px 0 0","color":"#fff","borderRadius":"20rpx","flexWrap":"wrap","background":"rgba(0,0,0,.5)","display":"flex","width":"100%","clear":"both","fontSize":"28rpx","justifyContent":"center","order":"5"}' class="info">
						<view :style='{"width":"auto","margin":"0 20rpx 0 0","lineHeight":"48rpx","fontSize":"inherit","display":"flex"}'>
							<span :style='{"color":"inherit","whiteSpace":"nowrap"}'>手机：</span>
							<span :style='{"color":"inherit"}'>{{user.shouji}}</span>
						</view>
					</view>
					<view :style='{"border":"0px solid #ffffff80","padding":"0px","margin":"30rpx 0","borderRadius":"20rpx","background":"rgba(255,255,255,0)","display":"flex","width":"100%"}'>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-zan10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>点赞 {{user.thumbsnum}}</text>
					  </view>
					  <view :style='{"border":"2rpx solid #ffffff","padding":"10rpx","margin":"0 20rpx 0 0","borderRadius":"40rpx","background":"rgba(255,255,255,.5)","display":"flex"}'>
					    <text class="icon iconfont icon-shoucang10" :style='{"margin":"0 4rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333","order":"2"}'></text>
					    <text :style='{"margin":"0 20rpx 0 0","lineHeight":"1.5","fontSize":"28rpx","color":"#333"}'>收藏 {{user.storenum}}</text>
					  </view>
					</view>
				</view>
				<view :style='{"padding":"0 20rpx 0 10rpx","alignItems":"center","top":"40rpx","borderRadius":"40rpx 0 0 40rpx","background":"#00000080","display":"flex","width":"160rpx","position":"absolute","right":"0px","justifyContent":"center","height":"auto"}' class="setting">
					<text class="icon iconfont icon-qita6" :style='{"border":"0","margin":"0 10rpx 0 0","color":"#fff","borderRadius":"0","width":"40rpx","lineHeight":"40rpx","fontSize":"36rpx"}'></text>
					<text :style='{"color":"#fff","lineHeight":"60rpx","fontSize":"28rpx"}'>设置</text>
				</view>
			</view>
			
			<view v-else :style='{"minHeight":"auto","padding":"48rpx 24rpx 0","margin":"0 0 20rpx 0","borderRadius":"0","background":"none","display":"flex","width":"100%","position":"unset","height":"auto"}' @tap="loginClick" class="header" v-bind:class="{'status':isH5Plus}">
				<view :style='{"alignItems":"center","color":"#333","background":"none","display":"flex","width":"100%","fontSize":"36rpx","justifyContent":"center","height":"300rpx"}'>登录/注册</view>
			</view>
			
			<view :style='{"width":"100%","background":"none","height":"auto"}' class="list">
				
				<view :style='{"width":"calc(100% - 48rpx)","padding":"0px 0 0","margin":"40rpx auto","borderRadius":"20rpx","background":"#fff","height":"auto"}'>
					<view :style='{"padding":"0 0 0 80rpx","margin":"0 0 40rpx","borderColor":"#23baf7","color":"#000","textAlign":"left","display":"none","background":"url(http://codegen.caihongy.cn/20241110/8dff7d1201304c20b53f3530844a8261.png) no-repeat left center","borderWidth":"0 0 0 0px","width":"100%","fontSize":"44rpx","position":"relative","borderStyle":"solid","fontWeight":"600"}'>
						<view :style='{"color":"#000","fontSize":"44rpx"}'>我的服务</view>
					</view>
					<view class="me-menu-view">
						<block v-for="item in menuList" v-bind:key="item.roleName">
							<block v-if="role==item.roleName" v-bind:key="menu.menu" v-for="(menu,index) in item.backMenu">
								<block v-bind:key="child.tableName" v-for=" (child,sort) in menu.child">
									<view class="me-menu-item" v-if="hasBack(child.tableName)" @tap="onPageTap('../'+child.tableName+'/list?userid='+user.id+'&menuJump='+child.menuJump)" hover-class="hover">
										<view class="me-menu-icon" :class="child.appFrontIcon" :style="{'color': meMenuColor[index]}"></view>
										<view class="text">{{child.menu}}</view>
										<view class="icon iconfont icon-jinru"></view>
									</view>
								</block>
							</block>
						</block>


						<view v-if="user&&user.id" @tap="onPageTap('../messages/list')" class="me-menu-item" hover-class="hover">
							<view class="cuIcon-message me-menu-icon" :style="{'color': meMenuColor[0]}"></view>
							<view class="text">用户留言</view>
							<view class="icon iconfont icon-jinru"></view>
						</view>
						<view v-if="user&&user.id" @tap="passwordShow()" class="me-menu-item" hover-class="hover">
							<view class="cuIcon-lock me-menu-icon" :style="{'color': meMenuColor[6]}"></view>
							<view class="text">修改密码</view>
							<view class="icon iconfont icon-jinru"></view>
						</view>
					</view>
				</view>
			</view>
			
			<!-- 推荐 -->
			<view class="recommend" :style='{"width":"calc(100% - 48rpx)","margin":"20rpx auto","background":"none","height":"auto"}' v-if="recommendList.length">
				<view :style='{"padding":"0 0 0 0px","margin":"0 0 40rpx","borderColor":"#23baf7","color":"#000","textAlign":"left","background":"none","borderWidth":"0 0 0 0px","width":"100%","fontSize":"44rpx","position":"relative","borderStyle":"solid","fontWeight":"600"}'>为你推荐</view>
				<view :style='{"padding":"0","borderRadius":"20rpx","flexWrap":"wrap","background":"none","display":"flex","width":"100%","justifyContent":"space-between","height":"auto"}'>
					<view v-for="(item,index) in recommendList" :key="index" :style='{"border":"0px solid #174add60","padding":"0px","margin":"0 0 40rpx","borderRadius":"20rpx","background":"#fff","width":"48%","height":"auto"}' @click="recommendDetail(item.id)">
						<image v-if="preHttp(item[recommendPicture])" :style='{"width":"100%","margin":"0","objectFit":"cover","borderRadius":"12rpx","display":"block","height":"240rpx"}' :src="item[recommendPicture]"></image>
						<image v-else :style='{"width":"100%","margin":"0","objectFit":"cover","borderRadius":"12rpx","display":"block","height":"240rpx"}' :src="item[recommendPicture]?(baseUrl + item[recommendPicture].split(',')[0]):''"></image>
						<view :style='{"padding":"0 8rpx","overflow":"hidden","whiteSpace":"nowrap","color":"#333","width":"100%","lineHeight":"48rpx","fontSize":"28rpx","textOverflow":"ellipsis"}'>{{item[recommendTitle]}}</view>
						<view :style='{"width":"100%","padding":"0 8rpx","lineHeight":"48rpx","fontSize":"26rpx","color":"#999","textAlign":"right"}'>{{item.addtime}}</view>
					</view>
				</view>
			</view>
			<view style="width: 100%;height: 80px"></view>
		</view>
		<uni-popup class="popup-content" ref="passwordPopup" type="bottom">
			<view class="passwordForm">
				<view class="passwordInput">
					<input type="password" v-model="passwordForm.mima" placeholder="原密码" />
				</view>
				<view class="passwordInput">
					<input type="password" v-model="passwordForm.newmima" placeholder="新密码" />
				</view>
				<view class="passwordInput">
					<input type="password" v-model="passwordForm.newmima1" placeholder="确认密码" />
				</view>
				<view class="passwordBtnView">
					<button class="passwordBtn" @click="updatePassword">更新</button>
				</view>
			</view>
		</uni-popup>
	</view>
</template>
<script>
	import menu from '@/utils/menu'
	export default {
		data() {
			return {
				isH5Plus: true,
				user: {},
				tableName:'',
				role: '',
				menuList: [],
				iconArr: [
					'cuIcon-same',
					'cuIcon-deliver',
					'cuIcon-evaluate',
					'cuIcon-shop',
					'cuIcon-ticket',
					'cuIcon-cascades',
					'cuIcon-discover',
					'cuIcon-question',
					'cuIcon-pic',
					'cuIcon-filter',
					'cuIcon-footprint',
					'cuIcon-pulldown',
					'cuIcon-pullup',
					'cuIcon-moreandroid',
					'cuIcon-refund',
					'cuIcon-qrcode',
					'cuIcon-remind',
					'cuIcon-profile',
					'cuIcon-home',
					'cuIcon-message',
					'cuIcon-link',
					'cuIcon-lock',
					'cuIcon-unlock',
					'cuIcon-vip',
					'cuIcon-weibo',
					'cuIcon-activity',
					'cuIcon-friendadd',
					'cuIcon-friendfamous',
					'cuIcon-friend',
					'cuIcon-goods',
					'cuIcon-selection'
				],
				recommendList: [],
				recommendTable: '',
				recommendTitle: '',
				recommendPicture: '',
				passwordForm: {
					mima: '',
					newmima: '',
					newmima1: '',
				},
				meMenuColor: '#1ccb96,#75b2fd,#fee232,#1ccb96,#75b2fd,#fee232,#351c6c,#f093a9,#a7c23a,#104eff,#10441f,#a21233,#503319'.split(',')
			};
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
		},
		async onLoad(){
			let menus = menu.list();
			this.menuList = menus;
			this.meMenuColor = this.meMenuColor.sort(()=> {
				return (0.5-Math.random());
			});
		},
		async onShow(){
            uni.removeStorageSync("useridTag");
			this.role = uni.getStorageSync("appRole");
			await this.getSession()
			this.getThumbsup()
			this.getStoreup()
			this.tableName = uni.getStorageSync("nowTable");
			let menus = menu.list();
			this.menuList = menus;
			this.getRecommendList()
			this.$forceUpdate()
		},
		methods: {
			hasBack(tableName) {
				if(tableName.indexOf('chapter')!=-1) {
					return false
				}
				return true
			},
			async getSession(){
				let table = uni.getStorageSync("nowTable");
				let res = await this.$api.session(table);
				this.user = res.data;
				this.$forceUpdate()
			},
			async getThumbsup(){
				if(!this.user||!this.user.id){
					return false
				}
				let res = await this.$api.page('storeup',{userid: this.user.id,type: 21})
				this.user.thumbsnum = Number(res.data.total)
				this.$forceUpdate()
			},
			async getStoreup(){
				if(!this.user||!this.user.id){
					return false
				}
				let res = await this.$api.page('storeup',{userid: this.user.id,type: 1})
				this.user.storenum = Number(res.data.total)
				this.$forceUpdate()
			},
			loginClick(){
				uni.navigateTo({
					url: '../login/login'
				});
			},
			onPageTap(url) {
                uni.setStorageSync("useridTag",1);
				uni.navigateTo({
					url: url,
					fail: function() {
						uni.switchTab({
							url: url
						});
					}
				});
			},
			hasTranslate(){
				for(let x in this.menuList){
					if(this.menuList[x].roleName == this.role){
						for(let i in this.menuList[x].backMenu){
							if(this.menuList[x].backMenu[i].child.length) {
								for(let j in this.menuList[x].backMenu[i].child) {
									if(this.menuList[x].backMenu[i].child[j].tableName=='hasTranslate'){
										return true
									}
								}
							}
						}
					}
				}
				return false
			},
			
			preHttp(str) {
			    return str && str.substr(0,4)=='http';
			},
			async getRecommendList(){
				let params = {
					page: 1,
					limit: 4,
				}
				let res;
				res = await this.$api.recommend('daikuanfuwu', params);
				this.recommendList = res.data.list
				this.recommendTable = 'daikuanfuwu'
				this.recommendTitle = 'daikuanxiangmu'
				this.recommendPicture = 'daikuantupian'
				this.$forceUpdate()
			},
			recommendDetail(id) {
				uni.navigateTo({
					url: `../${this.recommendTable}/detail?id=${id}`,
					fail: function() {
						uni.switchTab({
							url: `../${this.recommendTable}/detail?id=${id}`
						});
					}
				});
			},
			passwordShow() {
				this.passwordForm = {
					mima: '',
					newmima: '',
					newmima1: '',
				}
				this.$forceUpdate()
				this.$refs.passwordPopup.open()
			},
			async updatePassword() {
				if (this.passwordForm.mima == ''){
					this.$utils.msg('原密码不能为空')
					return false
				}
				if (this.passwordForm.newmima == ''){
					this.$utils.msg('新密码不能为空')
					return false
				}
				if (this.passwordForm.newmima1 == ''){
					this.$utils.msg('确认密码不能为空')
					return false
				}
				let password = ''
				if (this.user.mima) {
					password = this.user.mima;
				} else if (this.user.password) {
					password = this.user.password;
				}
				if (this.tableName == 'qiye') {
				}
				let newpassword = this.passwordForm.mima
				let res = await this.$api.encrypt('md5',this.passwordForm.mima)
				newpassword = res.data
				if(password != newpassword){
					this.$utils.msg('原密码不正确')
					return false
				}
				if (this.passwordForm.newmima != this.passwordForm.newmima1){
					this.$utils.msg('两次密码不一致')
					return false
				}
				if (this.passwordForm.mima == this.passwordForm.newmima){
					this.$utils.msg('新密码与原密码相同！')
					return false
				}
				this.user.password = this.passwordForm.newmima
				this.user.mima = this.passwordForm.newmima
				await this.$api.update(this.tableName,this.user)
				this.$utils.msg('修改密码成功,下次登录系统生效')
				this.$refs.passwordPopup.close()
				this.getSession()
			},
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		height: calc(100vh - 94px);
		box-sizing: border-box;
	}
	.passwordForm {
		width: 100%;
		padding: 10px 20px 60px;
		background: #fff;
	
		.passwordInput {
			background: #eee;
			margin: 0 0 10px;
			padding: 0 10px;
	
			input {
				height: 36px;
				line-height: 36px;
				font-size: 14px;
			}
		}
	
		.passwordBtnView {
			width: 100%;
			display: flex;
			align-items: center;
			justify-content: center;
			padding: 10px 0;
	
			.passwordBtn {
				padding: 0 20px;
				width: auto;
				height: 20px;
				line-height: 20px;
				font-size: 14px;
				color: #fff;
				background: #007aff;
				border: none;
				border-radius: 5px;
	
			}
		}
	}
	.me-menu-view {
		padding: 48rpx 24rpx 24rpx;
		align-content: flex-start;
		background: url(http://codegen.caihongy.cn/20241112/02151c8c00094ff3acfeee72a96e907a.jpg) no-repeat center top / 100% 100%;
		display: flex;
		width: 100%;
		align-items: flex-start;
		flex-wrap: wrap;
		height: auto;
		.me-menu-item {
			padding: 0 0 0px;
			margin: 0 0 20rpx;
			flex-direction: column;
			background: none;
			display: flex;
			width: calc(33.33% - 0px);
			border-color: #f3f5f9;
			border-width: 0 0 0px;
			align-items: center;
			position: relative;
			border-style: solid;
			height: auto;
			.me-menu-icon {
				color: rgba(0, 186, 189, 1);
				font-size: 80rpx;
				line-height: 1;
			}
			.text {
				padding: 0 20rpx;
				color: #333;
				width: 100%;
				font-size: 28rpx;
				line-height: 60rpx;
				text-align: center;
			}
			.icon {
				color: #c5c5c5;
				top: 35%;
				font-weight: 600;
				display: none;
				width: 28rpx;
				font-size: 28rpx;
				line-height: 28rpx;
				position: absolute;
				right: 10rpx;
			}
		}
	}
</style>
