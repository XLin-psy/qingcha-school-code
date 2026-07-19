<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="成长记录信息"></breadcrumb>
		<!--主体内容-->
		<div class="dy-add-detail-div">
			<div class="dy-add-detail-attr-div">
				<!--详情信息-->
				<div class="dy-detail-info-div">
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">姓名</div>
						<div v-if="detail.yinger && detail.yinger.xingming" class="dy-detail-info-item-content-div">{{ detail.yinger.xingming }}</div>
						<div v-else>--</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">身高</div>
						<div class="dy-detail-info-item-content-div">{{ detail.shengao }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">体重</div>
						<div class="dy-detail-info-item-content-div">{{ detail.tizhong }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">医疗记录</div>
						<div class="dy-detail-info-item-content-div">{{ detail.neirong }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">添加日期</div>
						<div class="dy-detail-info-item-content-div">{{ detail.riqi }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">家长</div>
						<div v-if="detail.users && detail.users.loginname" class="dy-detail-info-item-content-div">{{ detail.users.loginname }}</div>
						<div v-else>--</div>
					</div>
					
					<!--关联操作按钮-->
					<div class="dy-detail-info-button-div">

						<!--父表详情-->
						<!-- <el-button type="success" class="dy-sontable-chakan-button" @click="$router.push({ path: '/index/yingerDetail', query: { id: detail.yingerid}});">婴儿信息查看</el-button> -->
						<!-- <el-button type="success" class="dy-sontable-chakan-button" @click="$router.push({ path: '/index/usersDetail', query: { id: detail.usersid}});">用户查看</el-button> -->

						<el-button type="info" class="dy-back-button" @click="back">返回</el-button>
					</div>
				</div>

			</div>
		</div>
	</div>
</template>

<script>
export default {
	//数据集合
	data() {
		return {
			baseUrl: this.$config.baseUrl,
			id: 0,
			isShoucang: false,
			shoucangInfo: {},
			detail: {
				yinger: { xingming: '' },
				shengao: '',
				tizhong: '',
				neirong: '',
				riqi: '',
				users: { loginname: '' },

			},
		}
	},
	created() {
		this.init();

	},
	//方法集合
	methods: {
		// 下载
		download(fileUrl) {
			let url = this.baseUrl + "common/download?filename=" + fileUrl;
			url = encodeURI(url);
			window.open(url);
		},
		//返回
		back() {
			this.$router.go(-1);
		},

		init() {
			if (this.$route.query.id) {
				this.id = this.$route.query.id;
			}
			this.$http.get('chengzhang/detail/' + this.id, {}).then(res => {
				if (res.data.code == 0) {
					this.detail = res.data.data;
					// this.$forceUpdate();
				}
			});
		},


	},
	components: {
	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>

</style>
