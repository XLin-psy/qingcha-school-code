<template>
  <div class="dy-admin-router-view-div">
    <template v-if="showFlag">
      <!--搜索表单区域-->
      <el-form :inline="true" :model="searchForm" class="dy-list-search-el-form">
        <el-row class="dy-list-search-el-form-row">
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">名称</label>
            <el-input style="width: auto;" suffix-icon="el-icon-search" v-model="searchForm.biaoti" placeholder="请输入名称" clearable></el-input>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">类别</label>
            <el-select v-model="searchForm.leibieid" placeholder="请选择类别" clearable>
              <el-option label="全部" value=""></el-option>
              <el-option v-for="(item, index) in leibieOptions" v-bind:key="item.id" :label="item.mingcheng" :value="item.id">
              </el-option>
            </el-select>
          </div>

          <el-button class="dy-list-search-button" icon="el-icon-search" type="success" @click="search">查{{ '\u3000' }}询</el-button>
        </el-row>
        <el-row class="dy-list-search-el-form-row-2">
          <el-button class="dy-list-batchdelete-button" :disabled="dataListSelections.length <= 0" type="danger" icon="el-icon-delete" @click="shipinDeleteHandler()">批量删除</el-button>
          <!--将数据导出Excel文件-->
          <el-button type="info" icon="el-icon-download" @click="exportExcel" v-show="false">Excel 导出</el-button>
            <!--上传Excel文件批量导入-->
            <excel-file-upload action="shipin/excelImport" :limit="1" :multiple="true" style="margin-left: 20px;" v-show="false"></excel-file-upload>
        </el-row>
      </el-form>
      <!--数据列表区域-->
      <el-table class="dy-list-el-table" :stripe='true' :data="dataList" v-loading="dataListLoading"
      @selection-change="selectionChangeHandler" :border="true">
        <el-table-column v-if="true" type="selection" width="60"></el-table-column>
        <el-table-column label="序号" v-if="true" type="index" width="70" />
          <el-table-column label="名称">
            <template slot-scope="scope">
              {{ scope.row.biaoti }}
            </template>
          </el-table-column>
          <el-table-column label="封面">
            <template slot-scope="scope">
              <div v-if="scope.row.image">
                <img :src="getFileSrc(scope.row.image)" width="80" height="80">
              </div>
              <div v-else>暂无图片</div>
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
          <el-table-column label="类别">
            <template slot-scope="scope">
              <div v-if="scope.row.leibie && scope.row.leibie.mingcheng">{{ scope.row.leibie.mingcheng }}</div>
              <div v-else>--</div>
            </template>
          </el-table-column>
          <el-table-column label="点击量">
            <template slot-scope="scope">
              {{ scope.row.dianjicishu }}
            </template>
          </el-table-column>
          <el-table-column label="时间">
            <template slot-scope="scope">
              {{ scope.row.shijian }}
            </template>
          </el-table-column>

        <el-table-column width="350" label="操作">
          <template slot-scope="scope">

            <el-button v-show="true" class="dy-list-detail-button" type="success" icon="el-icon-info" size="mini" @click="shipinDetailHandler(scope.row.id)">详情</el-button>
            <el-button v-show="true" class="dy-list-update-button" type="primary" icon="el-icon-edit" size="mini" @click="shipinSetHandler(scope.row.id)">修改</el-button>
            <el-button v-show="true" class="dy-list-delete-button" type="danger" icon="el-icon-delete" size="mini" @click="shipinDeleteHandler(scope.row.id)">删除</el-button>
              <!-- <el-button class="dy-list-chakan-button" type="success" icon="el-icon-tickets" size="mini" @click="pinglunChakanHandler(scope.row.id)">评论查看</el-button> -->
              <!-- <el-button class="dy-list-add-button" type="success" icon="el-icon-circle-plus" size="mini" @click="pinglunAddHandler(scope.row.id, scope.row.biaoti)">评论添加</el-button> -->
              <!-- <el-button class="dy-list-chakan-button" type="success" icon="el-icon-tickets" size="mini" @click="shoucangChakanHandler(scope.row.id)">收藏查看</el-button> -->
              <!-- <el-button class="dy-list-add-button" type="success" icon="el-icon-circle-plus" size="mini" @click="shoucangAddHandler(scope.row.id, scope.row.biaoti)">收藏添加</el-button> -->

              <!-- <el-button class="dy-list-chakan-button" type="success" icon="el-icon-tickets" size="mini" @click="toLeibieDetail(scope.row.leibieid)">类别查看</el-button> -->

          </template>
        </el-table-column>
      </el-table>
      <!--分页组件-->
      <el-pagination class="dy-list-el-pagination" :layout="layouts.join()" @size-change="sizeChangeHandle"
      @current-change="currentChangeHandle" :current-page="pageIndex" :page-sizes="[8, 10, 20, 30, 50]"
      :page-size="pageSize" :total="totalPage" prev-text="<上一页" next-text="下一页>"></el-pagination>
    </template>
    <!--支付-->
    <zhifu v-if="zhifuFlag" :parent="this" ref="zhifu"></zhifu>
    <!-- 早教课程修改-->
    <shipin-set v-if="shipinSetFlag" :parent="this" ref="shipinSet"></shipin-set>
    <!-- 早教课程详情-->
    <shipin-detail v-if="shipinDetailFlag" :parent="this" ref="shipinDetail"></shipin-detail>
    <!-- 早教课程评论查看-->
    <shipin-pinglun-chakan v-if="shipinPinglunChakanFlag" :parent="this" ref="shipinPinglunChakan"></shipin-pinglun-chakan>
    <!-- 早教课程评论添加-->
    <shipin-pinglun-add v-if="shipinPinglunAddFlag" :parent="this" ref="shipinPinglunAdd"></shipin-pinglun-add>
    <!-- 早教课程收藏查看-->
    <shipin-shoucang-chakan v-if="shipinShoucangChakanFlag" :parent="this" ref="shipinShoucangChakan"></shipin-shoucang-chakan>
    <!-- 早教课程收藏添加-->
    <shipin-shoucang-add v-if="shipinShoucangAddFlag" :parent="this" ref="shipinShoucangAdd"></shipin-shoucang-add>

    <!-- 类别详情-->
    <leibie-detail v-if="leibieDetailFlag" :parent="this" ref="leibieDetail"></leibie-detail>

  </div>
