<template>
  <div v-if="this.parent.zhifuFlag" class="container" :style='{ "margin": "0 200px 20px" }'>
    <el-alert class="custom-alert" :title="title" type="success" :closable="false" effect="dark" show-icon></el-alert>
    <div class="pay-type-content" style="display: flex;  justify-content: center;  align-items: center">
      <!--聚合支付-->
      <el-radio-group v-show="!qrcodeShow" v-model="zhifuForm.radio">
        <el-radio style="margin-bottom: 30px;width: 30%;" label="微信支付" :border="true" size="medium">
          <el-image style="width: 60px; height: 60px;vertical-align:middle;" :src="require('@/assets/pay/weixin.png')"
            fit="fill"></el-image>
          <span style="display: inline-block;margin-left: 10px">微信支付</span>
        </el-radio>
        <el-radio label="支付宝支付" style="width: 30%;" :border="true" size="medium">
          <el-image style="width: 60px; height: 60px;vertical-align: middle;" :src="require('@/assets/pay/zhifubao.png')"
            fit="fill"></el-image>
          <span style="display: inline-block;margin-left: 10px">支付宝支付</span>
        </el-radio>
        <el-radio label="中国建设银行支付" style="width: 30%;" :border="true" size="medium">
          <el-image style="width: 120px; height: 60px;vertical-align: middle;" :src="require('@/assets/pay/jianshe.png')"
            fit="fill"></el-image>
        </el-radio>
        <el-radio label="中国农业银行支付" style="width: 30%;" :border="true" size="medium">
          <el-image style="width: 126px; height: 60px;vertical-align: middle;" :src="require('@/assets/pay/nongye.png')"
            fit="fill"></el-image>
        </el-radio>
        <el-radio label="中国银行支付" style="width: 30%;" :border="true" size="medium">
          <el-image style="width: 140px; height: 60px;vertical-align: middle;" :src="require('@/assets/pay/zhongguo.png')"
            fit="fill"></el-image>
        </el-radio>
        <el-radio label="交通银行支付" style="width: 30%;" size="medium" :border="true">
          <el-image style="width: 120px; height: 60px;vertical-align: middle;" :src="require('@/assets/pay/jiaotong.png')"
            fit="fill"></el-image>
        </el-radio>
      </el-radio-group>
      <!--二维码支付-->
      <el-image v-show="qrcodeShow" style="max-width: 100%;  max-height: 100%;"
        :src="require('@/assets/pay/QRcode.png')"></el-image>


    </div>
    <div class="buton-content">
      <el-button @click="onSubmit" type="primary">确认支付</el-button>
      <el-button @click="back()">返回</el-button>
    </div>
  </div>
</template>
<script>
export default {
  data() {
    return {
      qrcodeShow: true, //默认显示二维码支付，改为false则为聚合支付展示效果
      title: '请支付',
      tableName: '',
      tid: 0,
      property: '',
      zhifuForm: {
        jine: '',
        radio: '微信支付'
      },
    };
  },
  props: ["parent"],
  created() {
    this.init();
  },
  mounted() {

  },
  methods: {
    // 初始化
    init(tid, tablename, property, jine) {
      if (tid) {
        this.tid = tid;
      }
      if (tablename) {
        this.tableName = tablename;
      }
      if (property) {
        this.property = property;
      }
      if (jine) {
        this.title = "请支付" + jine + "元";
        this.zhifuForm.jine = jine;
      }
    },
    onSubmit() {
      if (this.zhifuForm.radio == '') {
        this.$message({
          message: '请选择支付方式',
          type: 'error',
          duration: 1500
        });
        return;
      }
      let params = {};
      params['id'] = this.tid;
      params[this.property] = '已支付';
      this.$confirm(`确定<span style="color:red;margin:0 5px">支付</span>吗?`, "支付提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        dangerouslyUseHTMLString: true,
        roundButton:false,
        customClass:"zhifu-message-box",
        type: "warning",
      }).then(() => {
        this.$http({
          url: this.tableName + `/zhifu`,
          method: "post",
          data: params
        }).then(({ data }) => {
          if (data && data.code === 0) {
            this.$message({
              message: "支付成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.parent.showFlag = true;
                this.parent.zhifuFlag = false;
                this.parent.search();
              }
            });
          } else {
            this.$message.error(data.message);
          }
        });
      }).catch(() => {
        this.$message({
          type: 'info',
          duration: 1000,
          message: '已取消支付'
        });
      });
    },
    back() {
      if (this.parent) {
        this.parent.showFlag = true;
        this.parent.zhifuFlag = false;
      }
    },
  }
};
</script>
<style lang="scss" scoped>
.container {
  margin: 10px;
  font-size: 14px;

  span {
    width: 60px;
  }

  .top-content {
    display: flex;
    align-items: center;
    padding: 20px;
  }

  .price-content {
    display: flex;
    align-items: center;
    margin-top: 20px;
    padding-bottom: 20px;
    padding: 20px;
    border-bottom: 1px solid #eeeeee;
    font-size: 20px;
    font-weight: bold;
    color: red;
  }

  .pay-type-content {
    display: flex;
    align-items: center;
    margin-top: 20px;
    flex-wrap: wrap;

    span {
      width: 100px;
    }

    .pay-type-item {
      display: flex;
      align-items: center;
      justify-content: space-between;
      width: 300px;
      margin: 20px;
      border: 1px solid #eeeeee;
      padding: 20px;
      background: #fff;
    }
  }

  .buton-content {
    margin: 20px auto;
    display: flex;
    justify-content: center;
    align-items: center;
  }
}

.custom-alert /deep/ .el-alert__title {
  color: #fff;
  font-size: 18px;
  font-weight: bold;
}

.el-radio.is-bordered+.el-radio.is-bordered {
  margin-left: 0px;
}

.el-radio--medium.is-bordered {
  height: 88px;
  width: 10px;
  border-radius: 10px;
}
</style>
<style>
.zhifu-message-box {
  position: absolute !important;
  left: 40%;
  top: 5% !important;
}
</style>
