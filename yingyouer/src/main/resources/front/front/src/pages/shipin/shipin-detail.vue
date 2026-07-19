<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="早教课程信息"></breadcrumb>
		<!--主体内容-->
		<div class="dy-add-detail-div">
			<div class="dy-add-detail-attr-div">
				<!--详情信息-->
				<div class="dy-detail-info-div">
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div"></div>
						<div class="dy-detail-info-item-content-div"></div>
						<div class="dy-detail-info-item-shoucang-div" v-show="!isShoucang" @click="shoucangAdd">
							<i v-if="true" style="font-size: 18px;" class="el-icon-star-off"></i>
							<span>点我收藏</span>
						</div>
						<div class="dy-detail-info-item-cancel-shoucang-div" @click="cancelShoucang" v-show="isShoucang">
							<i v-if="true" style="font-size: 22px;" class="el-icon-star-on"></i>
							<span>取消收藏</span>
						</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">名称</div>
						<div class="dy-detail-info-item-content-div">{{ detail.biaoti }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">封面</div>
						<div v-if="detail.image" class="dy-detail-info-item-content-div">
							<img :src="baseUrl + detail.image" style="margin-right:20px;" width="600" height="400">
							<el-button class="el-icon-download" type="text" @click="download(detail.image)">下载</el-button>
						</div>
						<div v-else>暂无图片</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">视频</div>
						<div v-if="detail.video" class="dy-detail-info-item-content-div">
							<video height="400" width="650" autoplay="autoplay" :src="baseUrl + detail.video" controls="controls">
								您的浏览器不支持视频播放.
							</video>
							<el-button class="el-icon-download" type="text" @click="download(detail.video)">下载</el-button>
						</div>
						<div v-else>暂无视频</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">类别</div>
						<div v-if="detail.leibie && detail.leibie.mingcheng" class="dy-detail-info-item-content-div">{{ detail.leibie.mingcheng }}</div>
						<div v-else>--</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">介绍</div>
						<div class="dy-detail-info-item-content-div">{{ detail.neirong }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">点击量</div>
						<div class="dy-detail-info-item-content-div">{{ detail.dianjicishu }}</div>
					</div>
					<div class="dy-detail-info-item-div">
						<div class="dy-detail-info-item-lable-div">时间</div>
						<div class="dy-detail-info-item-content-div">{{ detail.shijian }}</div>
					</div>
					
					<!--关联操作按钮-->
					<div class="dy-detail-info-button-div">
						<el-button type="primary" class="dy-sontable-add-button" @click="toShipinPinglunAdd">评论添加</el-button>
						<el-button type="success" class="dy-sontable-chakan-button" @click="toShipinPinglunChakan">评论查看</el-button>
						<!-- <el-button type="primary" class="dy-sontable-add-button" @click="toShipinShoucangAdd">收藏添加</el-button> -->
						<!-- <el-button type="success" class="dy-sontable-chakan-button" @click="toShipinShoucangChakan">收藏查看</el-button> -->

						<!--父表详情-->
						<!-- <el-button type="success" class="dy-sontable-chakan-button" @click="$router.push({ path: '/index/leibieDetail', query: { id: detail.leibieid}});">类别查看</el-button> -->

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
				image: '',
				video: '',
				leibie: { mingcheng: '' },
				neirong: '',
				dianjicishu: '',
				shijian: '',

			},
		}
	},
	created() {
		this.init();
        this.getShipinShoucangInfo();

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
			this.$http.get('shipin/detail/' + this.id, {}).then(res => {
				if (res.data.code == 0) {
					this.detail = res.data.data;
					// this.$forceUpdate();
				}
			});
		},
        //跳转到早教课程评论添加页面
		toShipinPinglunAdd() {
			this.$router.push({ path: '/index/shipinPinglunAdd', query: { id: this.id, mingcheng: this.detail.biaoti } });
		},
		//跳转到早教课程评论查看页面
		toShipinPinglunChakan() {
			this.$router.push({ path: '/index/pinglunMana', query: { shipinid: this.id}});
		},
        //跳转到早教课程收藏添加页面
		toShipinShoucangAdd() {
			this.$router.push({ path: '/index/shipinShoucangAdd', query: { id: this.id, mingcheng: this.detail.biaoti } });
		},
		//跳转到早教课程收藏查看页面
		toShipinShoucangChakan() {
			this.$router.push({ path: '/index/shoucangMana', query: { shipinid: this.id}});
		},

		//获取早教课程收藏信息
		getShipinShoucangInfo() {
			if (localStorage.getItem("Token")) {
				this.$http.get('shoucang/search', { params: { shipinid: this.id, usersid: localStorage.getItem('usersid') } }).then(res => {
					if (res.data.code == 0 && res.data.data.length > 0) {
						this.isShoucang = true;
						this.shoucangInfo = res.data.data[0];
					}
				});
			}
		},
		//点击收藏
		shoucangAdd() {
			if (!this.isShoucang) {
				if (localStorage.getItem("Token")) {
					let params = {};
					params.shipinid = this.id;
					params.usersid = localStorage.getItem('usersid');
					params.shijian = this.getCurDateTime();
					this.$http.post('shoucang/add', params).then(res => {
						if (res.data.code == 0) {
							this.isShoucang = true;
							this.shoucangInfo.id = res.data.data;
							this.$message({
								type: 'success',
								message: '收藏成功!',
								duration: 1000,
							});
						}
					});
				} else {
					let message = this.$message
					message.error("收藏前请先登录!");
				}
			}
		},
		//取消收藏
		cancelShoucang() {
			if (this.isShoucang) {
				if (localStorage.getItem("Token")) {
					let delIds = new Array();
					delIds.push(this.shoucangInfo.id);
					this.$http.post('shoucang/delete', delIds).then(res => {
						if (res.data.code == 0) {
							this.isShoucang = false;
							this.$message({
								type: 'success',
								message: '取消收藏成功!',
								duration: 1000,
							});
						}
					});
				} else {
					let message = this.$message
					message.error("取消收藏前请先登录!");
				}
			}
		},

	},
	components: {
	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>

</style>
