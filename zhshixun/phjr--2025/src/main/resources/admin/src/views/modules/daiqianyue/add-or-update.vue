













<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'"  label="贷款编号" prop="daikuanbianhao" >
					<el-input v-model="ruleForm.daikuanbianhao" placeholder="贷款编号" clearable  :readonly="ro.daikuanbianhao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="贷款编号" prop="daikuanbianhao" >
					<el-input v-model="ruleForm.daikuanbianhao" placeholder="贷款编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="贷款项目" prop="daikuanxiangmu" >
					<el-input v-model="ruleForm.daikuanxiangmu" placeholder="贷款项目" clearable  :readonly="ro.daikuanxiangmu"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="贷款项目" prop="daikuanxiangmu" >
					<el-input v-model="ruleForm.daikuanxiangmu" placeholder="贷款项目" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.daikuantupian" label="贷款图片" prop="daikuantupian" >
					<file-upload
						tip="点击上传贷款图片"
						action="file/upload"
						:limit="3"
						:disabled="ro.daikuantupian"
						:multiple="true"
						:fileUrls="ruleForm.daikuantupian?ruleForm.daikuantupian:''"
						@change="daikuantupianUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.daikuantupian" label="贷款图片" prop="daikuantupian" >
					<img v-if="ruleForm.daikuantupian.substring(0,4)=='http'&&ruleForm.daikuantupian.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.daikuantupian" width="100" height="100">
					<img v-else-if="ruleForm.daikuantupian.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.daikuantupian.split(',')[0]" width="100" height="100">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.daikuantupian.split(',')" :src="$base.url+item" width="100" height="100">
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="贷款期限(月)" prop="daikuanqixian" >
					<el-input v-model.number="ruleForm.daikuanqixian" placeholder="贷款期限(月)" clearable  :readonly="ro.daikuanqixian"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="贷款期限(月)" prop="daikuanqixian" >
					<el-input v-model="ruleForm.daikuanqixian" placeholder="贷款期限(月)" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="贷款利率" prop="daikuanlilv" >
					<el-input v-model="ruleForm.daikuanlilv" placeholder="贷款利率" clearable  :readonly="ro.daikuanlilv"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="贷款利率" prop="daikuanlilv" >
					<el-input v-model="ruleForm.daikuanlilv" placeholder="贷款利率" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="贷款金额" prop="daikuanjine" >
					<el-input-number v-model="ruleForm.daikuanjine" placeholder="贷款金额" :disabled="ro.daikuanjine"></el-input-number>
				</el-form-item>
				<el-form-item v-else class="input" label="贷款金额" prop="daikuanjine" >
					<el-input v-model="ruleForm.daikuanjine" placeholder="贷款金额" readonly></el-input>
				</el-form-item>
				<el-form-item class="fileupload" v-if="type!='info'&& !ro.qianyuecailiao" label="签约材料" prop="qianyuecailiao" >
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
				<el-form-item v-else-if="ruleForm.qianyuecailiao" label="签约材料" prop="qianyuecailiao" >
					<el-button class="downBtn" type="text" size="small" @click="download($base.url+ruleForm.qianyuecailiao)">
						<span class="icon iconfont icon-xiazai7"></span>
						下载
					</el-button>
				</el-form-item>
				<el-form-item v-else-if="!ruleForm.qianyuecailiao" label="签约材料" prop="qianyuecailiao" >
					<el-button class="unBtn" type="text" size="small">
						<span class="icon iconfont icon-jubao"></span>
						暂无
					</el-button>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="签约状态" prop="qianyuezhuangtai" >
					<el-select :disabled="ro.qianyuezhuangtai" v-model="ruleForm.qianyuezhuangtai" placeholder="请选择签约状态"  filterable>
						<el-option
							v-for="(item,index) in qianyuezhuangtaiOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="签约状态" prop="qianyuezhuangtai" >
					<el-input v-model="ruleForm.qianyuezhuangtai"
						placeholder="签约状态" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="银行账号" prop="yinxingzhanghao" style="display:none">
					<el-input v-model="ruleForm.yinxingzhanghao" placeholder="银行账号" clearable  :readonly="ro.yinxingzhanghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="银行账号" prop="yinxingzhanghao" style="display:none">
					<el-input v-model="ruleForm.yinxingzhanghao" placeholder="银行账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="银行名称" prop="yinxingmingcheng" >
					<el-input v-model="ruleForm.yinxingmingcheng" placeholder="银行名称" clearable  :readonly="ro.yinxingmingcheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="银行名称" prop="yinxingmingcheng" >
					<el-input v-model="ruleForm.yinxingmingcheng" placeholder="银行名称" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="企业编号" prop="qiyebianhao" style="display:none">
					<el-input v-model="ruleForm.qiyebianhao" placeholder="企业编号" clearable  :readonly="ro.qiyebianhao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="企业编号" prop="qiyebianhao" style="display:none">
					<el-input v-model="ruleForm.qiyebianhao" placeholder="企业编号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="企业名称" prop="qiyemingcheng" >
					<el-input v-model="ruleForm.qiyemingcheng" placeholder="企业名称" clearable  :readonly="ro.qiyemingcheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="企业名称" prop="qiyemingcheng" >
					<el-input v-model="ruleForm.qiyemingcheng" placeholder="企业名称" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-queren15"></span>
					保存
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-guanbi2"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-fanhui13"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	import { 
		isNumber,
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isNumber(value)) {
					callback(new Error("请输入数字"));
				} else {
					callback();
				}
			};
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("请输入整数"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				type: '',
			
			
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
			
				ruleForm: {
					daikuanbianhao: '',
					daikuanxiangmu: '',
					daikuantupian: '',
					daikuanqixian: '',
					daikuanlilv: '',
					daikuanjine: '',
					qianyuecailiao: '',
					qianyuezhuangtai: '待签约',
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
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					daikuanlilv: [
					],
					daikuanjine: [
						{ validator: validateNumber, trigger: 'blur' },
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
			};
		},
		props: ["parent"],
		computed: {
			sessionForm() {
				return JSON.parse(this.$storage.getObj('userForm'))
			},
			sessionTable() {
				return this.$storage.get('sessionTable')
			},



		},
		components: {
		},
		created() {
		},
		methods: {
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type ) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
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
							this.ruleForm.daikuantupian = obj[o];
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
					this.ruleForm.qianyuezhuangtai = '待签约'; 				}
				// 获取用户信息
				this.$http({
					url: `${this.sessionTable}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						if(this.sessionTable!="users") {
							this.ro.qianyuezhuangtai = true;
						}
						if(((json.yinxingzhanghao!=''&&json.yinxingzhanghao) || json.yinxingzhanghao==0) && this.sessionTable!="users"){
							this.ruleForm.yinxingzhanghao = json.yinxingzhanghao
							this.ro.yinxingzhanghao = true;
						}
						if(((json.yinxingmingcheng!=''&&json.yinxingmingcheng) || json.yinxingmingcheng==0) && this.sessionTable!="users"){
							this.ruleForm.yinxingmingcheng = json.yinxingmingcheng
							this.ro.yinxingmingcheng = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.qianyuezhuangtaiOptions = "已签约,待签约".split(',')
			
			},
			// 多级联动参数

			info(id) {
				this.$http({
					url: `daiqianyue/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					if(this.ruleForm.daikuantupian!=null) {
						this.ruleForm.daikuantupian = this.ruleForm.daikuantupian.replace(new RegExp(this.$base.url,"g"),"");
					}
					if(this.ruleForm.qianyuecailiao!=null) {
						this.ruleForm.qianyuecailiao = this.ruleForm.qianyuecailiao.replace(new RegExp(this.$base.url,"g"),"");
					}
					var objcross = this.$storage.getObj('crossObj');
					//更新跨表属性
					var crossuserid;
					var crossrefid;
					var crossoptnum;
					var finishNum = 0;
					if(!this.ruleForm.id) {
						delete this.ruleForm.userid
					}
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
									}
									else {
										crossuserid=this.$storage.get('userid');
										crossrefid=obj['id'];
										crossoptnum=this.$storage.get('statusColumnName');
										crossoptnum=crossoptnum.replace(/\[/,"").replace(/\]/,"");
									}
								}
								if(crossrefid && crossuserid) {
									this.ruleForm.crossuserid = crossuserid;
									this.ruleForm.crossrefid = crossrefid;
									let params = { 
										page: 1, 
										limit: 10, 
										crossuserid:this.ruleForm.crossuserid,
										crossrefid:this.ruleForm.crossrefid,
									} 
									await this.$http({ 
										url: "daiqianyue/page", 
										method: "get", 
										params: params 
									}).then(({ 
										data 
									}) => { 
										if (data && data.code === 0) {
											finishNum = data.data.total
										}
									})
								}
								if(finishNum>=crossoptnum) {
									this.$message.error(this.$storage.get('tips'));
									return false;
								}
							}
							await this.$http({
								url: `daiqianyue/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.daiqianyueCrossAddOrUpdateFlag = false;
											this.parent.search();
										}
									});
								} else {
									this.$message.error(data.msg);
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
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.daiqianyueCrossAddOrUpdateFlag = false;
			},
			daikuantupianUploadChange(fileUrls) {
				this.ruleForm.daikuantupian = fileUrls;
			},
			qianyuecailiaoUploadChange(fileUrls) {
				this.ruleForm.qianyuecailiao = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		padding: 0 30px 30px;
	}
	.add-update-preview {
		border: 0px solid #ddd;
		border-radius: 0 0 10px 10px;
		padding: 30px 60px 30px 30px;
		box-shadow: inset 0px -2px 6px 0px  #497afa60;
		background: #ffffff;
		display: flex;
		flex-wrap: wrap;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		margin: 0 0 20px 0;
		width: 48%;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/ .el-form-item.editorBox {
		margin: 0 0 20px 0;
		width: 100%;
	}
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		font-weight: 500;
		width: 180px;
		font-size: 14px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__content {
		margin: 0;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor {
		max-width: 100% !important;
		width: 100%;
		height: auto;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-toolbar {
		border-radius: 6px 6px 0 0;
		box-shadow: inset 0px 2px 3px 0px  #497afa50;
		background: none;
		border-color: #e0e6ff;
		border-width: 0 0 1px;
		border-style: solid;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container {
		border: none;
		border-radius: 0 0 6px 6px;
		box-shadow: inset 0px -2px 3px 0px  #497afa50;
		background: none;
		min-height: 200px;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container .ql-blank::before {
		color: #999;
	}
	
	.add-update-preview /deep/ .el-form-item.textBox {
		margin: 0 0 20px 0;
		width: 100%;
	}
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/.el-form-item.textBox span.text {
		padding: 0;
		color: #666;
		font-weight: 500;
		display: inline-block;
		font-size: 16px;
		line-height: 40px;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border-radius: 6px;
		padding: 0 12px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		border-color: #e1e1e1;
		border-width: 0 0 0px;
		border-style: solid;
		height: 40px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border: 0px solid #ddd;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #999;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border-radius: 6px;
		padding: 0 12px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		border-color: #e1e1e1;
		border-width: 0 0 0px;
		border-style: solid;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border: 0px solid #ddd;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #999;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border-radius: 6px;
		padding: 0 10px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		border-color: #e1e1e1;
		border-width: 0 0 0px;
		border-style: solid;
		height: 40px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 10px;
		box-shadow: none;
		outline: none;
		color: #999;
		background: #f8f8f8;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border-radius: 6px;
		padding: 0 10px 0 30px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		border-color: #e1e1e1;
		border-width: 0 0 1px;
		border-style: solid;
		height: 40px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 10px 0 30px;
		box-shadow: none;
		outline: none;
		color: #999;
		background: #f8f8f8;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .viewBtn {
		border: 1px solid #497afa50;
		cursor: pointer;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #497afa;
		background: #fff;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 1px solid #497afa50;
		cursor: pointer;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #497afa;
		background: #fff;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 0px solid #ff7f0050;
		cursor: pointer;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #333;
		background: #eee;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border: 0px solid #e1e1e1;
		cursor: pointer;
		border-radius: 6px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		color: #5893FA;
		width: 100px;
		font-size: 26px;
		line-height: 100px;
		text-align: center;
		height: 100px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border: 0px solid #e1e1e1;
		cursor: pointer;
		border-radius: 6px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		color: #5893FA;
		width: 100px;
		font-size: 26px;
		line-height: 100px;
		text-align: center;
		height: 100px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border: 0px solid #e1e1e1;
		cursor: pointer;
		border-radius: 6px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		color: #5893FA;
		width: 100px;
		font-size: 26px;
		line-height: 100px;
		text-align: center;
		height: 100px;
	}
	.add-update-preview /deep/ .el-upload__tip {
		color: #666;
		font-size: 15px;
	}
	.add-update-preview /deep/ .el-form-item.fileupload {
		margin: 0 0 20px 0;
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-upload-dragger {
		border: 0px dashed #d9d9d9;
		cursor: pointer;
		background-color: #fff;
		border-radius: 6px;
		padding: 5px 40px 20px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		overflow: hidden;
		width: auto;
		box-sizing: border-box;
		text-align: center;
		height: auto;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-icon-upload {
		margin: 0;
		color: #497afa;
		font-size: 48px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text {
		color: #666;
		textalign: center;
		fontsize: 14px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text em {
		fontstyle: normal;
		color: #497afa;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border-radius: 6px;
		padding: 12px;
		box-shadow: inset 0px 2px 3px 0px  #497afa30,inset 0px 0px 3px 0px  #497afa50;
		outline: none;
		color: #666;
		width: 100%;
		font-size: 16px;
		border-color: #e1e1e1;
		border-width: 0 0 0px;
		border-style: solid;
		height: auto;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 12px;
		box-shadow: none;
		outline: none;
		color: #666;
		width: 100%;
		font-size: 16px;
		height: auto;
	}
	.add-update-preview /deep/ .el-form-item.btn {
		margin: 10px auto;
		display: flex;
		width: 100%;
		justify-content: flex-start;
		.btn1 {
			border: 1px solid #497afa50;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 30px;
			margin: 4px;
			outline: none;
			color: #497afa;
			background: #fff;
			width: auto;
			font-size: 16px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 1px solid #6ad2ff50;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #3e97bd;
			background: #fff;
			width: auto;
			font-size: 16px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #fff;
			background: #497afa;
			width: auto;
			font-size: 16px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 1px solid #e0e6ff;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 30px;
			margin: 4px;
			outline: none;
			color: #6f85bc;
			background: #fff;
			width: auto;
			font-size: 16px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #333;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 1px solid #ddd;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 30px;
			margin: 4px;
			outline: none;
			color: #666;
			background: #eee;
			width: auto;
			font-size: 16px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 180px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
</style>
