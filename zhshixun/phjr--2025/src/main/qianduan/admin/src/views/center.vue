<template>
	<div :style='{"padding":"30px"}'>
		<el-form
			:style='{"border":"0px solid #ddd","padding":"30px 60px 30px 30px","boxShadow":"inset 0px -2px 6px 0px  #497afa60","borderRadius":"0 0 10px 10px","flexWrap":"wrap","background":"#ffffff","display":"flex"}'
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			label-width="180px"
		>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='qiye'"  label="企业编号" prop="qiyebianhao">
					<el-input v-model="ruleForm.qiyebianhao" :readonly="ro.qiyebianhao" placeholder="企业编号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='qiye'"  label="企业名称" prop="qiyemingcheng">
					<el-input v-model="ruleForm.qiyemingcheng" :readonly="ro.qiyemingcheng" placeholder="企业名称" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='qiye'"  label="企业地址" prop="qiyedizhi">
					<el-input v-model="ruleForm.qiyedizhi" :readonly="ro.qiyedizhi" placeholder="企业地址" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='qiye'"  label="法人姓名" prop="farenxingming">
					<el-input v-model="ruleForm.farenxingming" :readonly="ro.farenxingming" placeholder="法人姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='qiye'"  label="联系方式" prop="lianxifangshi">
					<el-input v-model="ruleForm.lianxifangshi" :readonly="ro.lianxifangshi" placeholder="联系方式" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='qiye'"  label="身份证号" prop="shenfenzhenghao">
					<el-input v-model="ruleForm.shenfenzhenghao" :readonly="ro.shenfenzhenghao" placeholder="身份证号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='qiye'" label="身份证照" prop="shenfenzhengzhao">
					<file-upload
						tip="点击上传身份证照"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.shenfenzhengzhao?ruleForm.shenfenzhengzhao:''"
						@change="qiyeshenfenzhengzhaoUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='qiye'" label="营业执照" prop="yingyezhizhao">
					<file-upload
						tip="点击上传营业执照"
						action="file/upload"
						:limit="1"
						:type="3"
						:multiple="false"
						:fileUrls="ruleForm.yingyezhizhao?ruleForm.yingyezhizhao:''"
						@change="qiyeyingyezhizhaoUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='qiye'"  label="贷款积分" prop="daikuanjifen">
					<el-input v-model="ruleForm.daikuanjifen" :readonly="ro.daikuanjifen" placeholder="贷款积分" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='qiye'"  label="账户等级" prop="zhanghudengji">
					<el-select filterable v-model="ruleForm.zhanghudengji" :disabled="ro.zhanghudengji" placeholder="请选择账户等级">
						<el-option
							v-for="(item,index) in qiyezhanghudengjiOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='qiye'"  label="平台信用" prop="pingtaixinyong">
					<el-select filterable v-model="ruleForm.pingtaixinyong" :disabled="ro.pingtaixinyong" placeholder="请选择平台信用">
						<el-option
							v-for="(item,index) in qiyepingtaixinyongOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='qiye'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="qiyetouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yinxingguanliyuan'"  label="银行账号" prop="yinxingzhanghao">
					<el-input v-model="ruleForm.yinxingzhanghao" :readonly="ro.yinxingzhanghao" placeholder="银行账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yinxingguanliyuan'"  label="银行名称" prop="yinxingmingcheng">
					<el-input v-model="ruleForm.yinxingmingcheng" :readonly="ro.yinxingmingcheng" placeholder="银行名称" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yinxingguanliyuan'"  label="银行地址" prop="yinxingdizhi">
					<el-input v-model="ruleForm.yinxingdizhi" :readonly="ro.yinxingdizhi" placeholder="银行地址" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yinxingguanliyuan'"  label="负责人" prop="fuzeren">
					<el-input v-model="ruleForm.fuzeren" :readonly="ro.fuzeren" placeholder="负责人" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='yinxingguanliyuan'"  label="联系方式" prop="lianxifangshi">
					<el-input v-model="ruleForm.lianxifangshi" :readonly="ro.lianxifangshi" placeholder="联系方式" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='yinxingguanliyuan'" label="资质文件" prop="zizhiwenjian">
					<file-upload
						tip="点击上传资质文件"
						action="file/upload"
						:limit="1"
						:type="3"
						:multiple="false"
						:fileUrls="ruleForm.zizhiwenjian?ruleForm.zizhiwenjian:''"
						@change="yinxingguanliyuanzizhiwenjianUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='yinxingguanliyuan'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="yinxingguanliyuantouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='users'"  label="用户名" prop="username">
					<el-input v-model="ruleForm.username" :readonly="ro.username" placeholder="用户名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='users'" label="头像" prop="image">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.image?ruleForm.image:''"
						@change="usersimageUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='users'"  label="角色" prop="role">
					<el-input v-model="ruleForm.role" :readonly="ro.role" placeholder="角色" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='fengkongguanliyuan'"  label="管理员账号" prop="guanliyuanzhanghao">
					<el-input v-model="ruleForm.guanliyuanzhanghao" :readonly="ro.guanliyuanzhanghao" placeholder="管理员账号" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='fengkongguanliyuan'"  label="管理员姓名" prop="guanliyuanxingming">
					<el-input v-model="ruleForm.guanliyuanxingming" :readonly="ro.guanliyuanxingming" placeholder="管理员姓名" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='fengkongguanliyuan'"  label="性别" prop="xingbie">
					<el-select filterable v-model="ruleForm.xingbie" :disabled="ro.xingbie" placeholder="请选择性别">
						<el-option
							v-for="(item,index) in fengkongguanliyuanxingbieOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}'   v-if="flag=='fengkongguanliyuan'"  label="手机" prop="shouji">
					<el-input v-model="ruleForm.shouji" :readonly="ro.shouji" placeholder="手机" clearable></el-input>
				</el-form-item>
				<el-form-item :style='{"width":"48%","margin":"0 0 20px 0"}' v-if="flag=='fengkongguanliyuan'" label="头像" prop="touxiang">
					<file-upload
						tip="点击上传头像"
						action="file/upload"
						:limit="1"
						:multiple="false"
						:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
						@change="fengkongguanliyuantouxiangUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item :style='{"width":"100%","margin":"10px auto","justifyContent":"flex-start","display":"flex"}'>
					<el-button class="btn3" type="primary" @click="onUpdateHandler">
						<span class="icon iconfont icon-queren15"></span>
						保存
					</el-button>
				</el-form-item>
		</el-form>
	</div>
