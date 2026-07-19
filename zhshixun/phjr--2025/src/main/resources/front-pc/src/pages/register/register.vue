<template>
	<div>

		<div class="container" :style="{'backgroundImage': indexBgUrl?`url(${$config.baseUrl + indexBgUrl})`:''}">
			<el-form class='rgs-form animate__animated animate__' v-if="pageFlag=='register'" ref="registerForm" :model="registerForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">普惠金融管理系统注册</p></div>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="qiyebianhao">
						<div class="label" :class="changeRules('qiyebianhao')?'required':''">企业编号：</div>
						<el-input v-model="registerForm.qiyebianhao" :readonly="ro.qiyebianhao" placeholder="请输入企业编号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="qiyemingcheng">
						<div class="label" :class="changeRules('qiyemingcheng')?'required':''">企业名称：</div>
						<el-input v-model="registerForm.qiyemingcheng" :readonly="ro.qiyemingcheng" placeholder="请输入企业名称" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="qiyedizhi">
						<div class="label" :class="changeRules('qiyedizhi')?'required':''">企业地址：</div>
						<el-input v-model="registerForm.qiyedizhi" :readonly="ro.qiyedizhi" placeholder="请输入企业地址" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="farenxingming">
						<div class="label" :class="changeRules('farenxingming')?'required':''">法人姓名：</div>
						<el-input v-model="registerForm.farenxingming" :readonly="ro.farenxingming" placeholder="请输入法人姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="lianxifangshi">
						<div class="label" :class="changeRules('lianxifangshi')?'required':''">联系方式：</div>
						<el-input v-model="registerForm.lianxifangshi" :readonly="ro.lianxifangshi" placeholder="请输入联系方式" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="yingyezhizhao">
						<div class="label" :class="changeRules('yingyezhizhao')?'required':''">营业执照：</div>
						<file-upload
							tip="点击上传营业执照"
							action="file/upload"
							:limit="1"
							:type="3"
							:multiple="true"
							:fileUrls="registerForm.yingyezhizhao?registerForm.yingyezhizhao:''"
							@change="qiyeyingyezhizhaoUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="qiyetouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="yinxingzhanghao">
						<div class="label" :class="changeRules('yinxingzhanghao')?'required':''">银行账号：</div>
						<el-input v-model="registerForm.yinxingzhanghao" :readonly="ro.yinxingzhanghao" placeholder="请输入银行账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="yinxingmingcheng">
						<div class="label" :class="changeRules('yinxingmingcheng')?'required':''">银行名称：</div>
						<el-input v-model="registerForm.yinxingmingcheng" :readonly="ro.yinxingmingcheng" placeholder="请输入银行名称" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="yinxingdizhi">
						<div class="label" :class="changeRules('yinxingdizhi')?'required':''">银行地址：</div>
						<el-input v-model="registerForm.yinxingdizhi" :readonly="ro.yinxingdizhi" placeholder="请输入银行地址" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="fuzeren">
						<div class="label" :class="changeRules('fuzeren')?'required':''">负责人：</div>
						<el-input v-model="registerForm.fuzeren" :readonly="ro.fuzeren" placeholder="请输入负责人" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="lianxifangshi">
						<div class="label" :class="changeRules('lianxifangshi')?'required':''">联系方式：</div>
						<el-input v-model="registerForm.lianxifangshi" :readonly="ro.lianxifangshi" placeholder="请输入联系方式" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="zizhiwenjian">
						<div class="label" :class="changeRules('zizhiwenjian')?'required':''">资质文件：</div>
						<file-upload
							tip="点击上传资质文件"
							action="file/upload"
							:limit="1"
							:type="3"
							:multiple="true"
							:fileUrls="registerForm.zizhiwenjian?registerForm.zizhiwenjian:''"
							@change="yinxingguanliyuanzizhiwenjianUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="yinxingguanliyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="username">
						<div class="label" :class="changeRules('username')?'required':''">用户名：</div>
						<el-input v-model="registerForm.username" :readonly="ro.username" placeholder="请输入用户名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="password">
						<div class="label" :class="changeRules('password')?'required':''">密码：</div>
						<el-input v-model="registerForm.password" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="password2">
						<div class="label" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.password2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="image">
						<div class="label" :class="changeRules('image')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.image?registerForm.image:''"
							@change="usersimageUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'" prop="role">
						<div class="label" :class="changeRules('role')?'required':''">角色：</div>
						<el-input v-model="registerForm.role" :readonly="ro.role" placeholder="请输入角色" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'" prop="guanliyuanzhanghao">
						<div class="label" :class="changeRules('guanliyuanzhanghao')?'required':''">管理员账号：</div>
						<el-input v-model="registerForm.guanliyuanzhanghao" :readonly="ro.guanliyuanzhanghao" placeholder="请输入管理员账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'" prop="guanliyuanxingming">
						<div class="label" :class="changeRules('guanliyuanxingming')?'required':''">管理员姓名：</div>
						<el-input v-model="registerForm.guanliyuanxingming" :readonly="ro.guanliyuanxingming" placeholder="请输入管理员姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="registerForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in fengkongguanliyuanxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'" prop="shouji">
						<div class="label" :class="changeRules('shouji')?'required':''">手机：</div>
						<el-input v-model="registerForm.shouji" :readonly="ro.shouji" placeholder="请输入手机" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="fengkongguanliyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<el-button class="register_btn" type="primary" @click="submitForm('registerForm')">注册</el-button>
						</div>
						<div class="register-btn2">
							<router-link class="has_btn" to="/login">已有账号，直接登录</router-link>
						</div>
					</div>
				</div>
				<div class="idea1"></div>
				<div class="idea2"></div>
			</el-form>
		</div>
	</div>
