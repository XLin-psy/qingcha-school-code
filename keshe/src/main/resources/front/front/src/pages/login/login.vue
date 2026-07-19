<template>
	<div>
		<div class="dy-login-div">
			<el-form class="dy-login-el-form" ref="loginForm" :model="loginForm" :rules="rules">
				<div v-if="false" class="dy-login-el-form-div">USER / LOGIN</div>
				<div v-if="true" class="dy-login-el-form-div-2">用户登录</div>
				<el-form-item class="dy-login-el-form-item" prop="loginname">
					<div v-if="true" class="dy-login-el-form-item-div">账号：</div>
					<input class="dy-login-el-form-item-input" v-model="loginForm.loginname" placeholder="请输入账户">
				</el-form-item>
				<el-form-item class="dy-login-el-form-item" prop="loginpw">
					<div v-if="true" class="dy-login-el-form-item-div">密码：</div>
					<input class="dy-login-el-form-item-input" v-model="loginForm.loginpw" placeholder="请输入密码"
						type="password">
				</el-form-item>
				<!-- 注释掉的验证码部分 -->
				<!-- <el-form-item v-show="showcode" class="dy-login-el-form-item">
					<div v-if="true" class="dy-login-el-form-item-div">验证码：</div>
					<input class="dy-login-el-form-item-input" style="width:40%;" maxlength="4" placeholder="请输入验证码"
						name="code" type="text" v-model="loginForm.code" />
					<div class="getCodeBt" @click="getRandCode(4)"
						style="height:44px;line-height:44px;margin-left: 20px;display: inline-block;cursor: pointer;">
						<span v-for="(item, index) in codes" :key="index"
							:style="{ color: item.color, transform: item.rotate, fontSize: item.size }">{{ item.num
							}}</span>
					</div>
				</el-form-item> -->
				<el-form-item class="dy-login-el-form-item" prop="type">
					<div v-if="true" class="dy-login-el-form-item-div">角色：</div>
					<el-radio v-for="item in loginForm.types" v-bind:key="item.typename" v-model="loginForm.type"
						:label="item.type" @change="setRadioVal(item.typename)">{{ item.typename }} </el-radio>
				</el-form-item>
				<el-form-item class="dy-login-el-form-item">
					<el-button class="dy-login-login-button" @click="login">登录</el-button>
					<el-button class="dy-login-reset-button" @click="resetForm('loginForm')">重置</el-button>
				</el-form-item>
				<div class="dy-login-el-form-item">
					<router-link class="dy-login-register-link" :to="{ path: '/usersreg' }">新用户注册</router-link>
				</div>
			</el-form>
		</div>
	</div>
</template>

<script>

export default {
	//数据集合
	data() {
		return {
			baseUrl: this.$config.baseUrl,
			showcode: false,   //关闭验证码显示
			loginForm: {
				loginname: '',
				loginpw: '',
				type: '2',
				typename: '用户',
				// code: '',  //注释掉验证码字段
				types: [{ type: '0', typename: '管理员' }, { type: '2', typename: '用户' }],
			},
			rules: {
				loginname: [
					{ required: true, message: '请输入用户名', trigger: 'blur' }
				],
				loginpw: [
					{ required: true, message: '请输入密码', trigger: 'blur' }
				],
				type: [
					{ required: true, message: '请选择角色', trigger: 'blur' }
				]
			},
			// codes: [{  //注释掉验证码数据
			// 	num: 1,
			// 	color: '#000',
			// 	rotate: '10deg',
			// 	size: '16px'
			// }, {
			// 	num: 2,
			// 	color: '#000',
			// 	rotate: '10deg',
			// 	size: '16px'
			// }, {
			// 	num: 3,
			// 	color: '#000',
			// 	rotate: '10deg',
			// 	size: '16px'
			// }, {
			// 	num: 4,
			// 	color: '#000',
			// 	rotate: '10deg',
			// 	size: '16px'
			// }],
		}
	},
	created() {
		localStorage.clear();
		// this.getRandCode();  //注释掉验证码生成
	},
	mounted() {
	},
	//方法集合
	methods: {
		//登录
		login() {
			this.$refs['loginForm'].validate((valid) => {
				if (valid) {
					// 注释掉验证码验证逻辑
					// if (this.showcode) {
					// 	let code = ''
					// 	for (let i in this.codes) {
					// 		code += this.codes[i].num
					// 	}
					// 	if (!this.loginForm.code) {
					// 		this.$message.error("请输入验证码");
					// 		return;
					// 	}
					// 	if (this.loginForm.code.toLowerCase() != code.toLowerCase()) {
					// 		this.$message.error("验证码输入有误");
					// 		this.getRandCode();
					// 		return;
					// 	}
					// }
					this.$http.post(`login?loginname=${this.loginForm.loginname}&loginpw=${this.loginForm.loginpw}&type=${this.loginForm.type}`).then(res => {
						if (res.data.code === 0) {
							localStorage.setItem('Token', res.data.data.token);
							localStorage.setItem('usersid', res.data.data.usersId);
							localStorage.setItem('usersname', this.loginForm.loginname);
							localStorage.setItem('adminName', this.loginForm.loginname);
							localStorage.setItem('type', this.loginForm.type);
							localStorage.setItem('keyPath', '/index/home');
							localStorage.setItem('typename', this.loginForm.typename);
							this.$router.push('/index/home');
							this.$message({
								message: '登录成功',
								type: 'success',
								duration: 1500,
							});
						} else {
							this.$message.error(res.data.message);
						}
					});
				} else {
					return false;
				}
			});
		},

		setRadioVal(typename) {
			this.loginForm.typename = typename;
		},

		// 注释掉验证码生成方法
		// getRandCode(len = 4) {
		// 	this.randomString(len)
		// },
		// randomString(len = 4) {
		// 	let chars = [
		// 		"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"
		// 	]
		// 	let colors = ["0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"]
		// 	let sizes = ['18']
		// 
		// 	let output = [];
		// 	for (let i = 0; i < len; i++) {
		// 		// 随机验证码
		// 		let key = Math.floor(Math.random() * chars.length)
		// 		this.codes[i].num = chars[key]
		// 		// 随机验证码颜色
		// 		let code = '#'
		// 		for (let j = 0; j < 6; j++) {
		// 			let key = Math.floor(Math.random() * colors.length)
		// 			code += colors[key]
		// 		}
		// 		this.codes[i].color = code
		// 		// 随机验证码方向
		// 		let rotate = Math.floor(Math.random() * 10)
		// 		let plus = Math.floor(Math.random() * 2)
		// 		if (plus == 1) rotate = '-' + rotate
		// 		this.codes[i].rotate = 'rotate(' + rotate + 'deg)'
		// 		// 随机验证码字体大小
		// 		let size = Math.floor(Math.random() * sizes.length)
		// 		this.codes[i].size = sizes[size] + 'px'
		// 	}
		// },
		resetForm(formName) {
			this.$refs[formName].resetFields();
		}
	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped></style>
