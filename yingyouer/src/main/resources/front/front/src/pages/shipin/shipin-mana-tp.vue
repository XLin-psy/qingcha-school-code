<template>
	<div>
		<!--面包屑-->
		<breadcrumb breadcrumbItemName="早教课程图片列表"></breadcrumb>
		<!--主体内容-->
		<div class="dy-list-div">
			<!-- 搜索区域 -->
			<el-form :inline="true" :model="formSearch" class="dy-list-el-form">
				<el-form-item class="dy-list-el-form-item" v-if="!isQuery.biaoti">
					<div v-if="true" class="dy-list-el-form-item-div-lable">名称</div>
					<el-input suffix-icon="el-icon-search" v-model="formSearch.biaoti" placeholder="名称" clearable></el-input>
				</el-form-item>
				<el-form-item class="dy-list-el-form-item" v-if="!isQuery.leibieid">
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
			<!-- 图片数据列表 -->
			<div class="dy-list-div-2">
				<div class="dy-list-div-3">
					<div v-for="(item, index) in dataList" :key="index" @click="toDetail(item.id)" class="dy-animation-box dy-list-div-box">
						<img class="dy-list-div-box-item-img" :src="baseUrl + item.image" />
						<div class="dy-list-div-box-item-info">
							<div class="dy-list-div-box-item-mingcheng">
								{{ item.biaoti }}
								<span class="dy-list-div-box-item-price" v-if="item.jiage">
									&nbsp;&nbsp;&nbsp;&nbsp;￥{{ item.jiage }}
								</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<!--分页组件-->
			<el-pagination background class="dy-list-div-el-pagination" :pager-count="7" :page-size="pageSize" :page-sizes="pageSizes"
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
	watch: {
		$route: function (to, from) {
			this.$router.go(0);
			// window.location.reload();
		},
	},
	created() {
		this.init();
		this.getList();
	},
	//方法集合
	methods: {
		//返回
		back() {
			this.$router.go(-1);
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
		//点击搜索按钮方法
		search() {
			this.pageIndex = 1;
			this.getList();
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


			this.$http.get('shipin/manaqiantp', { params: Object.assign(params, searchWhere) }).then(res => {
				if (res.data.code == 0) {
					this.dataList = res.data.data.records;
					this.totalPage = res.data.data.pageCount;
					this.total = res.data.data.total;
				}
			});
		},
		curChange(page) {
			this.pageIndex = page;
			this.getList();
		},
		prevClick(page) {
			this.pageIndex = page;
			this.getList();
		},
		nextClick(page) {
			this.pageIndex = page;
			this.getList();
		},
		//pageSize触发
		sizeChangeHandle(val) {
			this.pageSize = val;
			this.pageIndex = 1;
			this.getList();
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
