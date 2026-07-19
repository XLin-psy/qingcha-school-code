<template>
  <div>
    <template v-if="this.parent.shipinShoucangChakanFlag && showFlag">
      <!--搜索表单区域-->
      <el-form :inline="true" :model="searchForm" class="dy-list-search-el-form" v-if="false">
        <el-row class="dy-list-search-el-form-row">
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">视频名称</label>
            <el-select v-model="searchForm.shipinid" placeholder="请选择视频名称" clearable>
              <el-option label="全部" value=""></el-option>
              <el-option v-for="(item, index) in shipinOptions" v-bind:key="item.id" :label="item.biaoti" :value="item.id">
              </el-option>
            </el-select>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">用户</label>
            <el-select v-model="searchForm.usersid" placeholder="请选择用户" clearable>
              <el-option label="全部" value=""></el-option>
              <el-option v-for="(item, index) in usersOptions" v-bind:key="item.id" :label="item.loginname" :value="item.id">
              </el-option>
            </el-select>
          </div>

          <el-button class="dy-list-search-button" icon="el-icon-search" type="success" @click="search">查{{ '\u3000' }}询</el-button>
        </el-row>
        <!-- <el-row class="dy-list-search-el-form-row-2">
            <el-button class="dy-list-batchdelete-button" :disabled="dataListSelections.length <= 0" type="danger" icon="el-icon-delete" @click="shoucangDeleteHandler()">批量删除</el-button>
        </el-row> -->
      </el-form>
      <!--数据列表区域-->
      <el-table class="dy-list-el-table" :stripe='true' :data="dataList" v-loading="dataListLoading"
      @selection-change="selectionChangeHandler" :border="true">
        <el-table-column v-if="false" type="selection" width="60"></el-table-column>
        <el-table-column label="序号" v-if="true" type="index" width="70" />
        <el-table-column label="时间">
          <template slot-scope="scope">
            {{ scope.row.shijian }}
          </template>
        </el-table-column>
        <el-table-column label="视频名称">
          <template slot-scope="scope">
            <div v-if="scope.row.shipin && scope.row.shipin.biaoti">{{ scope.row.shipin.biaoti }}</div>
            <div v-else>--</div>
          </template>
        </el-table-column>
        <el-table-column label="用户">
          <template slot-scope="scope">
            <div v-if="scope.row.users && scope.row.users.loginname">{{ scope.row.users.loginname }}</div>
            <div v-else>--</div>
          </template>
        </el-table-column>

        <el-table-column width="350" label="操作">
          <template slot-scope="scope">

            <el-button class="dy-list-detail-button" type="success" icon="el-icon-info" size="mini" @click="shoucangDetailHandler(scope.row.id)">详情</el-button>
            <!-- <el-button class="dy-list-update-button" type="primary" icon="el-icon-edit" size="mini" @click="shoucangSetHandler(scope.row.id)">修改</el-button> -->
            <!-- <el-button class="dy-list-delete-button" type="danger" icon="el-icon-delete" size="mini" @click="shoucangDeleteHandler(scope.row.id)">删除</el-button> -->

              <!-- <el-button class="dy-list-chakan-button" type="success" icon="el-icon-tickets" size="mini" @click="toShipinDetail(scope.row.shipinid)">早教课程查看</el-button> -->
              <!-- <el-button class="dy-list-chakan-button" type="success" icon="el-icon-tickets" size="mini" @click="toUsersDetail(scope.row.usersid)">用户查看</el-button> -->

          </template>
        </el-table-column>
      </el-table>
      <!--分页组件-->
      <el-pagination class="dy-list-el-pagination" :layout="layouts.join()" @size-change="sizeChangeHandle"
      @current-change="currentChangeHandle" :current-page="pageIndex" :page-sizes="[8, 10, 20, 30, 50]"
      :page-size="pageSize" :total="totalPage" prev-text="<上一页" next-text="下一页>"></el-pagination>
      <el-button class="dy-back-button" style="margin: 10px 44% !important;" @click="back">返回</el-button>
    </template>
    <!--支付-->
    <zhifu v-if="zhifuFlag" :parent="this" ref="zhifu"></zhifu>
    <!-- 收藏修改-->
    <shoucang-set v-if="shoucangSetFlag" :parent="this" ref="shoucangSet"></shoucang-set>
    <!-- 收藏详情-->
    <shoucang-detail v-if="shoucangDetailFlag" :parent="this" ref="shoucangDetail"></shoucang-detail>

    <!-- 早教课程详情-->
    <shipin-detail v-if="shipinDetailFlag" :parent="this" ref="shipinDetail"></shipin-detail>
    <!-- 用户详情-->
    <users-detail v-if="usersDetailFlag" :parent="this" ref="usersDetail"></users-detail>

  </div>
