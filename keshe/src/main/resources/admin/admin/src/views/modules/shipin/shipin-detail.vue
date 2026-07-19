<template>
  <div v-if="this.parent.shipinDetailFlag">
    <el-form class="dy-add-set-detail-el-form" ref="ruleForm" :model="ruleForm" label-width="110px">
      <el-form-item class="dy-add-set-detail-el-form-item" label="名称:">
        <el-input v-model="ruleForm.biaoti" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="封面:">
        <div v-if="ruleForm.image">
          <img :src="getFileSrc(ruleForm.image)" style="margin-right:20px;" width="300" height="200">
          <el-button class="el-icon-download" type="text" @click="download(ruleForm.image)">下载</el-button>
        </div>
        <div v-else>暂无图片</div>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="视频:">
        <div v-if="ruleForm.video">
          <video height="400" width="650" autoplay="autoplay" :src="getFileSrc(ruleForm.video)" controls="controls">
            您的浏览器不支持视频播放
          </video>
          <el-button class="el-icon-download" type="text" @click="download(ruleForm.video)">下载</el-button>
        </div>
        <div v-else>暂无视频</div>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="类别:">
        <el-input v-if="ruleForm.leibie && ruleForm.leibie.mingcheng" v-model="ruleForm.leibie.mingcheng" readonly></el-input>
        <div v-else>--</div>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="介绍:">
        <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" v-model="ruleForm.neirong" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="点击量:">
        <el-input v-model="ruleForm.dianjicishu" readonly></el-input>
      </el-form-item>
      <el-form-item class="dy-add-set-detail-el-form-item" label="时间:">
        <el-input v-model="ruleForm.shijian" readonly></el-input>
      </el-form-item>

      <el-form-item class="dy-add-set-detail-el-form-item-2">
        <!-- <el-button class="dy-detail-add-button" @click="pinglunAddHandler">评论添加</el-button> -->
        <!-- <el-button class="dy-detail-chakan-button" @click="pinglunChakanHandler">评论查看</el-button> -->
        <!-- <el-button class="dy-detail-add-button" @click="shoucangAddHandler">收藏添加</el-button> -->
        <!-- <el-button class="dy-detail-chakan-button" @click="shoucangChakanHandler">收藏查看</el-button> -->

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
        biaoti: '',
        image: '',
        video: '',
        leibie: { mingcheng: '' },
        neirong: '',
        dianjicishu: '',
        shijian: '',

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
      this.parent.shipinSetFlag = false;
      this.parent.shipinDetailFlag = false;
      this.parent.shipinPinglunChakanFlag = false;
      this.parent.shipinPinglunAddFlag = false;
      this.parent.shipinShoucangChakanFlag = false;
      this.parent.shipinShoucangAddFlag = false;

    },

    // 获取早教课程详情数据
    info(id) {
      this.$http({
        url: `shipin/info/${id}`,
        method: "get"
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
        } else {
          this.$message.error(data.message);
        }
      });
    },
    //跳转到早教课程评论查看页面
    pinglunChakanHandler() {
      this.parent.showFlag = false;
      this.parent.shipinDetailFlag = false;
      this.parent.shipinPinglunChakanFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.shipinPinglunChakan.init(this.id);
      });
    },

    //跳转到早教课程评论添加页面
    pinglunAddHandler() {
      this.parent.showFlag = false;
      this.parent.shipinDetailFlag = false;
      this.parent.shipinPinglunAddFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.shipinPinglunAdd.init(this.id, this.ruleForm.biaoti);
      });
    },

    //跳转到早教课程收藏查看页面
    shoucangChakanHandler() {
      this.parent.showFlag = false;
      this.parent.shipinDetailFlag = false;
      this.parent.shipinShoucangChakanFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.shipinShoucangChakan.init(this.id);
      });
    },

    //跳转到早教课程收藏添加页面
    shoucangAddHandler() {
      this.parent.showFlag = false;
      this.parent.shipinDetailFlag = false;
      this.parent.shipinShoucangAddFlag = true;
      this.$nextTick(() => {
        this.parent.$refs.shipinShoucangAdd.init(this.id, this.ruleForm.biaoti);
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
