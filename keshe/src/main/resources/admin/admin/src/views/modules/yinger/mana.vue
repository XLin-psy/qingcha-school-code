<template>
  <div class="dy-admin-router-view-div">
    <template v-if="showFlag">
      <!--搜索表单区域-->
      <el-form :inline="true" :model="searchForm" class="dy-list-search-el-form">
        <el-row class="dy-list-search-el-form-row">
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">姓名</label>
            <el-input style="width: auto;" suffix-icon="el-icon-search" v-model="searchForm.xingming" placeholder="请输入姓名" clearable></el-input>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">性别</label>
            <el-select v-model="searchForm.xingbie" placeholder="请选择性别" clearable>
              <el-option label="全部" value=""></el-option>
              <el-option v-for="(item, index) in xingbieOptions" v-bind:key="item" :label="item" :value="item">
              </el-option>
            </el-select>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">年龄</label>
            <el-input style="width: auto;" suffix-icon="el-icon-search" v-model="searchForm.nianling" placeholder="请输入年龄" clearable></el-input>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">身高</label>
            <el-input style="width: auto;" suffix-icon="el-icon-search" v-model="searchForm.shengao" placeholder="请输入身高" clearable></el-input>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">体重</label>
            <el-input style="width: auto;" suffix-icon="el-icon-search" v-model="searchForm.tizhong" placeholder="请输入体重" clearable></el-input>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">性格</label>
            <el-input style="width: auto;" suffix-icon="el-icon-search" v-model="searchForm.xingge" placeholder="请输入性格" clearable></el-input>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">出生日期</label>
            <el-date-picker style="width: auto;" v-model="searchForm.riqi" type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="请选择出生日期"></el-date-picker>
          </div>
          <div class="dy-list-search-el-form-row-div">
            <label class="dy-list-search-el-form-row-div-label">家长</label>
            <el-select v-model="searchForm.usersid" placeholder="请选择家长" clearable>
              <el-option label="全部" value=""></el-option>
              <el-option v-for="(item, index) in usersOptions" v-bind:key="item.id" :label="item.loginname" :value="item.id">
              </el-option>
            </el-select>
          </div>

          <el-button class="dy-list-search-button" icon="el-icon-search" type="success" @click="search">查{{ '\u3000' }}询</el-button>
        </el-row>
        <el-row class="dy-list-search-el-form-row-2">
          <el-button class="dy-list-batchdelete-button" :disabled="dataListSelections.length <= 0" type="danger" icon="el-icon-delete" @click="yingerDeleteHandler()">批量删除</el-button>
          <!--将数据导出Excel文件-->
          <el-button type="info" icon="el-icon-download" @click="exportExcel" v-show="false">Excel 导出</el-button>
            <!--上传Excel文件批量导入-->
            <excel-file-upload action="yinger/excelImport" :limit="1" :multiple="true" style="margin-left: 20px;" v-show="false"></excel-file-upload>
        </el-row>
      </el-form>
      <!--数据列表区域-->
      <el-table class="dy-list-el-table" :stripe='true' :data="dataList" v-loading="dataListLoading"
      @selection-change="selectionChangeHandler" :border="true">
        <el-table-column v-if="true" type="selection" width="60"></el-table-column>
        <el-table-column label="序号" v-if="true" type="index" width="70" />
          <el-table-column label="姓名">
            <template slot-scope="scope">
              {{ scope.row.xingming }}
            </template>
          </el-table-column>
          <el-table-column label="性别">
            <template slot-scope="scope">
              {{ scope.row.xingbie }}
            </template>
          </el-table-column>
          <el-table-column label="年龄">
            <template slot-scope="scope">
              {{ scope.row.nianling }}
            </template>
          </el-table-column>
          <el-table-column label="身高">
            <template slot-scope="scope">
              {{ scope.row.shengao }}
            </template>
          </el-table-column>
          <el-table-column label="体重">
            <template slot-scope="scope">
              {{ scope.row.tizhong }}
            </template>
          </el-table-column>
          <el-table-column label="性格">
            <template slot-scope="scope">
              {{ scope.row.xingge }}
            </template>
          </el-table-column>
          <el-table-column label="出生日期">
            <template slot-scope="scope">
              {{ scope.row.riqi }}
              <!--如果要显示逾期提醒,则解开下面代码,规则:默认日期小于当前时间,显示逾期提醒,如果要和其它日期时间比较,将new Date()替换成 Date.parse('其它日期时间'),例如:Date.parse('2024-01-01') -->
              <!-- <br /><span v-show="Date.parse(scope.row.riqi) < new Date()" style="color: red;">逾期提醒</span> -->
            </template>
          </el-table-column>
          <el-table-column label="家长">
            <template slot-scope="scope">
              <div v-if="scope.row.users && scope.row.users.loginname">{{ scope.row.users.loginname }}</div>
              <div v-else>--</div>
            </template>
          </el-table-column>

        <el-table-column width="350" label="操作">
          <template slot-scope="scope">

            <el-button v-show="true" class="dy-list-detail-button" type="success" icon="el-icon-info" size="mini" @click="yingerDetailHandler(scope.row.id)">详情</el-button>
            <el-button v-show="true" class="dy-list-update-button" type="primary" icon="el-icon-edit" size="mini" @click="yingerSetHandler(scope.row.id)">修改</el-button>
            <el-button v-show="true" class="dy-list-delete-button" type="danger" icon="el-icon-delete" size="mini" @click="yingerDeleteHandler(scope.row.id)">删除</el-button>
              <!-- <el-button class="dy-list-chakan-button" type="success" icon="el-icon-tickets" size="mini" @click="chengzhangChakanHandler(scope.row.id)">成长记录查看</el-button> -->
              <!-- <el-button class="dy-list-add-button" type="success" icon="el-icon-circle-plus" size="mini" @click="chengzhangAddHandler(scope.row.id, scope.row.xingming)">成长记录添加</el-button> -->

              <!-- <el-button class="dy-list-chakan-button" type="success" icon="el-icon-tickets" size="mini" @click="toUsersDetail(scope.row.usersid)">用户查看</el-button> -->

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
    <!-- 婴儿信息修改-->
    <yinger-set v-if="yingerSetFlag" :parent="this" ref="yingerSet"></yinger-set>
    <!-- 婴儿信息详情-->
    <yinger-detail v-if="yingerDetailFlag" :parent="this" ref="yingerDetail"></yinger-detail>
    <!-- 婴儿信息成长记录查看-->
    <yinger-chengzhang-chakan v-if="yingerChengzhangChakanFlag" :parent="this" ref="yingerChengzhangChakan"></yinger-chengzhang-chakan>
    <!-- 婴儿信息成长记录添加-->
    <yinger-chengzhang-add v-if="yingerChengzhangAddFlag" :parent="this" ref="yingerChengzhangAdd"></yinger-chengzhang-add>

    <!-- 用户详情-->
    <users-detail v-if="usersDetailFlag" :parent="this" ref="usersDetail"></users-detail>

  </div>