</template>
<script>
import Zhifu from "../../../components/common/zhifu.vue"
import ShoucangSet from "../shoucang/shoucang-set"
import ShoucangDetail from "../shoucang/shoucang-detail"

import ShipinDetail from '../shipin/shipin-detail'
import UsersDetail from '../users/users-detail'

export default {
  data() {
    return {
      searchForm: {
        key: ""
      },
      shipinid: 0,
      dataList: [],
      pageIndex: 1,
      pageSize: 8,
      totalPage: 0,
      dataListLoading: false,
      dataListSelections: [],
      showFlag: true,
      zhifuFlag: false,
      shoucangSetFlag: false,
      shoucangDetailFlag: false,

      shipinDetailFlag: false,
      usersDetailFlag: false,

      layouts: ["total", "prev", "pager", "next", "sizes", "jumper"],
      xingbieOptions: ["男","女"],
      typeOptions: this.$userstypes,
      shenheDFLTOptions: ["是","否"],
      zhuangtaiDFLTOptions: ["未审核","已通过","未通过"],
      shenpiDFLTOptions: ["未审核","已通过","未通过"],
      zhifuDFLTOptions: ["未支付","已支付"],
      shipinOptions: [],
      usersOptions: [],

    };
  },
  props: ["parent"],
  created() {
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
    ShoucangSet,
    ShoucangDetail,

    ShipinDetail,
    UsersDetail,

  },
  methods: {
    // 返回按钮事件
    back() {
      if (this.parent) {
        this.parent.showFlag = true;
        this.parent.shipinShoucangChakanFlag = false;
      } else {
        this.$router.push('/');
      }
    },
    //页面初始化
    init(id) {
      if (id) {
        this.shipinid = id;
      }
      this.getDataList();
      this.getShipinList();
      this.getUsersList();

    },

    //点击搜索按钮方法
    search() {
      this.pageIndex = 1;
      this.getDataList();
    },

    // 获取收藏分页数据列表
    getDataList() {
      this.dataListLoading = true;
      let params = {
        pageNo: this.pageIndex, //页码
        pageSize: this.pageSize, //页大小
        sortProperty: 'id',      //排序列
        orderType: 'desc',      //排序方式
        shipinid: this.shipinid,
      }
      //搜索表单数据组装
      if (this.searchForm.shipinid != '' && this.searchForm.shipinid != undefined) {
        params['shipinid'] = this.searchForm.shipinid
      }
      if (this.searchForm.usersid != '' && this.searchForm.usersid != undefined) {
        params['usersid'] = this.searchForm.usersid
      }

      this.$http({
        url: "shoucang/chakan",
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

    // 删除或批量删除收藏方法
    shoucangDeleteHandler(id) {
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
          url: "shoucang/delete",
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

    //跳转到收藏详情页面
    shoucangDetailHandler(id) {
      this.showFlag = false;
      this.shoucangDetailFlag = true;
      this.$nextTick(() => {
        this.$refs.shoucangDetail.init(id);
      });

    },

    //跳转到收藏修改页面
    shoucangSetHandler(id) {
      this.showFlag = false;
      this.shoucangSetFlag = true;
      this.$nextTick(() => {
        this.$refs.shoucangSet.init(id);
      });
    },

    
    //收藏审核
    shoucangShenhe(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shoucang/shenhe`,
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
          message: '已取消' + tname + '操作'
        });
      });
    },
    //收藏更新状态
    shoucangSetZhuangtai(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shoucang/setzhuangtai`,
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
          message: '已取消' + tname + '操作'
        });
      });
    },
    //收藏审批
    shoucangShenpi(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shoucang/shenpi`,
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
          message: '已取消' + tname + '操作'
        });
      });
    },
    //更新收藏信息操作方法
    shoucangZhifu(tid,tname,property,value) {
      this.showFlag = false;
      this.zhifuFlag = true;
      this.$nextTick(() => {
        this.$refs.pay.init(jine);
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
    //更新收藏信息操作方法
    shoucangSet(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `shoucang/set`,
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
          message: '已取消' + tname + '操作'
        });
      });
    },


    //跳转到早教课程详情页面
    toShipinDetail(id) {
      this.showFlag = false;
      this.shipinDetailFlag = true;
      this.$nextTick(() => {
        this.$refs.shipinDetail.init(id);
      });
    },
    //跳转到用户详情页面
    toUsersDetail(id) {
      this.showFlag = false;
      this.usersDetailFlag = true;
      this.$nextTick(() => {
        this.$refs.usersDetail.init(id);
      });
    },


    //获取所有视频名称
    getShipinList() {
      this.$http({
        url: "shipin/search",
        method: "get",
        params: null
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.shipinOptions = data.data;
        }
      });
    },
    //获取所有用户
    getUsersList() {
      this.$http({
        url: "users/search",
        method: "get",
        params: null
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.usersOptions = data.data;
        }
      });
    },
 
  }

};
</script>
<style lang="scss" scoped>

</style>
