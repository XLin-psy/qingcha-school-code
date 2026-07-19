<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="婴儿信息列表"></breadcrumb>
		<!--主体内容-->
		<div class="dy-list-div">
			<!-- 搜索区域 -->
			<el-form :inline="true" :model="formSearch" class="dy-list-el-form">
				<el-form-item v-if="!isQuery.xingming" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">姓名</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.xingming" placeholder="姓名" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.xingbie" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">性别</div>
					<el-select v-model="formSearch.xingbie" placeholder="请选择性别" :clearable="true">
						<el-option label="全部" value=""></el-option>
						<el-option v-for="(item, index) in xingbieOptions" v-bind:key="item" :label="item" :value="item"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-if="!isQuery.nianling" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">年龄</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.nianling" placeholder="年龄" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.shengao" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">身高</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.shengao" placeholder="身高" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.tizhong" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">体重</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.tizhong" placeholder="体重" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.xingge" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">性格</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.xingge" placeholder="性格" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.riqi" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">出生日期</div>
					<el-date-picker v-model="formSearch.riqi" type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="出生日期"></el-date-picker>
				</el-form-item>
				<el-form-item v-if="false" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">家长</div>
					<el-select v-model="formSearch.usersid" placeholder="请选择家长" :clearable="true">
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
						<el-table-column label="姓名" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.xingming }}
							</template>
						</el-table-column>
						<el-table-column label="性别" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.xingbie }}
							</template>
						</el-table-column>
						<el-table-column label="年龄" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.nianling }}
							</template>
						</el-table-column>
						<el-table-column label="身高" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.shengao }}
							</template>
						</el-table-column>
						<el-table-column label="体重" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.tizhong }}
							</template>
						</el-table-column>
						<el-table-column label="性格" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.xingge }}
							</template>
						</el-table-column>
						<el-table-column label="出生日期" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.riqi }}
							</template>
						</el-table-column>
						<el-table-column label="家长" :show-overflow-tooltip="true">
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
			if (this.formSearch.xingming != '' && this.formSearch.xingming != undefined) {
				searchWhere.xingming = this.formSearch.xingming;
			}
			if (this.formSearch.xingbie != '' && this.formSearch.xingbie != undefined) {
				searchWhere.xingbie = this.formSearch.xingbie;
			}
			if (this.formSearch.nianling != '' && this.formSearch.nianling != undefined) {
				searchWhere.nianling = this.formSearch.nianling;
			}
			if (this.formSearch.shengao != '' && this.formSearch.shengao != undefined) {
				searchWhere.shengao = this.formSearch.shengao;
			}
			if (this.formSearch.tizhong != '' && this.formSearch.tizhong != undefined) {
				searchWhere.tizhong = this.formSearch.tizhong;
			}
			if (this.formSearch.xingge != '' && this.formSearch.xingge != undefined) {
				searchWhere.xingge = this.formSearch.xingge;
			}
			if (this.formSearch.riqi != '' && this.formSearch.riqi != undefined) {
				searchWhere.riqi = this.formSearch.riqi;
			}
			if (this.formSearch.usersid != '' && this.formSearch.usersid != undefined) {
				searchWhere.usersid = this.formSearch.usersid;
			}

			if (this.$route.query.xingming) {
				searchWhere.xingming = this.$route.query.xingming;
				this.formSearch.xingming = this.$route.query.xingming;
				this.isQuery.xingming = true;
			} else {
				this.isQuery.xingming = false;
			}

			if (this.$route.query.xingbie) {
				searchWhere.xingbie = this.$route.query.xingbie;
				this.formSearch.xingbie = this.$route.query.xingbie;
				this.isQuery.xingbie = true;
			} else {
				this.isQuery.xingbie = false;
			}

			if (this.$route.query.nianling) {
				searchWhere.nianling = this.$route.query.nianling;
				this.formSearch.nianling = this.$route.query.nianling;
				this.isQuery.nianling = true;
			} else {
				this.isQuery.nianling = false;
			}

			if (this.$route.query.shengao) {
				searchWhere.shengao = this.$route.query.shengao;
				this.formSearch.shengao = this.$route.query.shengao;
				this.isQuery.shengao = true;
			} else {
				this.isQuery.shengao = false;
			}

			if (this.$route.query.tizhong) {
				searchWhere.tizhong = this.$route.query.tizhong;
				this.formSearch.tizhong = this.$route.query.tizhong;
				this.isQuery.tizhong = true;
			} else {
				this.isQuery.tizhong = false;
			}

			if (this.$route.query.xingge) {
				searchWhere.xingge = this.$route.query.xingge;
				this.formSearch.xingge = this.$route.query.xingge;
				this.isQuery.xingge = true;
			} else {
				this.isQuery.xingge = false;
			}

			if (this.$route.query.riqi) {
				searchWhere.riqi = this.$route.query.riqi;
				this.formSearch.riqi = this.$route.query.riqi;
				this.isQuery.riqi = true;
			} else {
				this.isQuery.riqi = false;
			}

			if (this.$route.query.usersid) {
				searchWhere.usersid = this.$route.query.usersid;
				this.formSearch.usersid = this.$route.query.usersid;
				this.isQuery.usersid = true;
			} else {
				this.isQuery.usersid = false;
			}


			this.$http.get('yinger/manaqian', { params: Object.assign(params, searchWhere) }).then(res => {
				if (res.data.code == 0) {
					this.dataList = res.data.data.records;
					this.totalPage = res.data.data.pageCount;
					this.total = res.data.data.total;
				}
			});
		},
		toDetail(id) {
			this.$router.push({ path: '/index/yingerDetail', query: { id: id } });
		},
		//获取所有家长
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
