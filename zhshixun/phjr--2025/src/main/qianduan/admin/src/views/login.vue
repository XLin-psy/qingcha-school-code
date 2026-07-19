<template>
	<div>
		<div class="login-container">
			<el-form class="login_form animate__animated animate__">
				<div class="login_form2">
					<div class="title-container">普惠金融管理系统登录</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							账号：
						</div>
						<input placeholder="请输入账号：" name="username" type="text" v-model="rulesForm.username">
					</div>
					<div v-if="loginType==1" class="list-item">
						<div class="lable">
							密码：
						</div>
						<div class="password-box">
							<input placeholder="请输入密码：" name="password" :type="showPassword?'text':'password'" v-model="rulesForm.password">
							<span class="icon iconfont" :class="showPassword?'icon-liulan13':'icon-liulan17'" @click="showPassword=!showPassword"></span>
						</div>
					</div>

					<div class="list-item select" v-if="roles.length>1&&loginType<=2">
						<div class="lable">
							角色：
						</div>
						<el-select v-model="rulesForm.role" placeholder="请选择角色：">
							<el-option v-if="loginType==1||(loginType==2&&item.role!='users')" v-for="item in roles" :key="item.roleName" :label="item.roleName" :value="item.roleName" />
						</el-select>
					</div>

		
					<div class="login-btn">
						<div class="login-btn1">
							<el-button v-if="loginType==1||loginType==3||loginType==4" type="primary" @click="login()" class="loginInBt">登录</el-button>
							<el-button v-if="loginType==2" type="primary" @click="imgAddClick" class="loginInBt">人脸识别登录</el-button>
						</div>
						<div class="login-btn2">
							<el-button type="primary" @click="register('yinxingguanliyuan')" class="register">
								注册银行管理员							</el-button>
						</div>
						<div class="login-btn3">
							<el-button v-if="loginType==1" @click="changeFaceLogin" type="primary" class="forget">人脸识别登录</el-button>
							<el-button v-if="loginType==2||loginType==3||loginType==4" @click="changePasswordLogin" type="primary" class="forget">账号密码登录</el-button>
						</div>
					</div>
				</div>
			</el-form>
		</div>
		<imgAdd ref="imgAdd" @imgChange="imgChange"></imgAdd>
	</div>
