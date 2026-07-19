<template>
	<div>
		<div class="register-container" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
			<el-form v-if="pageFlag=='register'" ref="ruleForm" class="rgs-form animate__animated animate__" :model="ruleForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">普惠金融管理系统</div>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('qiyebianhao')?'required':''">企业编号：</div>
						<el-input  v-model="ruleForm.qiyebianhao" :readonly="ro.qiyebianhao" autocomplete="off" placeholder="企业编号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('qiyemingcheng')?'required':''">企业名称：</div>
						<el-input  v-model="ruleForm.qiyemingcheng" :readonly="ro.qiyemingcheng" autocomplete="off" placeholder="企业名称"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('qiyedizhi')?'required':''">企业地址：</div>
						<el-input  v-model="ruleForm.qiyedizhi" :readonly="ro.qiyedizhi" autocomplete="off" placeholder="企业地址"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('farenxingming')?'required':''">法人姓名：</div>
						<el-input  v-model="ruleForm.farenxingming" :readonly="ro.farenxingming" autocomplete="off" placeholder="法人姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('lianxifangshi')?'required':''">联系方式：</div>
						<el-input  v-model="ruleForm.lianxifangshi" :readonly="ro.lianxifangshi" autocomplete="off" placeholder="联系方式"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('yingyezhizhao')?'required':''">营业执照：</div>
						<file-upload
							tip="点击上传营业执照"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.yingyezhizhao?ruleForm.yingyezhizhao:''"
							@change="qiyeyingyezhizhaoUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='qiye'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="qiyetouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('yinxingzhanghao')?'required':''">银行账号：</div>
						<el-input  v-model="ruleForm.yinxingzhanghao" :readonly="ro.yinxingzhanghao" autocomplete="off" placeholder="银行账号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('yinxingmingcheng')?'required':''">银行名称：</div>
						<el-input  v-model="ruleForm.yinxingmingcheng" :readonly="ro.yinxingmingcheng" autocomplete="off" placeholder="银行名称"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('yinxingdizhi')?'required':''">银行地址：</div>
						<el-input  v-model="ruleForm.yinxingdizhi" :readonly="ro.yinxingdizhi" autocomplete="off" placeholder="银行地址"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('fuzeren')?'required':''">负责人：</div>
						<el-input  v-model="ruleForm.fuzeren" :readonly="ro.fuzeren" autocomplete="off" placeholder="负责人"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('lianxifangshi')?'required':''">联系方式：</div>
						<el-input  v-model="ruleForm.lianxifangshi" :readonly="ro.lianxifangshi" autocomplete="off" placeholder="联系方式"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('zizhiwenjian')?'required':''">资质文件：</div>
						<file-upload
							tip="点击上传资质文件"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.zizhiwenjian?ruleForm.zizhiwenjian:''"
							@change="yinxingguanliyuanzizhiwenjianUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yinxingguanliyuan'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="yinxingguanliyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('username')?'required':''">用户名：</div>
						<el-input  v-model="ruleForm.username" :readonly="ro.username" autocomplete="off" placeholder="用户名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('password')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.password" :readonly="ro.password" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('password')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.password2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.password" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('image')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.image?ruleForm.image:''"
							@change="usersimageUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='users'">
						<div class="lable" :class="changeRules('role')?'required':''">角色：</div>
						<el-input  v-model="ruleForm.role" :readonly="ro.role" autocomplete="off" placeholder="角色"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'">
						<div class="lable" :class="changeRules('guanliyuanzhanghao')?'required':''">管理员账号：</div>
						<el-input  v-model="ruleForm.guanliyuanzhanghao" :readonly="ro.guanliyuanzhanghao" autocomplete="off" placeholder="管理员账号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'">
						<div class="lable" :class="changeRules('guanliyuanxingming')?'required':''">管理员姓名：</div>
						<el-input  v-model="ruleForm.guanliyuanxingming" :readonly="ro.guanliyuanxingming" autocomplete="off" placeholder="管理员姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'">
						<div class="lable" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="ruleForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in fengkongguanliyuanxingbieOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'">
						<div class="lable" :class="changeRules('shouji')?'required':''">手机：</div>
						<el-input  v-model="ruleForm.shouji" :readonly="ro.shouji" autocomplete="off" placeholder="手机"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='fengkongguanliyuan'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="fengkongguanliyuantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<button type="button" class="r-btn" @click="login()">注册</button>
						</div>
						<div class="register-btn2">
							<div class="r-login" @click="close()">已有账号，直接登录</div>
						</div>
					</div>
				</div>
			</el-form>
		</div>
	</div>