</div>
</template>

<script>
	import 'animate.css';

export default {
    //数据集合
    data() {
		return {
            pageFlag : '',
			tableName: '',
			registerForm: {},
			forgetForm: {},
			rules: {},
			ro: {},
			requiredRules: {},
            qiyezhanghudengjiOptions: [],
            qiyepingtaixinyongOptions: [],
            fengkongguanliyuanxingbieOptions: [],
			indexBgUrl: '',
		}
    },
	mounted() {
		if(this.$route.query.pageFlag=='register'){
			this.tableName = this.$route.query.role;
			if(this.tableName=='qiye'){
				this.registerForm = {
					qiyebianhao: '',
					mima: '',
					mima2: '',
					qiyemingcheng: '',
					qiyedizhi: '',
					farenxingming: '',
					lianxifangshi: '',
					shenfenzhenghao: '',
					shenfenzhengzhao: '',
					yingyezhizhao: '',
					daikuanjifen: Number('0') ,
					zhanghudengji: '1级' ,
					pingtaixinyong: '☆☆☆☆☆' ,
					touxiang: '',
				}
				this.ro = {
					qiyebianhao: false,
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
			if(this.tableName=='yinxingguanliyuan'){
				this.registerForm = {
					yinxingzhanghao: '',
					mima: '',
					mima2: '',
					yinxingmingcheng: '',
					yinxingdizhi: '',
					fuzeren: '',
					lianxifangshi: '',
					zizhiwenjian: '',
					touxiang: '',
					sfsh: '',
					shhf: '',
				}
				this.ro = {
					yinxingzhanghao: false,
					mima: false,
					yinxingmingcheng: false,
					yinxingdizhi: false,
					fuzeren: false,
					lianxifangshi: false,
					zizhiwenjian: false,
					touxiang: false,
					sfsh: false,
					shhf: false,
				}
			}
			if(this.tableName=='users'){
				this.registerForm = {
					username: '',
					password: '',
					password2: '',
					image: '',
					role: '',
				}
				this.ro = {
					username: false,
					password: false,
					image: false,
					role: false,
				}
			}
			if(this.tableName=='fengkongguanliyuan'){
				this.registerForm = {
					guanliyuanzhanghao: '',
					mima: '',
					mima2: '',
					guanliyuanxingming: '',
					xingbie: '',
					shouji: '',
					touxiang: '',
				}
				this.ro = {
					guanliyuanzhanghao: false,
					mima: false,
					guanliyuanxingming: false,
					xingbie: false,
					shouji: false,
					touxiang: false,
				}
			}
			if ('qiye' == this.tableName) {
				this.rules.qiyebianhao = [{ required: true, message: '请输入企业编号', trigger: 'blur' }];
				this.requiredRules.qiyebianhao = [{ required: true, message: '请输入企业编号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.qiyemingcheng = [{ required: true, message: '请输入企业名称', trigger: 'blur' }];
				this.requiredRules.qiyemingcheng = [{ required: true, message: '请输入企业名称', trigger: 'blur' }]
				this.rules.qiyedizhi = [{ required: true, message: '请输入企业地址', trigger: 'blur' }];
				this.requiredRules.qiyedizhi = [{ required: true, message: '请输入企业地址', trigger: 'blur' }]
				this.rules.farenxingming = [{ required: true, message: '请输入法人姓名', trigger: 'blur' }];
				this.requiredRules.farenxingming = [{ required: true, message: '请输入法人姓名', trigger: 'blur' }]
				this.rules.lianxifangshi = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.lianxifangshi = [{ required: true, message: '请输入联系方式', trigger: 'blur' }]
				this.rules.yingyezhizhao = [{ required: true, message: '请上传营业执照', trigger: 'blur' }];
				this.requiredRules.yingyezhizhao = [{ required: true, message: '请上传营业执照', trigger: 'blur' }]
				this.qiyezhanghudengjiOptions = "1级,2级,3级,4级,5级,6级,7级,8级,9级,10级".split(',');
				this.qiyepingtaixinyongOptions = "☆☆☆☆☆,☆☆☆☆,☆☆☆,☆☆,☆".split(',');
			}
			if ('yinxingguanliyuan' == this.tableName) {
				this.rules.yinxingzhanghao = [{ required: true, message: '请输入银行账号', trigger: 'blur' }];
				this.requiredRules.yinxingzhanghao = [{ required: true, message: '请输入银行账号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.yinxingmingcheng = [{ required: true, message: '请输入银行名称', trigger: 'blur' }];
				this.requiredRules.yinxingmingcheng = [{ required: true, message: '请输入银行名称', trigger: 'blur' }]
				this.rules.fuzeren = [{ required: true, message: '请输入负责人', trigger: 'blur' }];
				this.requiredRules.fuzeren = [{ required: true, message: '请输入负责人', trigger: 'blur' }]
				this.rules.lianxifangshi = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.lianxifangshi = [{ required: true, message: '请输入联系方式', trigger: 'blur' }]
				this.rules.zizhiwenjian = [{ required: true, message: '请上传资质文件', trigger: 'blur' }];
				this.requiredRules.zizhiwenjian = [{ required: true, message: '请上传资质文件', trigger: 'blur' }]
			}
			if ('users' == this.tableName) {
				this.rules.username = [{ required: true, message: '请输入用户名', trigger: 'blur' }];
				this.requiredRules.username = [{ required: true, message: '请输入用户名', trigger: 'blur' }]
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('fengkongguanliyuan' == this.tableName) {
				this.rules.guanliyuanzhanghao = [{ required: true, message: '请输入管理员账号', trigger: 'blur' }];
				this.requiredRules.guanliyuanzhanghao = [{ required: true, message: '请输入管理员账号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.guanliyuanxingming = [{ required: true, message: '请输入管理员姓名', trigger: 'blur' }];
				this.requiredRules.guanliyuanxingming = [{ required: true, message: '请输入管理员姓名', trigger: 'blur' }]
				this.fengkongguanliyuanxingbieOptions = "男,女".split(',');
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }];
				this.requiredRules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
				this.rules.shouji = [{ required: true, validator: this.$validate.isMobileNotNull, trigger: 'blur' }];
				this.requiredRules.shouji = [{ required: true, message: '请输入手机', trigger: 'blur' }]
			}
		}
	},
    created() {
		this.$http.get('config/info?name=fRegisterBackgroudImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.pageFlag = this.$route.query.pageFlag;
    },
    //方法集合
    methods: {
		changeRules(name){
			if(this.requiredRules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
        // 下二随
		qiyeshenfenzhengzhaoUploadChange(fileUrls) {
			this.registerForm.shenfenzhengzhao = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		qiyeyingyezhizhaoUploadChange(fileUrls) {
			this.registerForm.yingyezhizhao = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		qiyetouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		yinxingguanliyuanzizhiwenjianUploadChange(fileUrls) {
			this.registerForm.zizhiwenjian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		yinxingguanliyuantouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		usersimageUploadChange(fileUrls) {
			this.registerForm.image = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		fengkongguanliyuantouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},

		// 多级联动参数


		submitForm(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					var url=this.tableName+"/register";
					if(`qiye` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(this.tableName=='yinxingguanliyuan'){
						this.registerForm.sfsh = '待审核'
					}
					if(`yinxingguanliyuan` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(`users` == this.tableName && this.registerForm.password!=this.registerForm.password2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(`fengkongguanliyuan` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					this.$http.post(url, this.registerForm).then(res => {
						if (res.data.code === 0) {
							this.$message({
								message: '注册成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.$router.push('/login');
								}
							});
						} else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
		resetForm(formName) {
			this.$refs[formName].resetFields();
		},
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		background-repeat: no-repeat;
		background-size: cover !important;
		background: url(http://codegen.caihongy.cn/20250831/082361c69f194ec19b5952b7eff6af89.jpg);
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: center;
		align-items: center;
		background-position: center center;
		position: relative;
		background: url(http://codegen.caihongy.cn/20250831/082361c69f194ec19b5952b7eff6af89.jpg);
		.rgs-form {
			border-radius: 0;
			padding: 20px 40px;
			box-shadow: 0 0px 0px rgba(0, 0, 0, .5);
			margin: 20px auto 20px 300px ;
			z-index: 10;
			background: rgba(255,255,255,.5);
			width: 600px;
			height: auto;
			.rgs-form2 {
				width: 100%;
				.title {
					margin: 0 0 20px -30%;
					text-shadow: none;
					color: #000;
					width: 160%;
					font-size: 24px;
					line-height: 44px;
					text-align: center;
				}
				.subtitle {
					margin: 0 0 10px 0;
					text-shadow: 4px 4px 2px rgba(64, 158, 255, .5);
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 20px;
					line-height: 44px;
					text-align: center;
				}
				.list-item {
					padding: 0;
					margin: 0 auto 15px;
					width: 100%;
					border-color: #dddddd80;
					border-width: 1px;
					position: relative;
					border-style: solid;
					height: auto;
					/deep/.el-form-item__content {
						padding: 0 0 0 140px;
						display: block;
						width: 100%;
						.label {
							padding: 0 5px 0 0;
							z-index: 9;
							color: #333;
							white-space: nowrap;
							left: 0;
							width: 140px;
							font-size: 16px;
							line-height: 40px;
							position: absolute !important;
							text-align: right;
						}
						
						.required {
							position: relative;
						}
						.required::after{
							color: red;
							left: 130px;
							position: absolute;
							content: "*";
						}
						.el-input {
							flex: 1;
							width: 100%;
						}
						.el-input .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input-number {
							flex: 1;
							width: 100%;
						}
						.el-input-number .el-input__inner {
							text-align: left;
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input-number .el-input-number__decrease {
							display: none;
						}
						.el-input-number .el-input-number__increase {
							display: none;
						}
						.el-select {
							flex: 1;
							width: 100%;
						}
						.el-select .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-select .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-date-editor {
							flex: 1;
							width: 100%;
						}
						.el-date-editor .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px 0 30px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-date-editor .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px 0 30px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-upload--picture-card {
							background: transparent;
							border: 0;
							border-radius: 0;
							width: auto;
							height: auto;
							line-height: initial;
							vertical-align: middle;
						}
						.upload .upload-img {
							border: 1px solid #dddddd50;
							cursor: pointer;
							border-radius: 0;
							margin: 5px 0 0 0;
							color: #ddd;
							background: none;
							object-fit: cover;
							width: 60px;
							font-size: 22px;
							line-height: 60px;
							text-align: center;
							height: 60px;
						}
						.el-upload-list .el-upload-list__item {
							border: 1px solid #dddddd50;
							cursor: pointer;
							border-radius: 0;
							margin: 5px 0 0 0;
							color: #ddd;
							background: none;
							object-fit: cover;
							width: 60px;
							font-size: 22px;
							line-height: 60px;
							text-align: center;
							height: 60px;
							font-size: 14px;
							line-height: 1.8;
						}
						.el-upload .el-icon-plus {
							border: 1px solid #dddddd50;
							cursor: pointer;
							border-radius: 0;
							margin: 5px 0 0 0;
							color: #ddd;
							background: none;
							object-fit: cover;
							width: 60px;
							font-size: 22px;
							line-height: 60px;
							text-align: center;
							height: 60px;
						}
						.el-upload__tip {
							margin: 0;
							color: #333;
							font-size: 14px;
						}
						.emailInput {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							margin: 0;
							outline: none;
							color: #666;
							background: none;
							flex: 1;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.emailInput:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-btn {
							border: 0;
							cursor: pointer;
							padding: 0 15px;
							margin: 1px;
							color: #fff;
							font-size: 15px;
							float: right;
							border-radius: 0 0px 0px 0;
							box-shadow: 0 0 0px rgba(64, 158, 255, .5);
							outline: none;
							background: #157ED2;
							width: auto;
							height: 40px;
						}
						.el-btn:hover {
							opacity: 0.5;
						}
						
						.el-input__inner::placeholder {
							color: #123;
							font-size: 16px;
						}
						input::placeholder {
							color: #123;
							font-size: 16px;
						}
						.editor {
							padding: 0 5px 0 0;
							margin: 5px 5px 5px 0;
							background: #ffffff;
							width: 100%;
							height: auto;
						}
						.editor /deep/.ql-toolbar {
							background: none;
							border-color: #eee;
						}
						.editor /deep/.ql-container {
							background: none;
							border-color: #eee;
						}
						.editor /deep/.ql-container .ql-blank::before {
							color: #999;
						}
					}
				}
				.register-btn {
					padding: 0;
					margin: 30px 0 0;
					width: 100%;
				}
				.register-btn1 {
					width: 100%;
					text-align: center;
				}
				.register-btn2 {
					width: 100%;
					text-align: center;
				}
				.register_btn {
					border: 0;
					cursor: pointer;
					padding: 0 24px;
					margin: 0 auto 10px;
					color: #fff;
					font-size: 22px;
					transition: all 0s;
					border-radius: 4px;
					outline: none;
					background: #157ED2;
					width: 100%;
					min-width: 143px;
					height: 50px;
				}
				.register_btn:hover {
					opacity: 0.8;
				}
				.has_btn {
					cursor: pointer;
					padding: 0;
					color: #333;
					display: inline-block;
					text-decoration: none;
					font-size: 16px;
					line-height: 30px;
				}
				.has_btn:hover {
					opacity: 0.5;
				}
			}
			.idea1 {
				background: red;
				display: none;
				width: 100%;
				height: 40px;
			}
			.idea2 {
				background: blue;
				display: none;
				width: 100%;
				height: 40px;
			}
		}
	}
	
	::-webkit-scrollbar {
		display: none;
	}
</style>
