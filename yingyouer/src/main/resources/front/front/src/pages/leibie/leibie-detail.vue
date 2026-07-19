<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="类别信息"></breadcrumb>
		<!--主体内容-->
		<div class="dy-add-detail-div">
			<div class="dy-add-detail-attr-div">
				<!--详情信息-->
				<div class="dy-detail-info-div">
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">名称</div>
						<div class="dy-detail-info-item-content-div">{{ detail.mingcheng }}</div>
					</div>
					
					<!--关联操作按钮-->
					<div class="dy-detail-info-button-div">
						<el-button type="primary" class="dy-sontable-add-button" @click="toLeibieShipinAdd">早教课程添加</el-button>
						<el-button type="success" class="dy-sontable-chakan-button" @click="toLeibieShipinChakan">早教课程查看</el-button>

						<!--父表详情-->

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
				mingcheng: '',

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
			this.$http.get('leibie/detail/' + this.id, {}).then(res => {
				if (res.data.code == 0) {
					this.detail = res.data.data;
					// this.$forceUpdate();
				}
			});
		},
        //跳转到类别早教课程添加页面
		toLeibieShipinAdd() {
			this.$router.push({ path: '/index/leibieShipinAdd', query: { id: this.id, mingcheng: this.detail.mingcheng } });
		},
		//跳转到类别早教课程查看页面
		toLeibieShipinChakan() {
			this.$router.push({ path: '/index/shipinMana', query: { leibieid: this.id}});
		},


	},
	components: {
	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>

</style>
