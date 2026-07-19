<template>
	<div class="center-preview">
		<div class="center-title">{{ title }}</div>
		<div class="center-info">
			<div class="center-info-title">个人信息</div>

			<div class="img-box" v-if="userTableName=='qiye'">
				<img :src="sessionForm.shenfenzhengzhao?baseUrl + sessionForm.shenfenzhengzhao:require('@/assets/avator.png')">
			</div>
			<div class="img-box" v-if="userTableName=='yinxingguanliyuan'">
				<img :src="sessionForm.touxiang?baseUrl + sessionForm.touxiang:require('@/assets/avator.png')">
			</div>
			<div class="img-box" v-if="userTableName=='users'">
				<img :src="sessionForm.image?baseUrl + sessionForm.image:require('@/assets/avator.png')">
			</div>
			<div class="img-box" v-if="userTableName=='fengkongguanliyuan'">
				<img :src="sessionForm.touxiang?baseUrl + sessionForm.touxiang:require('@/assets/avator.png')">
			</div>
			<div class="info-item1" v-if="userTableName=='qiye'">
				<span class="icon iconfont icon-geren14"></span>
				<div class="label">企业编号：</div>
				<div class="text">{{sessionForm.qiyebianhao}}</div>
			</div>
			<div class="info-item2" v-if="userTableName=='qiye'">
				<span class="icon iconfont icon-fenxiang"></span>
				<div class="label">企业名称：</div>
				<div class="text">{{sessionForm.qiyemingcheng}}</div>
			</div>
			<div class="info-item3" v-if="userTableName=='qiye'">
				<span class="icon iconfont icon-shijian16"></span>
				<div class="label">企业地址：</div>
				<div class="text">{{sessionForm.qiyedizhi}}</div>
			</div>
			<div class="info-item4" v-if="userTableName=='qiye'">
				<span class="icon iconfont icon-qianshuxieyi"></span>
				<div class="label">法人姓名：</div>
				<div class="text">{{sessionForm.farenxingming}}</div>
			</div>
			<div class="info-item5" v-if="userTableName=='qiye'">
				<span class="icon iconfont icon-touxiang05"></span>
				<div class="label">联系方式：</div>
				<div class="text">{{sessionForm.lianxifangshi}}</div>
			</div>
			<div class="info-item6" v-if="userTableName=='qiye'">
				<span class="icon iconfont icon-shijian21"></span>
				<div class="label">身份证号：</div>
				<div class="text">{{sessionForm.shenfenzhenghao}}</div>
			</div>
		
		</div>
	
		<div class="center-box">
			<div class="center-tab-view">
				<div class="center-tab" :class="activeName=='个人中心'?'is-active':''" @click="handleClick('个人中心')">个人中心</div>
				<div class="center-tab" :class="activeName=='修改密码'?'is-active':''" @click="handleClick('修改密码')">修改密码</div>
				<div class="center-tab" v-if="hasBack(item.menu,item.child[0].tableName)" v-for="(item,index) in menuList" :key="index" @mouseenter="centerTabEnter(item.child[0].tableName)" @mouseleave="centerTabEnter('')" @click="menuClick(item.child[0],item.child.length)">
					<template v-if="item.child.length==1">
						{{item.child[0].menu}}
					</template>
					<template v-else>
						{{item.menu}}
						<transition name="el-fade-in-linear">
							<div class="center-second-tab-view" v-if="showActive=='show' + item.child[0].tableName">
								<div class="center-second-tab" v-for="(items,indexs) in item.child" :key="indexs" @click="menuClick(items)">
									{{items.menu}}
								</div>
							</div>
						</transition>
					</template>
				</div>


			</div>
			<div class="center-content-box">
				<div class="center-content-view" v-show="activeName=='个人中心'">
					<el-form class="center-preview-pv" ref="sessionForm" :model="sessionForm" :rules="rules" label-width="180px">
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="企业编号" prop="qiyebianhao">
							<el-input v-model="sessionForm.qiyebianhao" placeholder="企业编号" :disabled="ro.qiyebianhao"></el-input>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="企业名称" prop="qiyemingcheng">
							<el-input v-model="sessionForm.qiyemingcheng" placeholder="企业名称" :disabled="ro.qiyemingcheng"></el-input>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="企业地址" prop="qiyedizhi">
							<el-input v-model="sessionForm.qiyedizhi" placeholder="企业地址" :disabled="ro.qiyedizhi"></el-input>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="法人姓名" prop="farenxingming">
							<el-input v-model="sessionForm.farenxingming" placeholder="法人姓名" :disabled="ro.farenxingming"></el-input>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="联系方式" prop="lianxifangshi">
							<el-input v-model="sessionForm.lianxifangshi" placeholder="联系方式" :disabled="ro.lianxifangshi"></el-input>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="身份证号" prop="shenfenzhenghao">
							<el-input v-model="sessionForm.shenfenzhenghao" placeholder="身份证号" :disabled="ro.shenfenzhenghao"></el-input>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="身份证照" prop="shenfenzhengzhao">
							<file-upload
								tip="点击上传身份证照"
								action="file/upload"
								:limit="1"
								:multiple="true"
								:fileUrls="sessionForm.shenfenzhengzhao?sessionForm.shenfenzhengzhao:''"
								@change="qiyeshenfenzhengzhaoHandleAvatarSuccess"
								></file-upload>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="营业执照" prop="yingyezhizhao">
							<file-upload
								tip="点击上传营业执照"
								action="file/upload"
								:limit="1"
								:type="3"
								:multiple="true"
								:fileUrls="sessionForm.yingyezhizhao?sessionForm.yingyezhizhao:''"
								@change="qiyeyingyezhizhaoHandleAvatarSuccess"
								></file-upload>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="贷款积分" prop="daikuanjifen">
							<el-input v-model="sessionForm.daikuanjifen" placeholder="贷款积分" :disabled="ro.daikuanjifen"></el-input>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="账户等级" prop="zhanghudengji">
							<el-select filterable v-model="sessionForm.zhanghudengji" placeholder="请选择账户等级" :disabled="ro.zhanghudengji">
								<el-option v-for="(item, index) in dynamicProp.zhanghudengji" :key="index" :label="item" :value="item"></el-option>
							</el-select>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="平台信用" prop="pingtaixinyong">
							<el-select filterable v-model="sessionForm.pingtaixinyong" placeholder="请选择平台信用" :disabled="ro.pingtaixinyong">
								<el-option v-for="(item, index) in dynamicProp.pingtaixinyong" :key="index" :label="item" :value="item"></el-option>
							</el-select>
						</el-form-item>
						<el-form-item class="center-item" v-if="userTableName=='qiye'" label="头像" prop="touxiang">
							<file-upload
								tip="点击上传头像"
								action="file/upload"
								:limit="1"
								:multiple="true"
								:fileUrls="sessionForm.touxiang?sessionForm.touxiang:''"
								@change="qiyetouxiangHandleAvatarSuccess"
								></file-upload>
						</el-form-item>
						<el-form-item class="center-btn-item">
							<div class="updateBtn" type="primary" @click="onSubmit('sessionForm')">
								<span class="icon iconfont icon-kaitongfuwu"></span>
								<span class="text">更新信息</span>
							</div>
							<div class="closeBtn" type="danger" @click="logout">
								<span class="icon iconfont icon-shanchu10"></span>
								<span class="text">退出登录</span>
							</div>
						</el-form-item>
					</el-form>
				</div>
				<div class="center-content-view" v-show="activeName=='修改密码'">
					<el-form v-if="psdType==1" class="center-preview-pv" ref="passwordForm" :model="passwordForm" :rules="passwordRules" label-width="180px">
						<el-form-item class="center-item" label="原密码" prop="password">
							<el-input type="password" v-model="passwordForm.password" placeholder="原密码"></el-input>
						</el-form-item>
						<el-form-item class="center-item" label="新密码" prop="newpassword">
							<el-input type="password" v-model="passwordForm.newpassword" placeholder="新密码"></el-input>
						</el-form-item>
						<el-form-item class="center-item" label="确认密码" prop="repassword">
							<el-input type="password" v-model="passwordForm.repassword" placeholder="确认密码"></el-input>
						</el-form-item>
						<el-form-item class="center-btn-item">
							<div class="updateBtn" type="primary" @click="updatePassword">
								<span class="icon iconfont icon-kaitongfuwu"></span>
								<span class="text">修改密码</span>
							</div>
						</el-form-item>
					</el-form>
				</div>
			</div>
		</div>
	</div>
