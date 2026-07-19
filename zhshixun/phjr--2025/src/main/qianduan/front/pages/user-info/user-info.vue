<template>
<view class="content">
	<view class="box" :style='{"minHeight":"100vh","width":"100%","padding":"24rpx","position":"relative","background":"#fff","height":"auto"}'>
		<view :style='{"width":"100%","padding":"0","background":"none","display":"block","height":"auto"}'>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>企业编号</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.qiyebianhao"  v-model="ruleForm.qiyebianhao" placeholder="企业编号"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>企业名称</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.qiyemingcheng"  v-model="ruleForm.qiyemingcheng" placeholder="企业名称"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>企业地址</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.qiyedizhi"  v-model="ruleForm.qiyedizhi" placeholder="企业地址"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>法人姓名</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.farenxingming"  v-model="ruleForm.farenxingming" placeholder="法人姓名"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>联系方式</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.lianxifangshi"  v-model="ruleForm.lianxifangshi" placeholder="联系方式"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>身份证号</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.shenfenzhenghao"  v-model="ruleForm.shenfenzhenghao" placeholder="身份证号"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" @tap="qiyeshenfenzhengzhaoTap" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>身份证照</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.shenfenzhengzhao" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.shenfenzhengzhao" mode=""></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" @tap="qiyeyingyezhizhaoTap" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>营业执照</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' v-if="ruleForm.yingyezhizhao" v-model="ruleForm.yingyezhizhao" placeholder="营业执照"></input>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>贷款积分</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.daikuanjifen"  v-model="ruleForm.daikuanjifen" placeholder="贷款积分"></input>
			</view>
			<view v-if="tableName=='qiye'" :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}' class="title">账户等级</view>
				<picker :style='{"width":"100%","flex":"1","height":"auto"}' :disabled="ro.zhanghudengji" @change="qiyezhanghudengjiChange" :value="qiyezhanghudengjiIndex" :range="qiyezhanghudengjiOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#174add"}' class="uni-input picker-select-input">{{ruleForm.zhanghudengji?ruleForm.zhanghudengji:"请选择账户等级"}}</view>
				</picker>
			</view>
			<view v-if="tableName=='qiye'" :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}' class="title">平台信用</view>
				<picker :style='{"width":"100%","flex":"1","height":"auto"}' :disabled="ro.pingtaixinyong" @change="qiyepingtaixinyongChange" :value="qiyepingtaixinyongIndex" :range="qiyepingtaixinyongOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#174add"}' class="uni-input picker-select-input">{{ruleForm.pingtaixinyong?ruleForm.pingtaixinyong:"请选择平台信用"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='qiye'" @tap="qiyetouxiangTap" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>头像</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.touxiang" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>银行账号</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.yinxingzhanghao"  v-model="ruleForm.yinxingzhanghao" placeholder="银行账号"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>银行名称</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.yinxingmingcheng"  v-model="ruleForm.yinxingmingcheng" placeholder="银行名称"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>银行地址</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.yinxingdizhi"  v-model="ruleForm.yinxingdizhi" placeholder="银行地址"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>负责人</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.fuzeren"  v-model="ruleForm.fuzeren" placeholder="负责人"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>联系方式</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.lianxifangshi"  v-model="ruleForm.lianxifangshi" placeholder="联系方式"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" @tap="yinxingguanliyuanzizhiwenjianTap" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>资质文件</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' v-if="ruleForm.zizhiwenjian" v-model="ruleForm.zizhiwenjian" placeholder="资质文件"></input>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='yinxingguanliyuan'" @tap="yinxingguanliyuantouxiangTap" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>头像</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.touxiang" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='users'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>用户名</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.username"  v-model="ruleForm.username" placeholder="用户名"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='users'" @tap="usersimageTap" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>头像</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.image" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.image" mode=""></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='users'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>角色</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.role"  v-model="ruleForm.role" placeholder="角色"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='fengkongguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>管理员账号</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.guanliyuanzhanghao"  v-model="ruleForm.guanliyuanzhanghao" placeholder="管理员账号"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='fengkongguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>管理员姓名</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.guanliyuanxingming"  v-model="ruleForm.guanliyuanxingming" placeholder="管理员姓名"></input>
			</view>
			<view v-if="tableName=='fengkongguanliyuan'" :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' class=" select">
				<view :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}' class="title">性别</view>
				<picker :style='{"width":"100%","flex":"1","height":"auto"}' :disabled="ro.xingbie" @change="fengkongguanliyuanxingbieChange" :value="fengkongguanliyuanxingbieIndex" :range="fengkongguanliyuanxingbieOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"30rpx","color":"#174add"}' class="uni-input picker-select-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
				</picker>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='fengkongguanliyuan'" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>手机</view>
				<input :style='{"border":"0","padding":"0px 24rpx","margin":"0px","color":"rgb(0, 0, 0)","borderRadius":"8rpx","flex":"1","background":"rgba(255, 255, 255, 0)","fontSize":"30rpx","height":"80rpx"}' :disabled="ro.shouji"  v-model="ruleForm.shouji" placeholder="手机"></input>
			</view>
			<view :style='{"padding":"12rpx 40rpx","margin":"0 0 40rpx 0","borderColor":"#1ccb96","alignItems":"center","borderRadius":"20rpx","borderWidth":"0px 0","background":"#f5f5f5","display":"flex","width":"100%","borderStyle":"solid","height":"auto"}' v-if="tableName=='fengkongguanliyuan'" @tap="fengkongguanliyuantouxiangTap" class="">
				<view class="title" :style='{"padding":"0 12rpx 0 0","whiteSpace":"nowrap","color":"#333","textAlign":"right","width":"auto","lineHeight":"80rpx","fontSize":"30rpx"}'>头像</view>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-if="ruleForm.touxiang" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"80rpx","borderRadius":"100%","objectFit":"cover","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"padding":"0","margin":"40rpx 0 0","flexDirection":"column","display":"flex","width":"100%","justifyContent":"center","height":"auto"}' class="btn">
				<button @tap="update()" class="cu-btn lg" :style='{"border":"0","padding":"0px","margin":"0 0 40rpx","color":"rgb(255, 255, 255)","borderRadius":"16rpx","background":"#333333","width":"100%","lineHeight":"96rpx","fontSize":"30rpx","height":"96rpx"}'>保存</button>
				<button @tap="logout()" class="cu-btn lg" :style='{"border":"0px solid #1ccb96","padding":"0px","margin":"0 0 40rpx","color":"#999","borderRadius":"16rpx","background":"#e7e7e7","width":"100%","lineHeight":"96rpx","fontSize":"30rpx","height":"96rpx"}'>退出登录</button>
			</view>
		</view>
	</view>
