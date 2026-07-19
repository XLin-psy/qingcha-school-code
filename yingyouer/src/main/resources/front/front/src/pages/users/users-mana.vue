<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="用户列表"></breadcrumb>
		<!--主体内容-->
		<div class="dy-list-div">
			<!-- 搜索区域 -->
			<el-form :inline="true" :model="formSearch" class="dy-list-el-form">
				<el-form-item v-if="!isQuery.loginname" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">用户名称</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.loginname" placeholder="用户名称" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.type" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">类型</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.type" placeholder="类型" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.typename" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">类型名称</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.typename" placeholder="类型名称" clearable></el-input>
				</el-form-item>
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
				<el-form-item v-if="!isQuery.address" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">地址</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.address" placeholder="地址" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.dianhua" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">电话</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.dianhua" placeholder="电话" clearable></el-input>
				</el-form-item>
				<el-form-item v-if="!isQuery.shenhe" class="dy-list-el-form-item">
					<div v-if="true" class="dy-list-el-form-item-div-lable">审核</div>
					<el-select v-model="formSearch.shenhe" placeholder="请选择审核" :clearable="true">
						<el-option label="全部" value=""></el-option>
						<el-option v-for="(item, index) in shenheDFLTOptions" v-bind:key="item" :label="item" :value="item"></el-option>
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
						<el-table-column label="用户名称" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.loginname }}
							</template>
						</el-table-column>
						<el-table-column label="密码" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.loginpw }}
							</template>
						</el-table-column>
						<el-table-column label="类型" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.type }}
							</template>
						</el-table-column>
						<el-table-column label="类型名称" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.typename }}
							</template>
						</el-table-column>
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
						<el-table-column label="地址" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.address }}
							</template>
						</el-table-column>
						<el-table-column label="电话" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.dianhua }}
							</template>
						</el-table-column>
						<el-table-column label="审核" :show-overflow-tooltip="true">
							<template slot-scope="scope">
								{{ scope.row.shenhe }}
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

		},
		getList() {
			let params = {
				pageNo: this.pageIndex, //页码
				pageSize: this.pageSize, //页大小
				sortProperty: this.sortProperty, //排序列
				orderType: this.orderType, //排序方式
			}
			let searchWhere = {};
			if (this.formSearch.loginname != '' && this.formSearch.loginname != undefined) {
				searchWhere.loginname = this.formSearch.loginname;
			}
			if (this.formSearch.type != '' && this.formSearch.type != undefined) {
				searchWhere.type = this.formSearch.type;
			}
			if (this.formSearch.typename != '' && this.formSearch.typename != undefined) {
				searchWhere.typename = this.formSearch.typename;
			}
			if (this.formSearch.xingming != '' && this.formSearch.xingming != undefined) {
				searchWhere.xingming = this.formSearch.xingming;
			}
			if (this.formSearch.xingbie != '' && this.formSearch.xingbie != undefined) {
				searchWhere.xingbie = this.formSearch.xingbie;
			}
			if (this.formSearch.nianling != '' && this.formSearch.nianling != undefined) {
				searchWhere.nianling = this.formSearch.nianling;
			}
			if (this.formSearch.address != '' && this.formSearch.address != undefined) {
				searchWhere.address = this.formSearch.address;
			}
			if (this.formSearch.dianhua != '' && this.formSearch.dianhua != undefined) {
				searchWhere.dianhua = this.formSearch.dianhua;
			}
			if (this.formSearch.shenhe != '' && this.formSearch.shenhe != undefined) {
				searchWhere.shenhe = this.formSearch.shenhe;
			}

			if (this.$route.query.loginname) {
				searchWhere.loginname = this.$route.query.loginname;
				this.formSearch.loginname = this.$route.query.loginname;
				this.isQuery.loginname = true;
			} else {
				this.isQuery.loginname = false;
			}

			if (this.$route.query.type) {
				searchWhere.type = this.$route.query.type;
				this.formSearch.type = this.$route.query.type;
				this.isQuery.type = true;
			} else {
				this.isQuery.type = false;
			}

			if (this.$route.query.typename) {
				searchWhere.typename = this.$route.query.typename;
				this.formSearch.typename = this.$route.query.typename;
				this.isQuery.typename = true;
			} else {
				this.isQuery.typename = false;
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

			if (this.$route.query.address) {
				searchWhere.address = this.$route.query.address;
				this.formSearch.address = this.$route.query.address;
				this.isQuery.address = true;
			} else {
				this.isQuery.address = false;
			}

			if (this.$route.query.dianhua) {
				searchWhere.dianhua = this.$route.query.dianhua;
				this.formSearch.dianhua = this.$route.query.dianhua;
				this.isQuery.dianhua = true;
			} else {
				this.isQuery.dianhua = false;
			}

			if (this.$route.query.shenhe) {
				searchWhere.shenhe = this.$route.query.shenhe;
				this.formSearch.shenhe = this.$route.query.shenhe;
				this.isQuery.shenhe = true;
			} else {
				this.isQuery.shenhe = false;
			}


			this.$http.get('users/manaqian', { params: Object.assign(params, searchWhere) }).then(res => {
				if (res.data.code == 0) {
					this.dataList = res.data.data.records;
					this.totalPage = res.data.data.pageCount;
					this.total = res.data.data.total;
				}
			});
		},
		toDetail(id) {
			this.$router.push({ path: '/index/usersDetail', query: { id: id } });
		},

	}
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.el-input {
	width: auto;
}
</style>
