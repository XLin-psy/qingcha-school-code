<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="评论信息"></breadcrumb>
		<!--主体内容-->
		<div class="dy-add-detail-div">
			<div class="dy-add-detail-attr-div">
				<!--详情信息-->
				<div class="dy-detail-info-div">
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">标题</div>
						<div class="dy-detail-info-item-content-div">{{ detail.biaoti }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">视频名称</div>
						<div v-if="detail.shipin && detail.shipin.biaoti" class="dy-detail-info-item-content-div">{{ detail.shipin.biaoti }}</div>
						<div v-else>--</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">内容</div>
						<div class="dy-detail-info-item-content-div">{{ detail.neirong }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">时间</div>
						<div class="dy-detail-info-item-content-div">{{ detail.shijian }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">用户</div>
						<div v-if="detail.users && detail.users.loginname" class="dy-detail-info-item-content-div">{{ detail.users.loginname }}</div>
						<div v-else>--</div>
					</div>
					
					<!--关联操作按钮-->
					<div class="dy-detail-info-button-div">

						<!--父表详情-->
						<!-- <el-button type="success" class="dy-sontable-chakan-button" @click="$router.push({ path: '/index/shipinDetail', query: { id: detail.shipinid}});">早教课程查看</el-button> -->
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
				biaoti: '',
				shipin: { biaoti: '' },
				neirong: '',
				shijian: '',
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
			this.$http.get('pinglun/detail/' + this.id, {}).then(res => {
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