</template>
<script>
import Zhifu from "../../../components/common/zhifu.vue"
import ShipinSet from "./shipin-set"
import ShipinDetail from "./shipin-detail"
import ShipinPinglunChakan from './shipin-pinglun-chakan'
import ShipinPinglunAdd from './shipin-pinglun-add'
import ShipinShoucangChakan from './shipin-shoucang-chakan'
import ShipinShoucangAdd from './shipin-shoucang-add'

import LeibieDetail from '../leibie/leibie-detail'

export default {
  data() {
    return {
      searchForm: {
        key: ""
      },
      dataList: [],
      pageIndex: 1,
      pageSize: 8,
      totalPage: 0,
      dataListLoading: false,
      dataListSelections: [],
      showFlag: true,
      zhifuFlag: false,
      shipinSetFlag: false,
      shipinDetailFlag: false,
      shipinPinglunChakanFlag: false,
      shipinPinglunAddFlag: false,
      shipinShoucangChakanFlag: false,
      shipinShoucangAddFlag: false,

      leibieDetailFlag: false,

      layouts: ["total", "prev", "pager", "next", "sizes", "jumper"],
      xingbieOptions: ["男","女"],
      typeOptions: this.$userstypes,
      shenheDFLTOptions: ["是","否"],
      zhuangtaiDFLTOptions: ["未审核","已通过","未通过"],
      shenpiDFLTOptions: ["未审核","已通过","未通过"],
      zhifuDFLTOptions: ["未支付","已支付"],
      leibieOptions: [],

    };
  },
  created() {
    this.init();
    this.getDataList();
  },
  mounted() {
  },
  filters: {
    htmlfilter: function (val) {
      return val.replace(/<[^>]*>/g).replace(/undefined/g, '');
    }
  },
  components: {
    Zhifu,
    ShipinSet,
    ShipinDetail,
    ShipinPinglunChakan,
    ShipinPinglunAdd,
    ShipinShoucangChakan,
    ShipinShoucangAdd,

    LeibieDetail,

  },
  methods: {
    //页面初始化
    init() {
      this.getLeibieList();

    },

    //点击搜索按钮方法
    search() {
      this.pageIndex = 1;
      this.getDataList();
    },

    // 获取早教课程分页数据列表
    getDataList() {
      this.dataListLoading = true;
      let params = {
        pageNo: this.pageIndex, //页码
        pageSize: this.pageSize, //页大小
        sortProperty: 'id',      //排序列
        orderType: 'desc',      //排序方式
      }
      //搜索表单数据组装
      if (this.searchForm.biaoti != '' && this.searchForm.biaoti != undefined) {
        params['biaoti'] = this.searchForm.biaoti
      }
      if (this.searchForm.leibieid != '' && this.searchForm.leibieid != undefined) {
        params['leibieid'] = this.searchForm.leibieid
      }

      this.$http({
        url: "shipin/mana",
        method: "get",
        params: params
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.dataList = data.data.records;
          this.totalPage = data.data.total;
        } else {
          this.dataList = [];
          this.totalPage = 0;
        }
        this.dataListLoading = false;
      });
    },

    //早教课程审核
    shipinShenhe(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shipin/shenhe`,
          method: "post",
          data: params
        }).then(({ data }) => {
          if (data && data.code === 0) {
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.search();
              }
            });
          } else {
            this.$message.error(data.message);
          }
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消操作'
        });
      });
    },

    //更新早教课程状态
    shipinSetzhuangtai(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shipin/setzhuangtai`,
          method: "post",
          data: params
        }).then(({ data }) => {
          if (data && data.code === 0) {
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.search();
              }
            });
          } else {
            this.$message.error(data.message);
          }
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消操作'
        });
      });
    },

    //早教课程审批
    shipinShenpi(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shipin/shenpi`,
          method: "post",
          data: params
        }).then(({ data }) => {
          if (data && data.code === 0) {
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.search();
              }
            });
          } else {
            this.$message.error(data.message);
          }
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消操作'
        });
      });
    },

    //早教课程支付
    shipinZhifu(tid, property, jine) {
      this.showFlag = false;
      this.zhifuFlag = true;
      this.$nextTick(() => {
        this.$refs.zhifu.init(tid, 'shipin', property, jine);
      });
    },

    // 删除或批量删除早教课程方法
    shipinDeleteHandler(id) {
      var ids = id
        ? [Number(id)]
        : this.dataListSelections.map(item => {
          return Number(item.id);
        });
      let confirmText = id ? "删除" : "批量删除";
      this.$confirm(`确定进行[${confirmText}]操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: "shipin/delete",
          method: "post",
          data: ids
        }).then(({ data }) => {
          if (data && data.code === 0) {
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.search();
              }
            });
          } else {
            this.$message.error(data.message);
          }
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消' + confirmText
        });
      });
    },

    //跳转到早教课程详情页面
    shipinDetailHandler(id) {
      this.showFlag = false;
      this.shipinDetailFlag = true;
      this.$nextTick(() => {
        this.$refs.shipinDetail.init(id);
      });

    },

    //跳转到早教课程修改页面
    shipinSetHandler(id) {
      this.showFlag = false;
      this.shipinSetFlag = true;
      this.$nextTick(() => {
        this.$refs.shipinSet.init(id);
      });
    },

    //pageSize触发
    sizeChangeHandle(val) {
      this.pageSize = val;
      this.pageIndex = 1;
      this.getDataList();
    },
    //currentPage触发
    currentChangeHandle(val) {
      this.pageIndex = val;
      this.getDataList();
    },
    // 多选
    selectionChangeHandler(val) {
      this.dataListSelections = val;
    },
    // 下载
    download(fileUrl) {
      let url = this.$base.url + "/common/download?filename=" + fileUrl;
      url = encodeURI(url);
      window.open(url);
      // window.open(this.$base.url + fileUrl);
    },
    getFileSrc(fileUrl) {
      return this.$base.url + fileUrl;
    },

    //更新早教课程信息操作方法
    shipinSet(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shipin/set`,
          method: "post",
          data: params
        }).then(({ data }) => {
          if (data && data.code === 0) {
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.search();
              }
            });
          } else {
            this.$message.error(data.message);
          }
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消操作'
        });
      });
    },
    //excel导出
    exportExcel() {
      let url = this.$base.url + "/shipin/exportExcel";
      window.open(url);
    },


    //跳转到早教课程评论添加页面
    pinglunAddHandler(id, secondColunmValue) {
      this.showFlag = false;
      this.shipinPinglunAddFlag = true;
      this.$nextTick(() => {
        this.$refs.shipinPinglunAdd.init(id, secondColunmValue);
      });
    },

    //跳转到早教课程评论查看页面
    pinglunChakanHandler(id) {
      this.showFlag = false;
      this.shipinPinglunChakanFlag = true;
      this.$nextTick(() => {
        this.$refs.shipinPinglunChakan.init(id);
      });
    },
    //跳转到早教课程收藏添加页面
    shoucangAddHandler(id, secondColunmValue) {
      this.showFlag = false;
      this.shipinShoucangAddFlag = true;
      this.$nextTick(() => {
        this.$refs.shipinShoucangAdd.init(id, secondColunmValue);
      });
    },

    //跳转到早教课程收藏查看页面
    shoucangChakanHandler(id) {
      this.showFlag = false;
      this.shipinShoucangChakanFlag = true;
      this.$nextTick(() => {
        this.$refs.shipinShoucangChakan.init(id);
      });
    },


    //跳转到类别详情页面
    toLeibieDetail(id) {
      this.showFlag = false;
      this.leibieDetailFlag = true;
      this.$nextTick(() => {
        this.$refs.leibieDetail.init(id);
      });
    },


    //获取所有类别
    getLeibieList() {
      this.$http({
        url: "leibie/search",
        method: "get",
        params: null
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.leibieOptions = data.data;
        }
      });
    },
 
  }

};
</script>
<style lang="scss" scoped>

</style>