</template>
<script>
	import 'animate.css'
	import imgAdd from "@/components/common/img";
	import menu from "@/utils/menu";
	import {
		Loading
	} from 'element-ui'
	export default {
		data() {
		return {
			verifyCheck2: false,
			flag: false,
			baseUrl:this.$base.url,
			loginType: 1,
			rulesForm: {
				username: "",
				password: "",
				role: "",
			},
			menus: [],
			roles: [],
			tableName: "",
			showPassword: false,
		};
		},
		mounted() {
			this.getMenu();

		},
		created() {
	},
		destroyed() {
		},
		components: {
			imgAdd
		},
		methods: {
			getMenu() {
				let params = {
					page: 1,
					limit: 1,
					sort: 'id',
				}

				this.$http({
					url: "menu/list",
					method: "get",
					params: params
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.menus = JSON.parse(data.data.list[0].menujson);
						for (let i = 0; i < this.menus.length; i++) {
							if (this.menus[i].hasBackLogin=='是') {
								this.roles.push(this.menus[i])
							}
						}
						this.$storage.set("menus", this.menus);
					}
				})
			},

			imgAddClick() {
				if (this.roles.length > 1) {
					if (!this.rulesForm.role) {
						this.$message.error("请选择角色");
						return;
					}

					let menus = this.menus;
					for (let i = 0; i < menus.length; i++) {
						if (menus[i].roleName == this.rulesForm.role) {
							this.tableName = menus[i].tableName;
						}
					}
				} else {
					this.tableName = this.roles[0].tableName;
					this.rulesForm.role = this.roles[0].roleName;
				}
				this.$refs.imgAdd.onTake()
			},
			imgChange(e) {
				this.faceLogin(e)
			},
			//注册
			register(tableName){
				this.$storage.set("loginTable", tableName);
				this.$router.push({path:'/register',query:{pageFlag:'register'}})
			},
			// 登陆
			login() {
				if(this.loginType==1) {

					if (!this.rulesForm.username) {
						this.$message.error("请输入用户名");
						return;
					}
					if (!this.rulesForm.password) {
						this.$message.error("请输入密码");
						return;
					}
					if(this.roles.length>1) {
						if (!this.rulesForm.role) {
							this.$message.error("请选择角色");
							return;
						}
					
						for (let i = 0; i < this.roles.length; i++) {
							if (this.roles[i].roleName == this.rulesForm.role) {
								this.tableName = this.roles[i].tableName;
							}
						}
					} else {
						this.tableName = this.roles[0].tableName;
						this.rulesForm.role = this.roles[0].roleName;
					}
				}
		
				this.loginPost()
			},
			loginPost() {
				this.$http({
					url: `${this.tableName}/login?username=${this.rulesForm.username}&password=${this.rulesForm.password}`,
					method: "post"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.$storage.set("Token", data.token);
						this.$storage.set("role", this.rulesForm.role);
						this.$storage.set("sessionTable", this.tableName);
						this.$storage.set("adminName", this.rulesForm.username);
						this.$nextTick(()=>{
							this.$http({
								url: this.tableName + '/session',
								method: "get"
							}).then(({
								data
							}) => {
								if (data && data.code === 0) {
									if(this.tableName == 'qiye') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'yinxingguanliyuan') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'fengkongguanliyuan') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'users') {
										this.$storage.set('headportrait',data.data.image)
									}
									this.$storage.set('userForm',JSON.stringify(data.data))
									this.$storage.set('userid',data.data.id);
								} else {
									let message = this.$message
									message.error(data.msg);
								}
								this.$router.replace({ path: "/" });
							});
						})
					}
					else {
						this.$message.error(data.msg);
					}
				});
			},
			changePasswordLogin() {
				this.loginType = 1
				this.ruleForm.role = ''
			},
			changeFaceLogin() {
				this.loginType = 2
			},
			faceLogin(e) {
				let loading = null;
				loading = Loading.service({
					target: this.$refs['roleMenuBox'],
					fullscreen: false,
					text: '人脸识别中，请稍等...'
				})
				this.$http({
					url: `${this.tableName}/faceLogin?face=${e}`,
					method: "post"
				}).then(({data}) => {
					if(loading) loading.close()
					if(data && data.code === 0) {

						this.$storage.set("Token", data.token);
						this.$storage.set("role", this.rulesForm.role);
						this.$storage.set("sessionTable", this.tableName);
						this.$storage.set("adminName", data.username);
						this.$nextTick(()=>{
							this.$http({
								url: this.tableName + '/session',
								method: "get"
							}).then(({
								data
							}) => {
								if (data && data.code === 0) {
									if(this.tableName == 'qiye') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'yinxingguanliyuan') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'fengkongguanliyuan') {
										this.$storage.set('headportrait',data.data.touxiang)
									}
									if(this.tableName == 'users') {
										this.$storage.set('headportrait',data.data.image)
									}
									this.$storage.set('userForm',JSON.stringify(data.data))
									this.$storage.set('userid',data.data.id);
								} else {
									let message = this.$message
									message.error(data.msg);
								}
								this.$router.replace({ path: "/" });
							});
						})
					}
					else {
						if (loading) loading.close()
						this.$message.error(data.msg);
					}
				});
			},
		}
	}
</script>