</template>

<script>
	import 'animate.css'
export default {
	data() {
		return {
			ruleForm: {
			},
			forgetForm: {},
            pageFlag : '',
			tableName:"",
			rules: {},
			ro: {},
            qiyezhanghudengjiOptions: [],
            qiyepingtaixinyongOptions: [],
            fengkongguanliyuanxingbieOptions: [],
			indexBgUrl: '',
		};
	},
	mounted(){
		this.pageFlag = this.$route.query.pageFlag
		if(this.$route.query.pageFlag=='register'){
			
			let table = this.$storage.get("loginTable");
			this.tableName = table;
			if(this.tableName=='qiye'){
				this.ruleForm = {
					qiyebianhao: '',
					mima: '',
					qiyemingcheng: '',
					qiyedizhi: '',
					farenxingming: '',
					lianxifangshi: '',
					shenfenzhenghao: '',
					shenfenzhengzhao: '',
					yingyezhizhao: '',
					daikuanjifen: '0',
					zhanghudengji: '1级',
					pingtaixinyong: '☆☆☆☆☆',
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
				this.ruleForm = {
					yinxingzhanghao: '',
					mima: '',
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
				this.ruleForm = {
					username: '',
					password: '',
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
				this.ruleForm = {
					guanliyuanzhanghao: '',
					mima: '',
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
				this.rules.qiyebianhao = [{ required: true, message: '请输入企业编号', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.qiyemingcheng = [{ required: true, message: '请输入企业名称', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.qiyedizhi = [{ required: true, message: '请输入企业地址', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.farenxingming = [{ required: true, message: '请输入法人姓名', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.lianxifangshi = [{ required: true, message: '请输入联系方式', trigger: 'blur' }]
			}
			if ('qiye' == this.tableName) {
				this.rules.yingyezhizhao = [{ required: true, message: '请输入营业执照', trigger: 'blur' }]
			}
			if ('yinxingguanliyuan' == this.tableName) {
				this.rules.yinxingzhanghao = [{ required: true, message: '请输入银行账号', trigger: 'blur' }]
			}
			if ('yinxingguanliyuan' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('yinxingguanliyuan' == this.tableName) {
				this.rules.yinxingmingcheng = [{ required: true, message: '请输入银行名称', trigger: 'blur' }]
			}
			if ('yinxingguanliyuan' == this.tableName) {
				this.rules.fuzeren = [{ required: true, message: '请输入负责人', trigger: 'blur' }]
			}
			if ('yinxingguanliyuan' == this.tableName) {
				this.rules.lianxifangshi = [{ required: true, message: '请输入联系方式', trigger: 'blur' }]
			}
			if ('yinxingguanliyuan' == this.tableName) {
				this.rules.zizhiwenjian = [{ required: true, message: '请输入资质文件', trigger: 'blur' }]
			}
			if ('users' == this.tableName) {
				this.rules.username = [{ required: true, message: '请输入用户名', trigger: 'blur' }]
			}
			if ('users' == this.tableName) {
				this.rules.password = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('fengkongguanliyuan' == this.tableName) {
				this.rules.guanliyuanzhanghao = [{ required: true, message: '请输入管理员账号', trigger: 'blur' }]
			}
			if ('fengkongguanliyuan' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('fengkongguanliyuan' == this.tableName) {
				this.rules.guanliyuanxingming = [{ required: true, message: '请输入管理员姓名', trigger: 'blur' }]
			}
			if ('fengkongguanliyuan' == this.tableName) {
				this.rules.xingbie = [{ required: true, message: '请输入性别', trigger: 'blur' }]
			}
			if ('fengkongguanliyuan' == this.tableName) {
				this.rules.shouji = [{ required: true, message: '请输入手机', trigger: 'blur' }]
			}
			this.qiyezhanghudengjiOptions = "1级,2级,3级,4级,5级,6级,7级,8级,9级,10级".split(',')
			this.qiyepingtaixinyongOptions = "☆☆☆☆☆,☆☆☆☆,☆☆☆,☆☆,☆".split(',')
			this.fengkongguanliyuanxingbieOptions = "男,女".split(',')
		}
	},
	created() {
		this.$http.get('config/info?name=bRegisterBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
	},
	destroyed() {
		  	},
	methods: {
		changeRules(name){
			if(this.rules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
		close(){
			this.$router.push({ path: "/login" });
		},
        qiyeshenfenzhengzhaoUploadChange(fileUrls) {
            this.ruleForm.shenfenzhengzhao = fileUrls;
        },
        qiyeyingyezhizhaoUploadChange(fileUrls) {
            this.ruleForm.yingyezhizhao = fileUrls;
        },
        qiyetouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },
        yinxingguanliyuanzizhiwenjianUploadChange(fileUrls) {
            this.ruleForm.zizhiwenjian = fileUrls;
        },
        yinxingguanliyuantouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },
        usersimageUploadChange(fileUrls) {
            this.ruleForm.image = fileUrls;
        },
        fengkongguanliyuantouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },

        // 多级联动参数


		// 注册
		login() {
			var url=this.tableName+"/register";
			if((!this.ruleForm.qiyebianhao) && `qiye` == this.tableName){
				this.$message.error(`企业编号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `qiye` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `qiye` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.qiyemingcheng) && `qiye` == this.tableName){
				this.$message.error(`企业名称不能为空`);
				return
			}
			if((!this.ruleForm.qiyedizhi) && `qiye` == this.tableName){
				this.$message.error(`企业地址不能为空`);
				return
			}
			if((!this.ruleForm.farenxingming) && `qiye` == this.tableName){
				this.$message.error(`法人姓名不能为空`);
				return
			}
			if((!this.ruleForm.lianxifangshi) && `qiye` == this.tableName){
				this.$message.error(`联系方式不能为空`);
				return
			}
			if(`qiye` == this.tableName && this.ruleForm.lianxifangshi &&(!this.$validate.isMobile(this.ruleForm.lianxifangshi))){
				this.$message.error(`联系方式应输入手机格式`);
				return
			}
            if(this.ruleForm.yingyezhizhao!=null) {
                this.ruleForm.yingyezhizhao = this.ruleForm.yingyezhizhao.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.yingyezhizhao) && `qiye` == this.tableName){
				this.$message.error(`营业执照不能为空`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
			  if(this.tableName=='yinxingguanliyuan'){
				  this.ruleForm.sfsh = '待审核'
			  }
			if((!this.ruleForm.yinxingzhanghao) && `yinxingguanliyuan` == this.tableName){
				this.$message.error(`银行账号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `yinxingguanliyuan` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `yinxingguanliyuan` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.yinxingmingcheng) && `yinxingguanliyuan` == this.tableName){
				this.$message.error(`银行名称不能为空`);
				return
			}
			if((!this.ruleForm.fuzeren) && `yinxingguanliyuan` == this.tableName){
				this.$message.error(`负责人不能为空`);
				return
			}
			if((!this.ruleForm.lianxifangshi) && `yinxingguanliyuan` == this.tableName){
				this.$message.error(`联系方式不能为空`);
				return
			}
			if(`yinxingguanliyuan` == this.tableName && this.ruleForm.lianxifangshi &&(!this.$validate.isMobile(this.ruleForm.lianxifangshi))){
				this.$message.error(`联系方式应输入手机格式`);
				return
			}
            if(this.ruleForm.zizhiwenjian!=null) {
                this.ruleForm.zizhiwenjian = this.ruleForm.zizhiwenjian.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.zizhiwenjian) && `yinxingguanliyuan` == this.tableName){
				this.$message.error(`资质文件不能为空`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.username) && `users` == this.tableName){
				this.$message.error(`用户名不能为空`);
				return
			}
			if((!this.ruleForm.password) && `users` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.password!=this.ruleForm.password2) && `users` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
            if(this.ruleForm.image!=null) {
                this.ruleForm.image = this.ruleForm.image.replace(new RegExp(this.$base.url,"g"),"");
            }
			if((!this.ruleForm.guanliyuanzhanghao) && `fengkongguanliyuan` == this.tableName){
				this.$message.error(`管理员账号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `fengkongguanliyuan` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `fengkongguanliyuan` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.guanliyuanxingming) && `fengkongguanliyuan` == this.tableName){
				this.$message.error(`管理员姓名不能为空`);
				return
			}
			if((!this.ruleForm.xingbie) && `fengkongguanliyuan` == this.tableName){
				this.$message.error(`性别不能为空`);
				return
			}
			if((!this.ruleForm.shouji) && `fengkongguanliyuan` == this.tableName){
				this.$message.error(`手机不能为空`);
				return
			}
			if(`fengkongguanliyuan` == this.tableName && this.ruleForm.shouji &&(!this.$validate.isMobile(this.ruleForm.shouji))){
				this.$message.error(`手机应输入手机格式`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
			this.$http({
				url: url,
				method: "post",
				data:this.ruleForm
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.$message({
						message: "注册成功",
						type: "success",
						duration: 1500,
						onClose: () => {
							this.$router.replace({ path: "/login" });
						}
					});
				} else {
					this.$message.error(data.msg);
				}
			});
		},
	}
};
</script>

<style lang="scss" scoped>
.register-container {
	position: relative;
	background: url(http://codegen.caihongy.cn/20250728/e9d2bf554354459eb9cd5cd17b0ea7ec.jpg);
	background-repeat: no-repeat !important;
	background-size: cover !important;
	background: url(http://codegen.caihongy.cn/20250728/e9d2bf554354459eb9cd5cd17b0ea7ec.jpg);
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;
	background-position: center bottom;
	.rgs-form {
		.rgs-form2 {
		border-radius: 30px;
		box-shadow: inset -20px -20px 5px 0px #A1B6F3, 60px 60px 60px 0px rgba(62,113,228,0.5);
		padding: 10px 15% 30px;
		backdrop-filter: blur(0px);
		margin: 20px auto;
		background: linear-gradient( 133deg, #F1F4FB 0%, #EBEFFA 100%);
		width: 100%;
		}
		border-radius: 10px;
		padding: 40px 0px 20px;
		margin: 0 auto;
		z-index: 1;
		background: none;
		display: flex;
		width: 680px;
		flex-wrap: wrap;
		height: auto;
		.title {
			margin: 10px 0 20px -20%;
			text-shadow: none;
			color: #5893FA;
			font-weight: 600;
			width: 140%;
			font-size: 20px;
			line-height: 44px;
			text-align: center;
		}
		.list-item {
			border-radius: 30px;
			padding: 0 0 0 130px;
			box-shadow: inset 0px -3px 2px 0px #b9cafb;
			margin: 0 auto 15px;
			background: #fff;
			width: 100%;
			position: relative;
			height: auto;
			/deep/ .el-form-item__content {
				display: block;
			}
			.lable {
				padding: 0 10px 0 0;
				color: #333;
				left: -130px;
				width: 130px;
				font-size: 16px;
				line-height: 44px;
				position: absolute !important;
				text-align: right;
			}
			.el-input {
				width: 100%;
			}
			.el-input /deep/ .el-input__inner {
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 16px;
				border-color: #d1d1d1;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			.el-input /deep/ .el-input__inner:focus {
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
			.el-input-number {
				width: 100%;
			}
			.el-input-number /deep/ .el-input__inner {
				text-align: center;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 16px;
				border-color: #d1d1d1;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			.el-input-number /deep/ .el-input__inner:focus {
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
			.el-input-number /deep/ .el-input-number__decrease {
				display: none;
			}
			.el-input-number /deep/ .el-input-number__increase {
				display: none;
			}
			.el-select {
				width: 100%;
			}
			.el-select /deep/ .el-input__inner {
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
			.el-select /deep/ .el-input__inner:focus {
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
			.el-date-editor {
				width: 100%;
			}
			.el-date-editor /deep/ .el-input__inner {
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #999;
				background: none;
				width: 100%;
				font-size: 16px;
				border-color: #d1d1d1;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			.el-date-editor /deep/ .el-input__inner:focus {
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #4c7bf5;
				background: none;
				width: 100%;
				font-size: 16px;
				border-color: #4c7bf5;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			.el-date-editor.el-input {
				width: 100%;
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
				border: 0px solid #ddd;
				cursor: pointer;
				border-radius: 4px;
				box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
				margin: 5px 0 0;
				color: #5893FA;
				width: 80px;
				font-size: 26px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload-list .el-upload-list__item {
				border: 0px solid #ddd;
				cursor: pointer;
				border-radius: 4px;
				box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
				margin: 5px 0 0;
				color: #5893FA;
				width: 80px;
				font-size: 26px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload .el-icon-plus {
				border: 0px solid #ddd;
				cursor: pointer;
				border-radius: 4px;
				box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
				margin: 5px 0 0;
				color: #5893FA;
				width: 80px;
				font-size: 26px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload__tip {
				color: #666;
				font-size: 16px;
			}
			/deep/ .el-input__inner::placeholder {
				color: #999;
				font-size: 16px;
			}
			.required {
				position: relative;
			}
			.required::after{
				color: red;
				left: 120px;
				position: absolute;
				content: "*";
			}
			.editor {
				margin: 10px 20px 20px;
				width: calc(100% - 40px);
				height: auto;
			}
			.editor>.avatar-uploader {
				line-height: 0;
				height: 0;
			}
		}
		.list-item.email {
			input {
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				flex: 1;
				background: none;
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
			input::placeholder {
				color: #999;
				font-size: 16px;
			}
			button {
				border: 0;
				cursor: pointer;
				padding: 0 10px 0 0;
				margin: 0;
				color: #333;
				font-size: 16px;
				border-color: #d1d1d1;
				border-radius: 0 0px 0px 0;
				box-shadow: none;
				outline: none;
				background: none;
				width: 130px;
				border-width: 0 0 0px;
				border-style: solid;
				height: 44px;
			}
			button:hover {
				color: #4c7bf5;
			}
		}
		.register-btn {
			width: 100%;
		}
		.register-btn1 {
			padding: 0 0 0 0px;
			width: 100%;
		}
		.register-btn2 {
			padding: 0;
			margin: 10px 0;
			width: 100%;
			text-align: center;
		}
		.r-btn {
			border: 0;
			cursor: pointer;
			border-radius: 8px;
			padding: 0 24px;
			box-shadow: inset 0px -4px 4px 0px #8aa3ed;
			margin: 0 0 10px;
			outline: none;
			color: #fff;
			background: #497afa;
			width: 100%;
			font-size: 22px;
			height: 50px;
		}
		.r-btn:hover {
			opacity: 0.5;
		}
		.r-login {
			cursor: pointer;
			padding: 0 10%;
			color: #333;
			display: inline-block;
			font-size: 16px;
			line-height: 2;
		}
		.r-login:hover {
			opacity: 0.8;
		}
	}
}
	
	::-webkit-scrollbar {
	  display: none;
	}
</style>
