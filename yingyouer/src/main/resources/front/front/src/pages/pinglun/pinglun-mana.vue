<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="评论列表"></breadcrumb>
		<!--主体内容-->
		<div class="dy-list-div">
			<!-- 搜索区域 -->
			<el-form :inline="true" :model="formSearch" class="dy-list-el-form">
				<el-form-item v-if="!isQuery.biaoti" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">标题</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.biaoti" placeholder="标题" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.shipinid" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">视频名称</div>
					<el-select v-model="formSearch.shipinid" placeholder="请选择视频名称" :clearable="true">
						<el-option label="全部" value=""></el-option>
						<el-option v-for="(item, index) in shipinOptions" v-bind:key="item.id" :label="item.biaoti" :value="item.id">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-if="false" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">用户</div>
					<el-select v-model="formSearch.usersid" placeholder="请选择用户" :clearable="true">
						<el-option label="全部" value=""></el-option>
						<el-option v-for="(item, index) in usersOptions" v-bind:key="item.id" :label="item.loginname" :value="item.id">
						</el-option>
					</el-select>
				</el-form-item>

				<el-button class="dy-list-search-button" type="primary" @click="search">
					<i :style='{"margin": "0 10px 0 0"}' class="el-icon-search"></i>查询</el-button>
			</el-form>
			<!-- 数据列表 -->
			<div class="dy-list-div-2">
				<div class="dy-list-div-3">
					<el-table class="dy-list-el-table" size="medium" :data="dataList" :stripe="true" :highlight-current-row="true" tooltip-effect="dark" cell-class-name="dy-list-el-table-cell" header-cell-class-name="dy-list-el-table-headercell">
						<el-table-column label="序号" v-if="false" type="index" width="50" />
						<el-table-column label="标题" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.biaoti }}
							</template>
						</el-table-column>
						<el-table-column label="视频名称" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								<div v-if="scope.row.shipin && scope.row.shipin.biaoti">
									{{ scope.row.shipin.biaoti }}
								</div>
								<div v-else>--</div>
							</template>
						</el-table-column>
						<el-table-column label="时间" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.shijian }}
							</template>
						</el-table-column>
						<el-table-column label="用户" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								<div v-if="scope.row.users && scope.row.users.loginname">
									{{ scope.row.users.loginname }}
								</div>
								<div v-else>--</div>
							</template>
						</el-table-column>

						<el-table-column label="详情" fixed="right">
							<template slot-scope="scope">
								<el-button class="dy-list-detail-button" type="success" icon="el-icon-info" size="mini"
									@click="toDetail(scope.row.id)">详情</el-button>
							</template>
						</el-table-column>
					</el-table>
				</div>
			</div>
			<!--分页组件-->
			<el-pagination class="dy-list-div-el-pagination" :pager-count="7" :page-size="pageSize" :page-sizes="pageSizes"
			prev-text="上一页" next-text="下一页" :hide-on-single-page="false"
			:layout='["total", "prev", "pager", "next", "sizes", "jumper"].join()' :total="total"
			@current-change="curChange" @prev-click="prevClick" @next-click="nextClick"
			@size-change="sizeChangeHandle">
		    </el-pagination>
			<!--尾部 返回按钮-->
			<div class="dy-list-div-bottom-back">
				<el-button class="dy-back-button" type="info" @click="back">返回</el-button>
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
			isQuery: {
			},
			formSearch: {
				key: '',
			},
			sortProperty: "id",
			orderType: "desc",
			dataList: [],
			total: 1,
			pageSize: 8, 
			pageIndex: 1,
			pageSizes: [8, 10, 20, 30, 50],
			totalPage: 1,
			xingbieOptions: ['男','女'],
			typeOptions: [{ value: '0', label: '管理' }, { value: '2', label: '用户' }],
			shenheDFLTOptions: ['是','否'],
			zhuangtaiDFLTOptions: ['未审核','已通过','未通过'],
			shenpiDFLTOptions: ['未审核','已通过','未通过'],
			zhifuDFLTOptions: ['未支付','已支付'],
			shipinOptions: [],
			usersOptions: [],

		}
	},
	created() {
		this.init();
		this.getList();
	},
	watch: {
		$route: function (to, from) {
			this.$router.go(0);
			// window.location.reload();
		},
	},
	//方法集合
	methods: {
		//返回
		back() {
			this.$router.go(-1);
		},
		// 下载
		download(fileUrl) {
			let url = this.baseUrl + "common/download?filename=" + fileUrl;
			url = encodeURI(url);
			window.open(url);
		},
		curChange(page) {
			this.pageIndex = page;
			this.getList();
		},
		prevClick(page) {
			this.pageIndex = page;
			this.getList();
		},
		//pageSize触发
		sizeChangeHandle(val) {
			this.pageSize = val;
			this.pageIndex = 1;
			this.getList();
		},
		nextClick(page) {
			this.pageIndex = page;
			this.getList();
		},
		//点击搜索按钮方法
		search() {
			this.pageIndex = 1;
			this.getList();
		},
		//页面初始化
		init() {
			if (this.$route.query.sortProperty) {
				this.sortProperty = this.$route.query.sortProperty;
			}
			if (this.$route.query.orderType) {
				this.orderType = this.$route.query.orderType;
			}
			this.getShipinList();
			this.getUsersList();

		},
		getList() {
			let params = {
				pageNo: this.pageIndex, //页码
				pageSize: this.pageSize, //页大小
				sortProperty: this.sortProperty, //排序列
				orderType: this.orderType, //排序方式
			}
			let searchWhere = {};
			if (this.formSearch.biaoti != '' && this.formSearch.biaoti != undefined) {
				searchWhere.biaoti = this.formSearch.biaoti;
			}
			if (this.formSearch.shipinid != '' && this.formSearch.shipinid != undefined) {
				searchWhere.shipinid = this.formSearch.shipinid;
			}
			if (this.formSearch.usersid != '' && this.formSearch.usersid != undefined) {
				searchWhere.usersid = this.formSearch.usersid;
			}

			if (this.$route.query.biaoti) {
				searchWhere.biaoti = this.$route.query.biaoti;
				this.formSearch.biaoti = this.$route.query.biaoti;
				this.isQuery.biaoti = true;
			} else {
				this.isQuery.biaoti = false;
			}

			if (this.$route.query.shipinid) {
				searchWhere.shipinid = this.$route.query.shipinid;
				this.formSearch.shipinid = this.$route.query.shipinid;
				this.isQuery.shipinid = true;
			} else {
				this.isQuery.shipinid = false;
			}

			if (this.$route.query.usersid) {
				searchWhere.usersid = this.$route.query.usersid;
				this.formSearch.usersid = this.$route.query.usersid;
				this.isQuery.usersid = true;
			} else {
				this.isQuery.usersid = false;
			}


			this.$http.get('pinglun/manaqian', { params: Object.assign(params, searchWhere) }).then(res => {
				if (res.data.code == 0) {
					this.dataList = res.data.data.records;
					this.totalPage = res.data.data.pageCount;
					this.total = res.data.data.total;
				}
			});
		},
		toDetail(id) {
			this.$router.push({ path: '/index/pinglunDetail', query: { id: id } });
		},
		//获取所有视频名称
		getShipinList() {
			this.$http.get('shipin/search',).then(res => {
				if (res && res.data.code == 0) {
					this.shipinOptions = res.data.data;
				}
			});
		},
		//获取所有用户
		getUsersList() {
			this.$http.get('users/search',).then(res => {
				if (res && res.data.code == 0) {
					this.usersOptions = res.data.data;
				}
			});
		},

	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.el-input {
	width: auto;
}
</style>
