<template>
  <div v-if="this.parent.leibieDetailFlag">
    <el-form class="dy-add-set-detail-el-form" ref="ruleForm" :model="ruleForm" label-width="110px">
      <el-form-item class="dy-add-set-detail-el-form-item" label="名称:">
        <el-input v-model="ruleForm.mingcheng" readonly></el-input>
      </el-form-item>

      <el-form-item class="dy-add-set-detail-el-form-item-2">
        <!-- <el-button class="dy-detail-add-button" @click="shipinAddHandler">早教课程添加</el-button> -->
        <!-- <el-button class="dy-detail-chakan-button" @click="shipinChakanHandler">早教课程查看</el-button> -->

        <el-button class="dy-back-button" @click="back">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
<script>
export default {
  data() {
    let self = this;
    return {
      id: '',
      ruleForm: {
        mingcheng: '',

      },
    };
  },
  props: ["parent"],
  computed: {
  },
  created() {
  },
  methods: {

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
    // 初始化
    init(id) {
      if (id) {
        this.id = id;
        this.info(id);
      }
    },
    // 返回按钮事件
    back() {
      this.parent.showFlag = true;
      this.parent.leibieSetFlag = false;
      this.parent.leibieDetailFlag = false;
      this.parent.leibieShipinChakanFlag = false;
      this.parent.leibieShipinAddFlag = false;

    },

    // 获取类别详情数据
    info(id) {
      this.$http({
        url: `leibie/info/${id}`,
        method: "get"
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
        } else {
          this.$message.error(data.message);
        }
      });
    },
    //跳转到类别早教课程查看页面
    shipinChakanHandler() {
      this.parent.showFlag = false;
      this.parent.leibieDetailFlag = false;
      this.parent.leibieShipinChakanFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.leibieShipinChakan.init(this.id);
      });
    },

    //跳转到类别早教课程添加页面
    shipinAddHandler() {
      this.parent.showFlag = false;
      this.parent.leibieDetailFlag = false;
      this.parent.leibieShipinAddFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.leibieShipinAdd.init(this.id, this.ruleForm.mingcheng);
      });
    },


  }
};
</script>
<style lang="scss" scoped>
.amap-wrapper {
  width: 100%;
  height: 500px;
}

.search-box {
  position: absolute;
}

.el-date-editor.el-input {
  width: auto;
}
</style>
