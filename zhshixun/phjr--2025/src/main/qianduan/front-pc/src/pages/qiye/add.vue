












<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="企业编号" prop="qiyebianhao">
				<el-input v-model="ruleForm.qiyebianhao" 
					placeholder="企业编号" clearable :readonly="ro.qiyebianhao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="密码" prop="mima">
				<el-input v-model="ruleForm.mima" 
					placeholder="密码" clearable :readonly="ro.mima"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="企业名称" prop="qiyemingcheng">
				<el-input v-model="ruleForm.qiyemingcheng" 
					placeholder="企业名称" clearable :readonly="ro.qiyemingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="企业地址" prop="qiyedizhi">
				<el-input v-model="ruleForm.qiyedizhi" 
					placeholder="企业地址" clearable :readonly="ro.qiyedizhi"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="法人姓名" prop="farenxingming">
				<el-input v-model="ruleForm.farenxingming" 
					placeholder="法人姓名" clearable :readonly="ro.farenxingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="联系方式" prop="lianxifangshi">
				<el-input v-model="ruleForm.lianxifangshi" 
					placeholder="联系方式" clearable :readonly="ro.lianxifangshi"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="身份证号" prop="shenfenzhenghao">
				<el-input v-model="ruleForm.shenfenzhenghao" 
					placeholder="身份证号" clearable :readonly="ro.shenfenzhenghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="身份证照" v-if="type!='cross' || (type=='cross' && !ro.shenfenzhengzhao)" prop="shenfenzhengzhao">
				<file-upload
					tip="点击上传身份证照"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.shenfenzhengzhao"
					:fileUrls="ruleForm.shenfenzhengzhao?ruleForm.shenfenzhengzhao:''"
					@change="shenfenzhengzhaoUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="身份证照" prop="shenfenzhengzhao">
				<img v-if="ruleForm.shenfenzhengzhao.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.shenfenzhengzhao.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.shenfenzhengzhao.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="营业执照" prop="yingyezhizhao">
				<file-upload
					tip="点击上传营业执照"
					action="file/upload"
					:limit="1"
					:type="3"
					:multiple="true"
					:disabled="ro.yingyezhizhao"
					:fileUrls="ruleForm.yingyezhizhao?ruleForm.yingyezhizhao:''"
					@change="yingyezhizhaoUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" label="贷款积分" prop="daikuanjifen">
				<el-input v-model.number="ruleForm.daikuanjifen" 
					placeholder="贷款积分" clearable :readonly="ro.daikuanjifen"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="账户等级" prop="zhanghudengji">
				<el-select v-model="ruleForm.zhanghudengji" placeholder="请选择账户等级" :disabled="ro.zhanghudengji"  filterable>
					<el-option
						v-for="(item,index) in zhanghudengjiOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item"  label="平台信用" prop="pingtaixinyong">
				<el-select v-model="ruleForm.pingtaixinyong" placeholder="请选择平台信用" :disabled="ro.pingtaixinyong"  filterable>
					<el-option
						v-for="(item,index) in pingtaixinyongOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="头像" v-if="type!='cross' || (type=='cross' && !ro.touxiang)" prop="touxiang">
				<img class="upload-img" v-if="ruleForm.touxiang" :src="ruleForm.touxiang?baseUrl + ruleForm.touxiang:''">
				<div class="faceBtn" @click="imgAddClick">人脸识别</div>
			</el-form-item>
			<el-form-item class="add-item" v-else label="头像" prop="touxiang">
				<img v-if="ruleForm.touxiang.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.touxiang.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.touxiang.split(',')" :src="baseUrl+item">
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont icon-xiugai2"></span>
					<span class="text">提交</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu7"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
		<imgAdd ref="imgAdd" @imgChange="imgChange"></imgAdd>
	</div>
</template>