</view>
</template>

<script>

	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				ruleForm: {
				},
				tableName:"",
				ro: {},
				qiyezhanghudengjiOptions: [],
				qiyezhanghudengjiIndex: 0,
				qiyepingtaixinyongOptions: [],
				qiyepingtaixinyongIndex: 0,
				fengkongguanliyuanxingbieOptions: [],
				fengkongguanliyuanxingbieIndex: 0,
			}
		},
		components: {
			multipleSelect,
			xiaEditor
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			}
		},
		async onLoad() {
			let table = uni.getStorageSync("nowTable");
			let that = this
			let res = {}
			this.tableName = table;
			this.getSession()
			if(this.tableName=='qiye'){
				// 自定义下拉框值
				this.qiyezhanghudengjiOptions = "1级,2级,3级,4级,5级,6级,7级,8级,9级,10级".split(',');
				this.qiyezhanghudengjiOptions.forEach((item, index) => {
					if(item==this.ruleForm.zhanghudengji) {
						this.qiyezhanghudengjiIndex = index;
					}
				});
				// 自定义下拉框值
				this.qiyepingtaixinyongOptions = "☆☆☆☆☆,☆☆☆☆,☆☆☆,☆☆,☆".split(',');
				this.qiyepingtaixinyongOptions.forEach((item, index) => {
					if(item==this.ruleForm.pingtaixinyong) {
						this.qiyepingtaixinyongIndex = index;
					}
				});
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
			if(this.tableName=='yinxingguanliyuan'){
				this.ro = {
					yinxingzhanghao: true,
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
				this.ro = {
					username: true,
					password: false,
					image: false,
					role: false,
				}
			}
			if(this.tableName=='fengkongguanliyuan'){
				// 自定义下拉框值
				this.fengkongguanliyuanxingbieOptions = "男,女".split(',');
				this.fengkongguanliyuanxingbieOptions.forEach((item, index) => {
					if(item==this.ruleForm.xingbie) {
						this.fengkongguanliyuanxingbieIndex = index;
					}
				});
				this.ro = {
					guanliyuanzhanghao: true,
					mima: false,
					guanliyuanxingming: false,
					xingbie: false,
					shouji: false,
					touxiang: false,
				}
			}
			this.styleChange()
			this.$forceUpdate()
		},
		methods: {
			async getSession(){
				let res = await this.$api.session(this.tableName)
				this.ruleForm = res.data;
				uni.setStorageSync('userSession',JSON.stringify(res.data))
			},
			qiyeshenfenzhengzhaoTap() {
				if(this.ro.shenfenzhengzhao){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.shenfenzhengzhao = 'upload/' + res.file;
					_this.baiduOcr(res.file);
					_this.$forceUpdate();
				});
			},
			async baiduOcr(fileName) {
				let res = await this.$api.baiduIdentify(`qiye`, 'ocr', fileName);
				this.ruleForm.shenfenzhenghao = res.data;
			},
			qiyeyingyezhizhaoTap() {
				if(this.ro.yingyezhizhao){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.yingyezhizhao = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			// 下拉变化
			qiyezhanghudengjiChange(e) {
				this.qiyezhanghudengjiIndex = e.target.value
				this.ruleForm.zhanghudengji = this.qiyezhanghudengjiOptions[this.qiyezhanghudengjiIndex]
			},
			// 下拉变化
			qiyepingtaixinyongChange(e) {
				this.qiyepingtaixinyongIndex = e.target.value
				this.ruleForm.pingtaixinyong = this.qiyepingtaixinyongOptions[this.qiyepingtaixinyongIndex]
			},
			qiyetouxiangTap() {
				if(this.ro.touxiang){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			yinxingguanliyuanzizhiwenjianTap() {
				if(this.ro.zizhiwenjian){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.zizhiwenjian = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			yinxingguanliyuantouxiangTap() {
				if(this.ro.touxiang){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			usersimageTap() {
				if(this.ro.image){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.image = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			// 下拉变化
			fengkongguanliyuanxingbieChange(e) {
				this.fengkongguanliyuanxingbieIndex = e.target.value
				this.ruleForm.xingbie = this.fengkongguanliyuanxingbieOptions[this.fengkongguanliyuanxingbieIndex]
			},
			fengkongguanliyuantouxiangTap() {
				if(this.ro.touxiang){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},

			toggleTab(str,str1) {
				if(this.ro[str1]){
					return false
				}
				this.$refs[str + str1].show();
			},

			styleChange() {
				this.$nextTick(()=>{
					// document.querySelectorAll('. .uni-input-input').forEach(el=>{
					//   el.style.backgroundColor = this.userInfoForm.list.input.backgroundColor
					// })
				})
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			logout() {
				uni.clearStorageSync()
				this.$utils.jump('../login/login');
			},
			// 注册
			async update() {
				if(`qiye` == this.tableName&&(!this.ruleForm.qiyebianhao)){
					this.$utils.msg(`企业编号不能为空`);
					return
				}
				if(`qiye` == this.tableName&&(!this.ruleForm.mima)){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`qiye` == this.tableName&&(!this.ruleForm.qiyemingcheng)){
					this.$utils.msg(`企业名称不能为空`);
					return
				}
				if(`qiye` == this.tableName&&(!this.ruleForm.qiyedizhi)){
					this.$utils.msg(`企业地址不能为空`);
					return
				}
				if(`qiye` == this.tableName&&(!this.ruleForm.farenxingming)){
					this.$utils.msg(`法人姓名不能为空`);
					return
				}
				if(`qiye` == this.tableName&&(!this.ruleForm.lianxifangshi)){
					this.$utils.msg(`联系方式不能为空`);
					return
				}
				if(`qiye` == this.tableName && this.ruleForm.lianxifangshi&&(!this.$validate.isMobile(this.ruleForm.lianxifangshi))){
					this.$utils.msg(`联系方式应输入手机格式`);
					return
				}
				if(`qiye` == this.tableName && this.ruleForm.shenfenzhenghao&&(!this.$validate.checkIdCard(this.ruleForm.shenfenzhenghao))){
					this.$utils.msg(`身份证号应输入身份证格式`);
					return
				}
				if(`qiye` == this.tableName&&(!this.ruleForm.yingyezhizhao)){
					this.$utils.msg(`营业执照不能为空`);
					return
				}
				if(`qiye` == this.tableName && this.ruleForm.daikuanjifen&&(!this.$validate.isIntNumer(this.ruleForm.daikuanjifen))){
					this.$utils.msg(`贷款积分应输入整数`);
					return
				}
				if(`yinxingguanliyuan` == this.tableName&&(!this.ruleForm.yinxingzhanghao)){
					this.$utils.msg(`银行账号不能为空`);
					return
				}
				if(`yinxingguanliyuan` == this.tableName&&(!this.ruleForm.mima)){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`yinxingguanliyuan` == this.tableName&&(!this.ruleForm.yinxingmingcheng)){
					this.$utils.msg(`银行名称不能为空`);
					return
				}
				if(`yinxingguanliyuan` == this.tableName&&(!this.ruleForm.fuzeren)){
					this.$utils.msg(`负责人不能为空`);
					return
				}
				if(`yinxingguanliyuan` == this.tableName&&(!this.ruleForm.lianxifangshi)){
					this.$utils.msg(`联系方式不能为空`);
					return
				}
				if(`yinxingguanliyuan` == this.tableName && this.ruleForm.lianxifangshi&&(!this.$validate.isMobile(this.ruleForm.lianxifangshi))){
					this.$utils.msg(`联系方式应输入手机格式`);
					return
				}
				if(`yinxingguanliyuan` == this.tableName&&(!this.ruleForm.zizhiwenjian)){
					this.$utils.msg(`资质文件不能为空`);
					return
				}
				if(`users` == this.tableName&&(!this.ruleForm.username)){
					this.$utils.msg(`用户名不能为空`);
					return
				}
				if(`users` == this.tableName&&(!this.ruleForm.password)){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`fengkongguanliyuan` == this.tableName&&(!this.ruleForm.guanliyuanzhanghao)){
					this.$utils.msg(`管理员账号不能为空`);
					return
				}
				if(`fengkongguanliyuan` == this.tableName&&(!this.ruleForm.mima)){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`fengkongguanliyuan` == this.tableName&&(!this.ruleForm.guanliyuanxingming)){
					this.$utils.msg(`管理员姓名不能为空`);
					return
				}
				if(`fengkongguanliyuan` == this.tableName&&(!this.ruleForm.xingbie)){
					this.$utils.msg(`性别不能为空`);
					return
				}
				if(`fengkongguanliyuan` == this.tableName&&(!this.ruleForm.shouji)){
					this.$utils.msg(`手机不能为空`);
					return
				}
				if(`fengkongguanliyuan` == this.tableName && this.ruleForm.shouji&&(!this.$validate.isMobile(this.ruleForm.shouji))){
					this.$utils.msg(`手机应输入手机格式`);
					return
				}
				let table = uni.getStorageSync("nowTable");
				await this.$api.update(table, this.ruleForm);
				this.$utils.msgBack('修改成功');;
				this.getSession()
			},
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
</style>