<style lang="scss" scoped>
.login-container {
	min-height: 100vh;
	position: relative;
	background-color: #f5f7fa;
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;

	.login_form {
		border-radius: 10px;
		padding: 40px 0px 20px;
		margin: 0 auto;
		z-index: 1;
		background: none;
		display: flex;
		width: 680px;
		flex-wrap: wrap;
		height: auto;
		.login_form2 {
			border-radius: 30px;
			box-shadow: inset -20px -20px 5px 0px #A1B6F3, 60px 60px 60px 0px rgba(62,113,228,0.5);
			padding: 10px 15%;
			backdrop-filter: blur(0px);
			margin: 20px auto;
			background: linear-gradient( 133deg, #F1F4FB 0%, #EBEFFA 100%);
			width: 100%;
		}
		.title-container {
			margin: 10px 0 20px -30%;
			text-shadow: none;
			color: #5893FA;
			font-weight: 600;
			width: 160%;
			font-size: 20px;
			line-height: 44px;
			text-align: center;
		}
		.list-item {
			border-radius: 30px;
			padding: 0 20px;
			box-shadow: inset 0px -4px 4px 0px #8aa3ed;
			margin: 0 auto 25px;
			background: #fff;
			display: flex;
			width: 100%;
			align-items: center;
			.lable {
				color: #333;
				width: 100px;
				font-size: 16px;
				border-color: #d1d1d1;
				border-width: 0 0 0px;
				line-height: 44px;
				border-style: solid;
				text-align: right;
				height: 44px;
			}
			input {
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 16px;
				border-color: #d1d1d1;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			input:focus {
				border-radius: 0px;
				padding: 0 10px;
				color: #4c7bf5;
				flex: 1;
				background: none;
				width: 100%;
				font-size: 16px;
				border-color: #4c7bf5;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			.password-box {
				flex: 1;
				display: flex;
				width: 100%;
				position: relative;
				align-items: center;
				input {
					border-radius: 0px;
					padding: 0 10px;
					color: #333;
					background: none;
					flex: 1;
					width: 100%;
					font-size: 16px;
					border-color: #d1d1d1;
					border-width: 0 0 0px;
					border-style: solid;
					height: 44px;
				}
				input:focus {
					border-radius: 0px;
					padding: 0 10px;
					color: #4c7bf5;
					flex: 1;
					background: none;
					width: 100%;
					font-size: 16px;
					border-color: #4c7bf5;
					border-width: 0 0 0px;
					border-style: solid;
					height: 44px;
				}
				.iconfont {
					cursor: pointer;
					z-index: 1;
					color: #000;
					top: 0;
					font-size: 16px;
					line-height: 44px;
					position: absolute;
					right: 5px;
				}
			}
			input::placeholder {
				color: #999;
				font-size: 16px;
			}
			/deep/ .el-select {
				flex: 1;
				width: 100%;
			}
			/deep/ .el-select .el-input__inner {
				border-radius: 0px;
				padding: 0 10px;
				color: #999;
				background: none;
				width: 100%;
				font-size: 16px;
				border-color: #d1d1d1;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			/deep/ .el-select .is-focus .el-input__inner {
				border-radius: 0px;
				padding: 0 10px;
				color: #4c7bf5;
				background: none;
				width: 100%;
				font-size: 16px;
				border-color: #4c7bf5;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			/deep/ .el-select .el-input__inner::placeholder{
				color: #999;
				font-size: 16px;
			}
		}
		.login-btn {
			margin: 20px auto;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			flex-wrap: wrap;
			.login-btn1 {
				width: 100%;
				order: 2;
			}
			.login-btn2 {
				width: 100%;
				text-align: center;
				order: 1;
			}
			.login-btn3 {
				margin: 0 auto;
				width: 100%;
				text-align: center;
				order: 3;
			}
			.loginInBt {
				border: 0;
				cursor: pointer;
				border-radius: 8px;
				padding: 0 24px;
				box-shadow: inset 0px -4px 4px 0px #8aa3ed;
				margin: 10px auto;
				outline: none;
				color: #fff;
				background: #497afa;
				width: 100%;
				font-size: 22px;
				height: 50px;
			}
			.loginInBt:hover {
				opacity: 0.8;
			}
			.register {
				border: 0px solid #333;
				cursor: pointer;
				border-radius: 20px;
				padding: 0 10px;
				margin: 0;
				outline: none;
				color: #497afa;
				background: none;
				width: auto;
				font-size: 16px;
				height: 44px;
			}
			.register:hover {
				opacity: 0.8;
			}
			.forget {
				border: 0;
				cursor: pointer;
				border-radius: 20px;
				padding: 0 10px;
				margin: 0;
				outline: none;
				color: #497afa;
				background: none;
				width: auto;
				font-size: 15px;
				height: 44px;
			}
			.forget:hover {
				opacity: 0.8;
			}
		}
	}
}

</style>
