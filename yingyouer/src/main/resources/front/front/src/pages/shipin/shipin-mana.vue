<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="早教课程列表"></breadcrumb>
		<!--主体内容-->
		<div class="dy-list-div">
			<!-- 搜索区域 -->
			<el-form :inline="true" :model="formSearch" class="dy-list-el-form">
				<el-form-item v-if="!isQuery.biaoti" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">名称</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.biaoti" placeholder="名称" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.leibieid" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">类别</div>
					<el-select v-model="formSearch.leibieid" placeholder="请选择类别" :clearable="true">
						<el-option label="全部" value=""></el-option>
						<el-option v-for="(item, index) in leibieOptions" v-bind:key="item.id" :label="item.mingcheng" :value="item.id">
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
						<el-table-column label="名称" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.biaoti }}
							</template>
						</el-table-column>
						<el-table-column label="封面">
							<template slot-scope="scope">
								<div v-if="scope.row.image">
									<img :src="baseUrl + scope.row.image" width="80" height="80">
								</div>
								<div v-else>暂无封面</div>
							</template>
						</el-table-column>
						<el-table-column label="视频">
							<template slot-scope="scope">
								<div v-if="scope.row.video">
									<el-button class="el-icon-download" type="text" @click="download(scope.row.video)">下载</el-button>
								</div>
								<div v-else>--</div>
							</template>
						</el-table-column>
						<el-table-column label="类别" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								<div v-if="scope.row.leibie && scope.row.leibie.mingcheng">
									{{ scope.row.leibie.mingcheng }}
								</div>
								<div v-else>--</div>
							</template>
						</el-table-column>
						<el-table-column label="点击量" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.dianjicishu }}
							</template>
						</el-table-column>
						<el-table-column label="时间" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.shijian }}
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
			leibieOptions: [],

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
			this.getLeibieList();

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
			if (this.formSearch.leibieid != '' && this.formSearch.leibieid != undefined) {
				searchWhere.leibieid = this.formSearch.leibieid;
			}

			if (this.$route.query.biaoti) {
				searchWhere.biaoti = this.$route.query.biaoti;
				this.formSearch.biaoti = this.$route.query.biaoti;
				this.isQuery.biaoti = true;
			} else {
				this.isQuery.biaoti = false;
			}

			if (this.$route.query.leibieid) {
				searchWhere.leibieid = this.$route.query.leibieid;
				this.formSearch.leibieid = this.$route.query.leibieid;
				this.isQuery.leibieid = true;
			} else {
				this.isQuery.leibieid = false;
			}


			this.$http.get('shipin/manaqian', { params: Object.assign(params, searchWhere) }).then(res => {
				if (res.data.code == 0) {
					this.dataList = res.data.data.records;
					this.totalPage = res.data.data.pageCount;
					this.total = res.data.data.total;
				}
			});
		},
		toDetail(id) {
			this.$router.push({ path: '/index/shipinDetail', query: { id: id } });
		},
		//获取所有类别
		getLeibieList() {
			this.$http.get('leibie/search',).then(res => {
				if (res && res.data.code == 0) {
					this.leibieOptions = res.data.data;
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