</template>
<script>
import Zhifu from "../../../components/common/zhifu.vue"
import YingerSet from "./yinger-set"
import YingerDetail from "./yinger-detail"
import YingerChengzhangChakan from './yinger-chengzhang-chakan'
import YingerChengzhangAdd from './yinger-chengzhang-add'

import UsersDetail from '../users/users-detail'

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
      yingerSetFlag: false,
      yingerDetailFlag: false,
      yingerChengzhangChakanFlag: false,
      yingerChengzhangAddFlag: false,

      usersDetailFlag: false,

      layouts: ["total", "prev", "pager", "next", "sizes", "jumper"],
      xingbieOptions: ["男","女"],
      typeOptions: this.$userstypes,
      shenheDFLTOptions: ["是","否"],
      zhuangtaiDFLTOptions: ["未审核","已通过","未通过"],
      shenpiDFLTOptions: ["未审核","已通过","未通过"],
      zhifuDFLTOptions: ["未支付","已支付"],
      usersOptions: [],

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
    YingerSet,
    YingerDetail,
    YingerChengzhangChakan,
    YingerChengzhangAdd,

    UsersDetail,

  },
  methods: {
    //页面初始化
    init() {
      this.getUsersList();

    },

    //点击搜索按钮方法
    search() {
      this.pageIndex = 1;
      this.getDataList();
    },

    // 获取婴儿信息分页数据列表
    getDataList() {
      this.dataListLoading = true;
      let params = {
        pageNo: this.pageIndex, //页码
        pageSize: this.pageSize, //页大小
        sortProperty: 'id',      //排序列
        orderType: 'desc',      //排序方式
      }
      //搜索表单数据组装
      if (this.searchForm.xingming != '' && this.searchForm.xingming != undefined) {
        params['xingming'] = this.searchForm.xingming
      }
      if (this.searchForm.xingbie != '' && this.searchForm.xingbie != undefined) {
        params['xingbie'] = this.searchForm.xingbie
      }
      if (this.searchForm.nianling != '' && this.searchForm.nianling != undefined) {
        params['nianling'] = this.searchForm.nianling
      }
      if (this.searchForm.shengao != '' && this.searchForm.shengao != undefined) {
        params['shengao'] = this.searchForm.shengao
      }
      if (this.searchForm.tizhong != '' && this.searchForm.tizhong != undefined) {
        params['tizhong'] = this.searchForm.tizhong
      }
      if (this.searchForm.xingge != '' && this.searchForm.xingge != undefined) {
        params['xingge'] = this.searchForm.xingge
      }
      if (this.searchForm.riqi != '' && this.searchForm.riqi != undefined) {
        params['riqi'] = this.searchForm.riqi
      }
      if (this.searchForm.usersid != '' && this.searchForm.usersid != undefined) {
        params['usersid'] = this.searchForm.usersid
      }

      this.$http({
        url: "yinger/mana",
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

    //婴儿信息审核
    yingerShenhe(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `yinger/shenhe`,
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

    //更新婴儿信息状态
    yingerSetzhuangtai(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `yinger/setzhuangtai`,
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

    //婴儿信息审批
    yingerShenpi(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `yinger/shenpi`,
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

    //婴儿信息支付
    yingerZhifu(tid, property, jine) {
      this.showFlag = false;
      this.zhifuFlag = true;
      this.$nextTick(() => {
        this.$refs.zhifu.init(tid, 'yinger', property, jine);
      });
    },

    // 删除或批量删除婴儿信息方法
    yingerDeleteHandler(id) {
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
          url: "yinger/delete",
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

    //跳转到婴儿信息详情页面
    yingerDetailHandler(id) {
      this.showFlag = false;
      this.yingerDetailFlag = true;
      this.$nextTick(() => {
        this.$refs.yingerDetail.init(id);
      });

    },

    //跳转到婴儿信息修改页面
    yingerSetHandler(id) {
      this.showFlag = false;
      this.yingerSetFlag = true;
      this.$nextTick(() => {
        this.$refs.yingerSet.init(id);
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

    //更新婴儿信息信息操作方法
    yingerSet(tid,tname,property,value) {
      let params = {};
      params['id'] = tid;
      params[property] = value;

      this.$confirm(`确定'${tname}'操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: `yinger/set`,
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
      let url = this.$base.url + "/yinger/exportExcel";
      window.open(url);
    },


    //跳转到婴儿信息成长记录添加页面
    chengzhangAddHandler(id, secondColunmValue) {
      this.showFlag = false;
      this.yingerChengzhangAddFlag = true;
      this.$nextTick(() => {
        this.$refs.yingerChengzhangAdd.init(id, secondColunmValue);
      });
    },

    //跳转到婴儿信息成长记录查看页面
    chengzhangChakanHandler(id) {
      this.showFlag = false;
      this.yingerChengzhangChakanFlag = true;
      this.$nextTick(() => {
        this.$refs.yingerChengzhangChakan.init(id);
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


    //获取所有家长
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