</template>
<script>
// 校验引入
	import { 
		isIntNumer,
		isMobile,
		checkIdCard,
	} from "@/utils/validate";

	export default {
		data() {
			return {
				ruleForm: {},
				flag: '',
				usersFlag: false,
				qiyezhanghudengjiOptions: [],
				qiyepingtaixinyongOptions: [],
				fengkongguanliyuanxingbieOptions: [],
			};
		},
		mounted() {
			var table = this.$storage.get("sessionTable");
			this.flag = table;
			this.$http({
				url: `${this.$storage.get("sessionTable")}/session`,
				method: "get"
			}).then(({ data }) => {
				if (data && data.code === 0) {
					if(table == 'qiye') {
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
					if(table == 'yinxingguanliyuan') {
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
					if(table == 'users') {
						this.ro = {
							username: false,
							password: false,
							image: false,
							role: false,
						}
					}
					if(table == 'fengkongguanliyuan') {
						this.ro = {
							guanliyuanzhanghao: false,
							mima: false,
							guanliyuanxingming: false,
							xingbie: false,
							shouji: false,
							touxiang: false,
						}
					}

					this.ruleForm = data.data;
				} else {
					this.$message.error(data.msg);
				}
			});
			this.qiyezhanghudengjiOptions = "1级,2级,3级,4级,5级,6级,7级,8级,9级,10级".split(',')
			this.qiyepingtaixinyongOptions = "☆☆☆☆☆,☆☆☆☆,☆☆☆,☆☆,☆".split(',')
			this.fengkongguanliyuanxingbieOptions = "男,女".split(',')
		},
		methods: {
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
			usersimageUploadChange(fileUrls) {
				this.ruleForm.image = fileUrls;
			},
			onUpdateHandler() {
				if((!this.ruleForm.qiyebianhao)&& 'qiye'==this.flag){
					this.$message.error('企业编号不能为空');
					return
				}
				if((!this.ruleForm.mima)&& 'qiye'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if((!this.ruleForm.qiyemingcheng)&& 'qiye'==this.flag){
					this.$message.error('企业名称不能为空');
					return
				}
				if((!this.ruleForm.qiyedizhi)&& 'qiye'==this.flag){
					this.$message.error('企业地址不能为空');
					return
				}
				if((!this.ruleForm.farenxingming)&& 'qiye'==this.flag){
					this.$message.error('法人姓名不能为空');
					return
				}
				if((!this.ruleForm.lianxifangshi)&& 'qiye'==this.flag){
					this.$message.error('联系方式不能为空');
					return
				}
				if('qiye' ==this.flag && this.ruleForm.lianxifangshi&&(!isMobile(this.ruleForm.lianxifangshi))){
					this.$message.error(`联系方式应输入手机格式`);
					return
				}
				if('qiye' ==this.flag && this.ruleForm.shenfenzhenghao&&(!checkIdCard(this.ruleForm.shenfenzhenghao))){
					this.$message.error(`身份证号应输入身份证格式`);
					return
				}
				if(this.ruleForm.shenfenzhengzhao!=null) {
					this.ruleForm.shenfenzhengzhao = this.ruleForm.shenfenzhengzhao.replace(new RegExp(this.$base.url,"g"),"");
				}
				if((!this.ruleForm.yingyezhizhao)&& 'qiye'==this.flag){
					this.$message.error('营业执照不能为空');
					return
				}
				if(this.ruleForm.yingyezhizhao!=null) {
					this.ruleForm.yingyezhizhao = this.ruleForm.yingyezhizhao.replace(new RegExp(this.$base.url,"g"),"");
				}
				if('qiye' ==this.flag && this.ruleForm.daikuanjifen&&(!isIntNumer(this.ruleForm.daikuanjifen))){
					this.$message.error(`贷款积分应输入整数`);
					return
				}
				if(this.ruleForm.touxiang!=null) {
					this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
				}
				if((!this.ruleForm.yinxingzhanghao)&& 'yinxingguanliyuan'==this.flag){
					this.$message.error('银行账号不能为空');
					return
				}
				if((!this.ruleForm.mima)&& 'yinxingguanliyuan'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if((!this.ruleForm.yinxingmingcheng)&& 'yinxingguanliyuan'==this.flag){
					this.$message.error('银行名称不能为空');
					return
				}
				if((!this.ruleForm.fuzeren)&& 'yinxingguanliyuan'==this.flag){
					this.$message.error('负责人不能为空');
					return
				}
				if((!this.ruleForm.lianxifangshi)&& 'yinxingguanliyuan'==this.flag){
					this.$message.error('联系方式不能为空');
					return
				}
				if('yinxingguanliyuan' ==this.flag && this.ruleForm.lianxifangshi&&(!isMobile(this.ruleForm.lianxifangshi))){
					this.$message.error(`联系方式应输入手机格式`);
					return
				}
				if((!this.ruleForm.zizhiwenjian)&& 'yinxingguanliyuan'==this.flag){
					this.$message.error('资质文件不能为空');
					return
				}
				if(this.ruleForm.zizhiwenjian!=null) {
					this.ruleForm.zizhiwenjian = this.ruleForm.zizhiwenjian.replace(new RegExp(this.$base.url,"g"),"");
				}
				if(this.ruleForm.touxiang!=null) {
					this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
				}
				if((!this.ruleForm.username)&& 'users'==this.flag){
					this.$message.error('用户名不能为空');
					return
				}
				if((!this.ruleForm.password)&& 'users'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if(this.ruleForm.image!=null) {
					this.ruleForm.image = this.ruleForm.image.replace(new RegExp(this.$base.url,"g"),"");
				}
				if((!this.ruleForm.guanliyuanzhanghao)&& 'fengkongguanliyuan'==this.flag){
					this.$message.error('管理员账号不能为空');
					return
				}
				if((!this.ruleForm.mima)&& 'fengkongguanliyuan'==this.flag){
					this.$message.error('密码不能为空');
					return
				}
				if((!this.ruleForm.guanliyuanxingming)&& 'fengkongguanliyuan'==this.flag){
					this.$message.error('管理员姓名不能为空');
					return
				}
				if((!this.ruleForm.xingbie)&& 'fengkongguanliyuan'==this.flag){
					this.$message.error('性别不能为空');
					return
				}
				if((!this.ruleForm.shouji)&& 'fengkongguanliyuan'==this.flag){
					this.$message.error('手机不能为空');
					return
				}
				if('fengkongguanliyuan' ==this.flag && this.ruleForm.shouji&&(!isMobile(this.ruleForm.shouji))){
					this.$message.error(`手机应输入手机格式`);
					return
				}
				if(this.ruleForm.touxiang!=null) {
					this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
				}
				this.$http({
					url: `${this.$storage.get("sessionTable")}/update`,
					method: "post",
					data: this.ruleForm
				}).then(({ data }) => {
					if (data && data.code === 0) {
							if(this.flag == 'qiye') {
								this.$storage.set('headportrait',this.ruleForm.touxiang)
							}
							if(this.flag == 'yinxingguanliyuan') {
								this.$storage.set('headportrait',this.ruleForm.touxiang)
							}
							if(this.flag == 'fengkongguanliyuan') {
								this.$storage.set('headportrait',this.ruleForm.touxiang)
							}
						this.$message({
							message: "修改信息成功",
							type: "success",
							duration: 1500,
							onClose: () => {
								window.location.reload();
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
	.el-date-editor.el-input {
		width: auto;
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
	
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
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
	
	.add-update-preview .btn3 {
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
	
	.add-update-preview .btn3:hover {
				opacity: 0.8;
			}
	.editor>.avatar-uploader {
		line-height: 0;
		height: 0;
	}
</style>
