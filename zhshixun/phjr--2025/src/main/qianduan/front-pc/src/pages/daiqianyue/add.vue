













<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="200px"
			>
			<el-form-item class="add-item" label="贷款编号" prop="daikuanbianhao">
				<el-input v-model="ruleForm.daikuanbianhao" 
					placeholder="贷款编号" clearable :readonly="ro.daikuanbianhao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="贷款项目" prop="daikuanxiangmu">
				<el-input v-model="ruleForm.daikuanxiangmu" 
					placeholder="贷款项目" clearable :readonly="ro.daikuanxiangmu"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="贷款图片" v-if="type!='cross' || (type=='cross' && !ro.daikuantupian)" prop="daikuantupian">
				<file-upload
					tip="点击上传贷款图片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:disabled="ro.daikuantupian"
					:fileUrls="ruleForm.daikuantupian?ruleForm.daikuantupian:''"
					@change="daikuantupianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="贷款图片" prop="daikuantupian">
				<img v-if="ruleForm.daikuantupian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.daikuantupian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.daikuantupian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="贷款期限(月)" prop="daikuanqixian">
				<el-input v-model.number="ruleForm.daikuanqixian" 
					placeholder="贷款期限(月)" clearable :readonly="ro.daikuanqixian"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="贷款利率" prop="daikuanlilv">
				<el-input v-model="ruleForm.daikuanlilv" 
					placeholder="贷款利率" clearable :readonly="ro.daikuanlilv"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="贷款金额" prop="daikuanjine">
				<el-input-number v-model="ruleForm.daikuanjine" placeholder="贷款金额" :disabled="ro.daikuanjine"></el-input-number>
			</el-form-item>
			<el-form-item class="add-item" label="签约材料" prop="qianyuecailiao">
				<file-upload
					tip="点击上传签约材料"
					action="file/upload"
					:limit="1"
					:type="3"
					:multiple="true"
					:disabled="ro.qianyuecailiao"
					:fileUrls="ruleForm.qianyuecailiao?ruleForm.qianyuecailiao:''"
					@change="qianyuecailiaoUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item"  label="签约状态" prop="qianyuezhuangtai">
				<el-select v-model="ruleForm.qianyuezhuangtai" placeholder="请选择签约状态" :disabled="ro.qianyuezhuangtai"  filterable>
					<el-option
						v-for="(item,index) in qianyuezhuangtaiOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="银行名称" prop="yinxingmingcheng">
				<el-input v-model="ruleForm.yinxingmingcheng" 
					placeholder="银行名称" clearable :readonly="ro.yinxingmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="企业名称" prop="qiyemingcheng">
				<el-input v-model="ruleForm.qiyemingcheng" 
					placeholder="企业名称" clearable :readonly="ro.qiyemingcheng"></el-input>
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
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					daikuanbianhao : false,
					daikuanxiangmu : false,
					daikuantupian : false,
					daikuanqixian : false,
					daikuanlilv : false,
					daikuanjine : false,
					qianyuecailiao : false,
					qianyuezhuangtai : false,
					yinxingzhanghao : false,
					yinxingmingcheng : false,
					qiyebianhao : false,
					qiyemingcheng : false,
					crossuserid : false,
					crossrefid : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					daikuanbianhao: '',
					daikuanxiangmu: '',
					daikuantupian: '',
					daikuanqixian: '',
					daikuanlilv: '',
					daikuanjine: '',
					qianyuecailiao: '',
					qianyuezhuangtai: '待签约' ,
					yinxingzhanghao: '',
					yinxingmingcheng: '',
					qiyebianhao: '',
					qiyemingcheng: '',
					crossuserid: '',
					crossrefid: '',
				},
				qianyuezhuangtaiOptions: [],

				rules: {
					daikuanbianhao: [
					],
					daikuanxiangmu: [
					],
					daikuantupian: [
					],
					daikuanqixian: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					daikuanlilv: [
					],
					daikuanjine: [
						{ validator: this.$validate.isNumber, trigger: 'blur' },
					],
					qianyuecailiao: [
						{ required: true, message: '签约材料不能为空', trigger: 'blur' },
					],
					qianyuezhuangtai: [
					],
					yinxingzhanghao: [
					],
					yinxingmingcheng: [
					],
					qiyebianhao: [
					],
					qiyemingcheng: [
					],
					crossuserid: [
					],
					crossrefid: [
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
						if(o=='daikuanbianhao'){
							this.ruleForm.daikuanbianhao = obj[o];
							this.ro.daikuanbianhao = true;
							continue;
						}
						if(o=='daikuanxiangmu'){
							this.ruleForm.daikuanxiangmu = obj[o];
							this.ro.daikuanxiangmu = true;
							continue;
						}
						if(o=='daikuantupian'){
							this.ruleForm.daikuantupian = obj[o]?obj[o].split(",")[0]:'';
							this.ro.daikuantupian = true;
							continue;
						}
						if(o=='daikuanqixian'){
							this.ruleForm.daikuanqixian = obj[o];
							this.ro.daikuanqixian = true;
							continue;
						}
						if(o=='daikuanlilv'){
							this.ruleForm.daikuanlilv = obj[o];
							this.ro.daikuanlilv = true;
							continue;
						}
						if(o=='daikuanjine'){
							this.ruleForm.daikuanjine = obj[o];
							this.ro.daikuanjine = true;
							continue;
						}
						if(o=='qianyuecailiao'){
							this.ruleForm.qianyuecailiao = obj[o];
							this.ro.qianyuecailiao = true;
							continue;
						}
						if(o=='qianyuezhuangtai'){
							this.ruleForm.qianyuezhuangtai = obj[o];
							this.ro.qianyuezhuangtai = true;
							continue;
						}
						if(o=='yinxingzhanghao'){
							this.ruleForm.yinxingzhanghao = obj[o];
							this.ro.yinxingzhanghao = true;
							continue;
						}
						if(o=='yinxingmingcheng'){
							this.ruleForm.yinxingmingcheng = obj[o];
							this.ro.yinxingmingcheng = true;
							continue;
						}
						if(o=='qiyebianhao'){
							this.ruleForm.qiyebianhao = obj[o];
							this.ro.qiyebianhao = true;
							continue;
						}
						if(o=='qiyemingcheng'){
							this.ruleForm.qiyemingcheng = obj[o];
							this.ro.qiyemingcheng = true;
							continue;
						}
						if(o=='crossuserid'){
							this.ruleForm.crossuserid = obj[o];
							this.ro.crossuserid = true;
							continue;
						}
						if(o=='crossrefid'){
							this.ruleForm.crossrefid = obj[o];
							this.ro.crossrefid = true;
							continue;
						}
					}
					this.ruleForm.qianyuezhuangtai = '待签约'; 				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
						this.ro.qianyuezhuangtai = true;
						if((json.yinxingzhanghao!=''&&json.yinxingzhanghao) || json.yinxingzhanghao==0){
							this.ruleForm.yinxingzhanghao = json.yinxingzhanghao;
							this.ro.yinxingzhanghao = true;
						}
						if((json.yinxingmingcheng!=''&&json.yinxingmingcheng) || json.yinxingmingcheng==0){
							this.ruleForm.yinxingmingcheng = json.yinxingmingcheng;
							this.ro.yinxingmingcheng = true;
						}
					}
				});
				this.qianyuezhuangtaiOptions = "已签约,待签约".split(',')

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
				this.$http.get(`daiqianyue/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				//更新跨表属性
				var crossuserid;
				var crossrefid;
				var crossoptnum;
				var finishNum = 0;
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
								else {
									crossuserid=Number(localStorage.getItem('frontUserid'));
									crossrefid=obj['id'];
									crossoptnum=localStorage.getItem('statusColumnName');
									crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
								}
							}
							if(crossrefid && crossuserid) {
								this.ruleForm.crossuserid=crossuserid;
								this.ruleForm.crossrefid=crossrefid;
								var params = {
									page: 1,
									limit: 10,
									crossuserid:crossuserid,
									crossrefid:crossrefid,
								}
								await this.$http.get('daiqianyue/list', {
									params: params
								}).then(res => {
									finishNum = res.data.data.total
								});
							}
							if(finishNum>=crossoptnum) {
								this.$message({
									message: localStorage.getItem('tips'),
									type: 'error',
									duration: 1500,
								});
								return false;
							}
						}

						await this.$http.post(`daiqianyue/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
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
			daikuantupianUploadChange(fileUrls) {
				this.ruleForm.daikuantupian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
			qianyuecailiaoUploadChange(fileUrls) {
				this.ruleForm.qianyuecailiao = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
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
