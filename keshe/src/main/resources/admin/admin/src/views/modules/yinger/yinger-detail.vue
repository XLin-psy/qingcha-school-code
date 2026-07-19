<template>
  <div v-if="this.parent.yingerDetailFlag">
    <el-form class="dy-add-set-detail-el-form" ref="ruleForm" :model="ruleForm" label-width="110px">
      <el-form-item class="dy-add-set-detail-el-form-item" label="姓名:">
        <el-input v-model="ruleForm.xingming" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="性别:">
        <el-input v-model="ruleForm.xingbie" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="年龄:">
        <el-input v-model="ruleForm.nianling" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="身高:">
        <el-input v-model="ruleForm.shengao" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="体重:">
        <el-input v-model="ruleForm.tizhong" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="性格:">
        <el-input v-model="ruleForm.xingge" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="出生日期:">
        <el-input v-model="ruleForm.riqi" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="家长:">
        <el-input v-if="ruleForm.users && ruleForm.users.loginname" v-model="ruleForm.users.loginname" readonly></el-input>
        <div v-else>--</div>
      </el-form-item>

      <el-form-item class="dy-add-set-detail-el-form-item-2">
        <!-- <el-button class="dy-detail-add-button" @click="chengzhangAddHandler">成长记录添加</el-button> -->
        <!-- <el-button class="dy-detail-chakan-button" @click="chengzhangChakanHandler">成长记录查看</el-button> -->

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
        xingming: '',
        xingbie: '',
        nianling: '',
        shengao: '',
        tizhong: '',
        xingge: '',
        riqi: '',
        users: { loginname: '' },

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
      this.parent.yingerSetFlag = false;
      this.parent.yingerDetailFlag = false;
      this.parent.yingerChengzhangChakanFlag = false;
      this.parent.yingerChengzhangAddFlag = false;

    },

    // 获取婴儿信息详情数据
    info(id) {
      this.$http({
        url: `yinger/info/${id}`,
        method: "get"
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
        } else {
          this.$message.error(data.message);
        }
      });
    },
    //跳转到婴儿信息成长记录查看页面
    chengzhangChakanHandler() {
      this.parent.showFlag = false;
      this.parent.yingerDetailFlag = false;
      this.parent.yingerChengzhangChakanFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.yingerChengzhangChakan.init(this.id);
      });
    },

    //跳转到婴儿信息成长记录添加页面
    chengzhangAddHandler() {
      this.parent.showFlag = false;
      this.parent.yingerDetailFlag = false;
      this.parent.yingerChengzhangAddFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.yingerChengzhangAdd.init(this.id, this.ruleForm.xingming);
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