</template>

<script>
	import config from '@/config/config';
	import menu from '@/config/menu';
	import Vue from 'vue';
	export default {
		//数据集合
		data() {
			return {
				title: '个人中心',
				showActive: '',
				activeName: '个人中心',
				baseUrl: config.baseUrl,
				sessionForm: {},
				ro: {},
				passwordForm: {},
				psdType: '1',
				passwordRules: {
					password: [
						{
							required: true,
							message: "密码不能为空",
							trigger: "blur"
						}
					],
					newpassword: [
						{
							required: true,
							message: "新密码不能为空",
							trigger: "blur"
						}
					],
					repassword: [
						{
							required: true,
							message: "确认密码不能为空",
							trigger: "blur"
						}
					]
				},
				rules: {},
				menuList: [],
				disabled: false,
				uploadUrl: config.baseUrl + 'file/upload',
				imageUrl: '',
				headers: {Token: localStorage.getItem('frontToken')},
				userTableName: localStorage.getItem('UserTableName'),
				dynamicProp: {},
			}
		},
		async created() {
			let menus = menu.list()
			for(let x in menus){
				if(menus[x].tableName == this.userTableName){
					for(let i in menus[x].backMenu){
						if(menus[x].backMenu[i].child&&menus[x].backMenu[i].child.length&&menus[x].backMenu[i].child[0].tableName.indexOf('exam')!=-1){
							menus[x].backMenu.splice(i,1)
						}
					}
					this.menuList = menus[x].backMenu
				}
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'qiyebianhao', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'mima', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'qiyemingcheng', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'qiyedizhi', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'farenxingming', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'lianxifangshi', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'shenfenzhenghao', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'shenfenzhengzhao', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'yingyezhizhao', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'daikuanjifen', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'zhanghudengji', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'pingtaixinyong', null);
			}
			if ('qiye' == this.userTableName) {
				this.$set(this.sessionForm, 'touxiang', null);
			}

			if ('qiye' == this.userTableName) {
				if (this.rules['qiyebianhao']){
					this.rules['qiyebianhao'].push({ required: true, message: '请输入企业编号', trigger: 'blur' })
				}else if(!this.rules['qiyebianhao']) {
					this.$set(this.rules, 'qiyebianhao', [{ required: true, message: '请输入企业编号', trigger: 'blur' }]);
				}
				if (this.rules['mima']){
					this.rules['mima'].push({ required: true, message: '请输入密码', trigger: 'blur' })
				}else if(!this.rules['mima']) {
					this.$set(this.rules, 'mima', [{ required: true, message: '请输入密码', trigger: 'blur' }]);
				}
				if (this.rules['qiyemingcheng']){
					this.rules['qiyemingcheng'].push({ required: true, message: '请输入企业名称', trigger: 'blur' })
				}else if(!this.rules['qiyemingcheng']) {
					this.$set(this.rules, 'qiyemingcheng', [{ required: true, message: '请输入企业名称', trigger: 'blur' }]);
				}
				if (this.rules['qiyedizhi']){
					this.rules['qiyedizhi'].push({ required: true, message: '请输入企业地址', trigger: 'blur' })
				}else if(!this.rules['qiyedizhi']) {
					this.$set(this.rules, 'qiyedizhi', [{ required: true, message: '请输入企业地址', trigger: 'blur' }]);
				}
				if (this.rules['farenxingming']){
					this.rules['farenxingming'].push({ required: true, message: '请输入法人姓名', trigger: 'blur' })
				}else if(!this.rules['farenxingming']) {
					this.$set(this.rules, 'farenxingming', [{ required: true, message: '请输入法人姓名', trigger: 'blur' }]);
				}
				this.$set(this.rules, 'lianxifangshi', [{ required: false, validator: this.$validate.isMobile, trigger: 'blur' }]);
				if (this.rules['lianxifangshi']){
					this.rules['lianxifangshi'].push({ required: true, message: '请输入联系方式', trigger: 'blur' })
				}else if(!this.rules['lianxifangshi']) {
					this.$set(this.rules, 'lianxifangshi', [{ required: true, message: '请输入联系方式', trigger: 'blur' }]);
				}
				this.$set(this.rules, 'shenfenzhenghao', [{ required: false, validator: this.$validate.isIdCard, trigger: 'blur' }]);
				if (this.rules['yingyezhizhao']){
					this.rules['yingyezhizhao'].push({ required: true, message: '请输入营业执照', trigger: 'blur' })
				}else if(!this.rules['yingyezhizhao']) {
					this.$set(this.rules, 'yingyezhizhao', [{ required: true, message: '请输入营业执照', trigger: 'blur' }]);
				}
				this.$set(this.rules, 'daikuanjifen', [{ required: false, validator: this.$validate.isIntNumer, trigger: 'blur' }]);
				this.ro = {
					qiyebianhao: true,
					mima: false,
					qiyemingcheng: false,
					qiyedizhi: false,
					farenxingming: false,
					lianxifangshi: false,
					shenfenzhenghao: false,
					shenfenzhengzhao: false,
					yingyezhizhao: false,
					daikuanjifen: false,
					zhanghudengji: true,
					pingtaixinyong: true,
					touxiang: false,
				}
			}

			this.init();
			await this.$http.get(`${localStorage.getItem('UserTableName')}/session`, {emulateJSON: true}).then(async res => {
				if (res.data.code == 0) {
					this.sessionForm = res.data.data
				}
			});
		},
		//方法集合
		methods: {
			init() {
				if ('qiye' == this.userTableName) {
					this.dynamicProp.zhanghudengji = '1级,2级,3级,4级,5级,6级,7级,8级,9级,10级'.split(',');
					this.dynamicProp.pingtaixinyong = '☆☆☆☆☆,☆☆☆☆,☆☆☆,☆☆,☆'.split(',');
				}
			},
			setSession(){
				localStorage.setItem('sessionForm',JSON.stringify(this.sessionForm))
			},
			onSubmit(formName) {
				if(`qiye` == this.userTableName && this.sessionForm.shenfenzhengzhao!=null){
					this.sessionForm.shenfenzhengzhao = this.sessionForm.shenfenzhengzhao.replace(new RegExp(this.$config.baseUrl,"g"),"");
				}
				if(`qiye` == this.userTableName && this.sessionForm.yingyezhizhao!=null){
					this.sessionForm.yingyezhizhao = this.sessionForm.yingyezhizhao.replace(new RegExp(this.$config.baseUrl,"g"),"");
				}
				if(`qiye` == this.userTableName && this.sessionForm.touxiang!=null){
					this.sessionForm.touxiang = this.sessionForm.touxiang.replace(new RegExp(this.$config.baseUrl,"g"),"");
				}
				this.$refs[formName].validate((valid) => {
					if (valid) {
						this.$http.post(this.userTableName + '/update', this.sessionForm).then(res => {
							if (res.data.code == 0) {
								this.setSession()
								this.$message({
									message: '更新成功',
									type: 'success',
									duration: 1500
								});
							}
						});
					} else {
						return false;
					}
				});
			},
			qiyeshenfenzhengzhaoHandleAvatarSuccess(fileUrls) {
				this.sessionForm.shenfenzhengzhao = fileUrls;
			},
			qiyeyingyezhizhaoHandleAvatarSuccess(fileUrls) {
				this.sessionForm.yingyezhizhao = fileUrls;
			},
			qiyetouxiangHandleAvatarSuccess(fileUrls) {
				this.sessionForm.touxiang = fileUrls;
			},
			handleClick(name) {
				switch(name) {
					case '个人中心':
						this.activeName = name
						this.$router.push('/index/center');
						break;
					case '修改密码':
						this.activeName = name
						this.passwordForm = {
							password: '',
							newpassword: '',
							repassword: '',
						}
						this.psdType = '1'
						this.$forceUpdate()
						break;
					case '我的点赞':
						localStorage.setItem('storeupType', 21);
						this.$router.push('/index/storeup');
						break;
					case '我的收藏':
						localStorage.setItem('storeupType', 1);
						this.$router.push('/index/storeup');
						break;
					case '我的评论':
						localStorage.setItem('storeupType', 81);
						this.$router.push('/index/storeup');
						break;
				}

				this.title = event.target.outerText;
			},
			async updatePassword(){
				this.$refs["passwordForm"].validate(async valid => {
					if (valid) {
						var password = "";
						if (this.sessionForm.mima) {
							password = this.sessionForm.mima;
						} else if (this.sessionForm.password) {
							password = this.sessionForm.password;
						}
						if (this.userTableName == 'qiye') {
						}
						var nowpassword = ''
						await this.$http.get('encrypt/md5?text=' + this.passwordForm.password,).then(res=>{
							if(res.data&&res.data.code==0){
								nowpassword = res.data.data
							}
						})
						if(nowpassword!=password){
							this.$message.error("原密码错误");
							return;
						}
						if (this.passwordForm.newpassword != this.passwordForm.repassword) {
							this.$message.error("两次密码输入不一致");
							return;
						}
						if (this.passwordForm.newpassword == this.passwordForm.password) {
							this.$message.error("新密码与原密码相同！");
							return;
						}
						this.sessionForm.password = this.passwordForm.newpassword;
						this.sessionForm.mima = this.passwordForm.newpassword;
						this.$http.post(`${this.userTableName}/update`,this.sessionForm).then(({data})=>{
							if (data && data.code === 0) {
								this.$message({
									message: "修改密码成功,下次登录系统生效",
									type: "success",
									duration: 1500,
									onClose: () => {
									}
								});
								this.setSession()
							} else {
								this.$message.error(data.msg);
							}
						});
					}
				})
			},
			logout() {
				localStorage.clear();
				Vue.http.headers.common['Token'] = "";
				this.$router.push('/index/home');
				this.activeIndex = '0'
				localStorage.setItem('keyPath', this.activeIndex)
				this.$forceUpdate()
				this.$message({
					message: '登出成功',
					type: 'success',
					duration: 1500,
				});
			},
			hasBack(name,tablename){
				if(name.indexOf('章节')!=-1&&tablename.substring(0,7)=='chapter') {
					return false
				}
				return true
			},
			menuClick(row,length=1) {
				if(length==1) {
					if(row.tableName=='storeup') {
						localStorage.setItem('storeupType', row.menuJump);
						this.$router.push('/index/storeup');
						return false
					}
					this.$router.push(`/index/${row.tableName}?centerType=1`);
				}
			},
			centerTabEnter(name){
				this.showActive = name?('show' + name):''
			},
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.center-preview {
		padding: 0 calc((100% - 1200px)/2) 30px;
		margin: 0px auto;
		background: #fff;
		display: flex;
		width: 100%;
		justify-content: flex-start;
		align-items: flex-start;
		position: relative;
		flex-wrap: wrap;
		.center-title {
			padding: 10px;
			margin: 20px auto;
			color: #157ED2;
			font-weight: 600;
			width: 100%;
			font-size: 22px;
			border-color: #157ED250;
			border-width: 1px;
			border-style: solid;
			text-align: center;
			height: auto;
		}
		.center-info {
			border-radius: 0px;
			padding: 0 10px;
			box-shadow: none;
			margin: 10px 50px 0 0;
			color: #555;
			background: #ffffff;
			width: 300px;
			font-size: 14px;
			float: left;
			height: auto;
			.center-info-title {
				color: #fff;
				background: #157ED2;
				font-weight: 500;
				width: 100%;
				font-size: 16px;
				border-color: #efefef;
				border-width: 0 0 0px;
				line-height: 60px;
				border-style: solid;
				text-align: center;
				height: 60px;
			}
			.img-box {
				width: 100%;
				font-size: 0;
				border-color: #efefef;
				border-width: 0 0 1px 0;
				border-style: solid;
				height: auto;
				img {
					border-radius: 100%;
					margin: 10px auto;
					object-fit: cover;
					display: block;
					width: 80px;
					border-color: #efefef;
					border-width: 0 0 1px 0;
					border-style: solid;
					height: 80px;
				}
			}
			.info-item1 {
				padding: 0 0px;
				display: inline-block;
				width: 100%;
				border-color: #efefef;
				border-width: 0 0 1px 0;
				line-height: 40px;
				border-style: solid;
				height: auto;
				.icon {
					padding: 0 5px;
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.label {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.text {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
			}
			.info-item2 {
				padding: 0 0px;
				display: inline-block;
				width: 100%;
				border-color: #efefef;
				border-width: 0 0 1px 0;
				line-height: 40px;
				border-style: solid;
				height: auto;
				.icon {
					padding: 0 5px;
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.label {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.text {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
			}
			.info-item3 {
				padding: 0 0px;
				display: inline-block;
				width: 100%;
				border-color: #efefef;
				border-width: 0 0 1px 0;
				line-height: 40px;
				border-style: solid;
				height: auto;
				.icon {
					padding: 0 5px;
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.label {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.text {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
			}
			.info-item4 {
				padding: 0 0px;
				display: inline-block;
				width: 100%;
				border-color: #efefef;
				border-width: 0 0 1px 0;
				line-height: 40px;
				border-style: solid;
				height: auto;
				.icon {
					padding: 0 5px;
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.label {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.text {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
			}
			.info-item5 {
				padding: 0 0px;
				display: inline-block;
				width: 100%;
				border-color: #efefef;
				border-width: 0 0 1px 0;
				line-height: 40px;
				border-style: solid;
				height: auto;
				.icon {
					padding: 0 5px;
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.label {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.text {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
			}
			.info-item6 {
				padding: 0 0px;
				display: inline-block;
				width: 100%;
				border-color: #efefef;
				border-width: 0 0 1px 0;
				line-height: 40px;
				border-style: solid;
				height: auto;
				.icon {
					padding: 0 5px;
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.label {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
				.text {
					color: inherit;
					display: inline-block;
					font-size: inherit;
				}
			}
		}
		.center-box {
			border-radius: 10px;
			padding: 30px 10px 10px;
			margin: 10px 0 0;
			background: #f8f8f8;
			flex: 1;
			width: calc(100% - 350px);
			.center-tab-view {
				padding: 20px 20px;
				background: rgba(255,255,255,1);
				display: block;
				width: 100%;
				min-height: 66px;
				border-color: #e6e6e6;
				border-width: 0px 0 0;
				line-height: 1.5;
				border-style: solid;
				text-align: center;
			}
			.center-tab-view .center-tab {
				border: 0;
				padding: 0 0px;
				margin: 0 10px 0 0;
				color: #333;
				font-weight: 500;
				display: inline-block;
				font-size: 16px;
				line-height: 40px;
				float: left;
				background: none;
				position: relative;
				list-style: none;
				min-width: 100px;
				height: 40px;
				.center-second-tab-view {
					padding: 0 10px;
					z-index: 999;
					background: #fff;
					width: 100%;
					position: relative;
					.center-second-tab {
						color: #666;
						width: 100%;
						font-size: 15px;
						border-color: #eee;
						border-width: 0 0 1px;
						border-style: solid;
					}
					.center-second-tab:hover {
						cursor: pointer;
						color: #009899;
					}
				}
			}
			.center-tab-view .center-tab:hover {
				padding: 0 0px;
				color: #fff;
				background: #157ED2;
				font-weight: 500;
				font-size: 16px;
				line-height: 40px;
				position: relative;
				text-align: center;
				height: 40px;
			}
			.center-tab-view .center-tab.is-active {
				padding: 0 0px;
				margin: 0 10px 0 0;
				color: #fff;
				background: #157ED2;
				font-weight: 500;
				font-size: 16px;
				line-height: 40px;
				position: relative;
				float: left;
				text-align: center;
				min-width: 100px;
				height: 40px;
			}
			.center-content-box {
				padding: 30px 15% 30px 3%;
				overflow: hidden;
				background: #fff;
				width: 100%;
				clear: both;
			}
			.center-content-view {
				width: 100%;
			}
			.center-preview-pv {
				.center-item.el-form-item {
					padding: 0px;
					margin: 0 0 10px;
					background: none;
					/deep/ .el-form-item__label {
						padding: 0 10px 0 0;
						color: #666;
						white-space: nowrap;
						font-weight: 500;
						width: 180px;
						font-size: 16px;
						line-height: 40px;
						text-align: right;
					}
					.el-form-item__content {
						margin-left: 180px;
					}
					.el-input {
						width: 100%;
					}
					.el-input /deep/ .el-input__inner {
						border: 1px solid #ddd;
						border-radius: 4px;
						padding: 0 12px;
						box-shadow: none;
						outline: none;
						color: #333;
						width: 100%;
						font-size: 16px;
						height: 40px;
					}
					.el-input /deep/ .el-input__inner[readonly="readonly"] {
						border: 0px solid #ddd;
						cursor: not-allowed;
						border-radius: 4px;
						padding: 0 12px;
						box-shadow: none;
						outline: none;
						color: rgba(85, 85, 127, 1.0);
						width: 100%;
						font-size: 16px;
						height: 40px;
					}
					.el-select {
						width: 100%;
					}
					.el-select /deep/ .el-input__inner {
						border: 1px solid #ddd;
						border-radius: 4px;
						padding: 0 10px;
						box-shadow: none;
						outline: none;
						color: #333;
						width: 100%;
						font-size: 16px;
						height: 40px;
					}
					.el-select /deep/ .is-disabled .el-input__inner {
						border: 0px solid #ddd;
						cursor: not-allowed;
						border-radius: 4px;
						padding: 0 10px;
						box-shadow: none;
						outline: none;
						color: #333;
						background: #eee;
						width: 100%;
						font-size: 16px;
						height: 40px;
					}
					.el-date-editor {
						width: 100%;
					}
					.el-date-editor /deep/ .el-input__inner {
						border: 1px solid #ddd;
						border-radius: 4px;
						padding: 0 10px 0 30px;
						box-shadow: none;
						outline: none;
						color: #333;
						width: 100%;
						font-size: 16px;
						height: 40px;
					}
					.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
						border: 0;
						cursor: not-allowed;
						border-radius: 4px;
						padding: 0 10px 0 30px;
						box-shadow: none;
						outline: none;
						color: #333;
						background: #eee;
						width: 100%;
						font-size: 16px;
						height: 40px;
					}
					/deep/ .el-upload--picture-card {
						background: transparent;
						border: 0;
						border-radius: 0;
						width: auto;
						height: auto;
						line-height: initial;
						vertical-align: middle;
					}
					/deep/ .upload .upload-img {
						border: 1px solid #ddd;
						cursor: pointer;
						border-radius: 6px;
						color: #999;
						width: 80px;
						font-size: 26px;
						line-height: 80px;
						text-align: center;
						height: 80px;
					}
					/deep/ .el-upload-list .el-upload-list__item {
						border: 1px solid #ddd;
						cursor: pointer;
						border-radius: 6px;
						color: #999;
						width: 80px;
						font-size: 26px;
						line-height: 80px;
						text-align: center;
						height: 80px;
						font-size: 14px;
						line-height: 1.8;
					}
					/deep/ .el-upload .el-icon-plus {
						border: 1px solid #ddd;
						cursor: pointer;
						border-radius: 6px;
						color: #999;
						width: 80px;
						font-size: 26px;
						line-height: 80px;
						text-align: center;
						height: 80px;
					}
					/deep/ .el-upload__tip {
						color: #666;
						font-size: 15px;
					}
					/deep/ .el-input__inner::placeholder {
						color: #123;
						font-size: 16px;
					}
					.editor {
						border: 0px solid #ddd;
						border-radius: 4px;
						box-shadow: none;
						outline: none;
						color: #333;
						width: 100%;
						font-size: 14px;
						line-height: 32px;
					}
					.editor /deep/.ql-toolbar {
						background: none;
					}
					.editor /deep/.ql-container {
						background: none;
						min-height: 180px;
					}
					.editor /deep/.ql-container .ql-blank::before {
						color: #999;
					}
				}
				.center-btn-item {
					padding: 0;
					margin: 40px auto 0;
					background: none;
					width: 100%;
					.updateBtn {
						border: 0;
						cursor: pointer;
						border-radius: 0px;
						padding: 0 15px;
						margin: 0 20px 0 0;
						outline: none;
						background: #157ED2;
						display: inline-block;
						width: auto;
						font-size: 16px;
						line-height: 40px;
						height: 40px;
						.icon {
							color: rgba(255, 255, 255, 1);
						}
						.text {
							color: rgba(255, 255, 255, 1);
						}
					}
					.updateBtn:hover {
						opacity: 0.7;
						.icon {
							color: #fff;
						}
						.text {
							color: #fff;
						}
					}
					.closeBtn {
						border: 0;
						cursor: pointer;
						border-radius: 0px;
						padding: 0 15px;
						margin: 0 20px 0 0;
						outline: none;
						background: #157ED250;
						display: inline-block;
						width: auto;
						font-size: 16px;
						line-height: 40px;
						height: 40px;
						.icon {
							color: #666;
						}
						.text {
							color: #333;
						}
					}
					.closeBtn:hover {
						opacity: 0.7;
						.icon {
							color: #333;
						}
						.text {
							color: #666;
						}
					}
				}
				.el-date-editor.el-input {
					width: auto;
				}
			}
		}
	}
</style>