<script>
import imgAdd from "@/components/img";
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					qiyebianhao : false,
					mima : false,
					qiyemingcheng : false,
					qiyedizhi : false,
					farenxingming : false,
					lianxifangshi : false,
					shenfenzhenghao : false,
					shenfenzhengzhao : false,
					yingyezhizhao : false,
					daikuanjifen : false,
					zhanghudengji : false,
					pingtaixinyong : false,
					touxiang : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					qiyebianhao: '',
					mima: '',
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
				},
				zhanghudengjiOptions: [],
				pingtaixinyongOptions: [],

				rules: {
					qiyebianhao: [
						{ required: true, message: '企业编号不能为空', trigger: 'blur' },
					],
					mima: [
						{ required: true, message: '密码不能为空', trigger: 'blur' },
					],
					qiyemingcheng: [
						{ required: true, message: '企业名称不能为空', trigger: 'blur' },
					],
					qiyedizhi: [
						{ required: true, message: '企业地址不能为空', trigger: 'blur' },
					],
					farenxingming: [
						{ required: true, message: '法人姓名不能为空', trigger: 'blur' },
					],
					lianxifangshi: [
						{ required: true, message: '联系方式不能为空', trigger: 'blur' },
						{ validator: this.$validate.isMobile, trigger: 'blur' },
					],
					shenfenzhenghao: [
						{ validator: this.$validate.isIdCard, trigger: 'blur' },
					],
					shenfenzhengzhao: [
					],
					yingyezhizhao: [
						{ required: true, message: '营业执照不能为空', trigger: 'blur' },
					],
					daikuanjifen: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					zhanghudengji: [
					],
					pingtaixinyong: [
					],
					touxiang: [
					],
				},
				centerType: false,
			};
		},
		computed: {
			sessionForm() {
				return JSON.parse(localStorage.getItem('sessionForm'))
			},



		},
		components: {
			imgAdd
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			imgAddClick(){
				this.$refs.imgAdd.onTake()
			},
			imgChange(e){
				this.ruleForm.touxiang = 'upload/' + e
			},
			// 下载
			download(file ){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='qiyebianhao'){
							this.ruleForm.qiyebianhao = obj[o];
							this.ro.qiyebianhao = true;
							continue;
						}
						if(o=='mima'){
							this.ruleForm.mima = obj[o];
							this.ro.mima = true;
							continue;
						}
						if(o=='qiyemingcheng'){
							this.ruleForm.qiyemingcheng = obj[o];
							this.ro.qiyemingcheng = true;
							continue;
						}
						if(o=='qiyedizhi'){
							this.ruleForm.qiyedizhi = obj[o];
							this.ro.qiyedizhi = true;
							continue;
						}
						if(o=='farenxingming'){
							this.ruleForm.farenxingming = obj[o];
							this.ro.farenxingming = true;
							continue;
						}
						if(o=='lianxifangshi'){
							this.ruleForm.lianxifangshi = obj[o];
							this.ro.lianxifangshi = true;
							continue;
						}
						if(o=='shenfenzhenghao'){
							this.ruleForm.shenfenzhenghao = obj[o];
							this.ro.shenfenzhenghao = true;
							continue;
						}
						if(o=='shenfenzhengzhao'){
							this.ruleForm.shenfenzhengzhao = obj[o]?obj[o].split(",")[0]:'';
							this.ro.shenfenzhengzhao = true;
							continue;
						}
						if(o=='yingyezhizhao'){
							this.ruleForm.yingyezhizhao = obj[o];
							this.ro.yingyezhizhao = true;
							continue;
						}
						if(o=='daikuanjifen'){
							this.ruleForm.daikuanjifen = obj[o];
							this.ro.daikuanjifen = true;
							continue;
						}
						if(o=='zhanghudengji'){
							this.ruleForm.zhanghudengji = obj[o];
							this.ro.zhanghudengji = true;
							continue;
						}
						if(o=='pingtaixinyong'){
							this.ruleForm.pingtaixinyong = obj[o];
							this.ro.pingtaixinyong = true;
							continue;
						}
						if(o=='touxiang'){
							this.ruleForm.touxiang = obj[o]?obj[o].split(",")[0]:'';
							this.ro.touxiang = true;
							continue;
						}
					}
					this.ruleForm.daikuanjifen = Number('0'); 					this.ruleForm.zhanghudengji = '1级'; 					this.ruleForm.pingtaixinyong = '☆☆☆☆☆'; 				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.qiyebianhao = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.mima = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.qiyemingcheng = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.qiyedizhi = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.farenxingming = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.lianxifangshi = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.shenfenzhenghao = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.shenfenzhengzhao = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.yingyezhizhao = true;
						}
						if(localStorage.getItem('frontRole')=="平台管理员") {
							this.ro.daikuanjifen = true;
						}
						this.ro.zhanghudengji = true;
						this.ro.pingtaixinyong = true;
					}
				});
				this.zhanghudengjiOptions = "1级,2级,3级,4级,5级,6级,7级,8级,9级,10级".split(',')
				this.pingtaixinyongOptions = "☆☆☆☆☆,☆☆☆☆,☆☆☆,☆☆,☆".split(',')

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit()
					}, 300)
				}
			},

			// 多级联动参数
			// 多级联动参数
			info() {
				this.$http.get(`qiye/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				if(!this.ruleForm.id) {
					delete this.ruleForm.userid
				}
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}

						await this.$http.post(`qiye/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								await this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			shenfenzhengzhaoUploadChange(fileUrls) {
				this.ruleForm.shenfenzhengzhao = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
				this.$http.get("qiye/baidu/ocr?fileName="+fileUrls.substr(fileUrls.lastIndexOf("/")+1), {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm.shenfenzhenghao = res.data.data;
					}
				});
			},
			yingyezhizhaoUploadChange(fileUrls) {
				this.ruleForm.yingyezhizhao = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
			touxiangUploadChange(fileUrls) {
				this.ruleForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 10px calc((100% - 1200px)/2) 30px;
		margin: 0px auto;
		background: rgb(245, 245, 245);
		width: 100%;
		position: relative;
		.add-update-form {
			border-radius: 0px;
			padding: 40px 20% 20px 10%;
			background: #fff;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				padding: 0;
				margin: 0 0 20px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #333;
					font-weight: 500;
					width: 200px;
					font-size: 16px;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 200px;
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
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 0;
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
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #ddd;
					border-radius: 4px;
					padding: 0 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 0;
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
					border: 1px solid #ddd;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 0 10px;
					box-shadow: none;
					outline: none;
					color: rgba(85, 85, 127, 1.0);
					background: #eee;
					width: 100%;
					font-size: 14px;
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
					color: #666;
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
					color: #666;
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
					font-size: 16px;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #ddd;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: #666;
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 0;
					cursor: not-allowed;
					border-radius: 4px;
					padding: 12px;
					box-shadow: none;
					outline: none;
					color: rgba(85, 85, 127, 1.0);
					width: 100%;
					font-size: 16px;
					height: auto;
				}
				/deep/ .el-input__inner::placeholder {
					color: #123;
					font-size: 16px;
				}
				/deep/ textarea::placeholder {
					color: #123;
					font-size: 16px;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: none;
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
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
				.faceBtn {
					border: 0;
					cursor: pointer;
					padding: 0 10px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #157ED2;
					width: auto;
					height: 34px;
				}
				.faceBtn:hover {
					opacity: 0.7;
				}
				.upload-img {
					object-fit: cover;
					width: 120px;
					height: 120px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #157ED2;
					width: auto;
					height: 34px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 20px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 34px;
					border-radius: 4px;
					outline: none;
					background: #999;
					width: auto;
					height: 34px;
				}
				.unviewBtn:hover {
					opacity: 0.8;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 20px auto;
				width: 100%;
				text-align: center;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 4px;
					padding: 0 30px;
					margin: 0 20px 0 0;
					outline: none;
					background: #157ED2;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: rgba(255, 255, 255, 1);
					}
					.text {
						color: rgba(255, 255, 255, 1);
						font-size: 16px;
					}
				}
				.submitBtn:hover {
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
					padding: 0 15px;
					margin: 0 20px 0 0;
					display: inline-block;
					font-size: 16px;
					line-height: 40px;
					border-radius: 4px;
					outline: none;
					background: #999;
					width: auto;
					min-width: 100px;
					height: 40px;
					.icon {
						color: #fff;
						font-size: 18px;
					}
					.text {
						color: #fff;
						font-size: 16px;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
