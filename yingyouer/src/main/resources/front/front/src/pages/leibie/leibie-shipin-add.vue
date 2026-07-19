<template>
  <div>
    <!--面包屑-->
    <breadcrumb breadcrumbItemName="类别早教课程添加"></breadcrumb>
    <!--主体内容-->
    <div class="dy-add-detail-div">
      <div class="dy-add-detail-attr-div">
        <!--添加表单项-->
        <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="150px">
          <el-form-item class="dy-add-el-form-item" label="类别" prop="leibieid">
            <el-select v-model="leibiemingcheng" disabled>
              </el-select>
          </el-form-item>
          <el-form-item class="dy-add-el-form-item" label="名称" prop="biaoti">
          <el-input v-model="ruleForm.biaoti" placeholder="名称" clearable :readonly="ro.biaoti"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="封面" prop="image">
          <file-upload tip="点击上传封面" action="common/uploadfile" :limit="1" :multiple="true" @change="imageUploadChange"></file-upload>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="视频" prop="video">
          <file-upload-new action="common/uploadfile" :limit="1" :multiple="true" @change="videoUploadChange" :fileUrls="ruleForm.video ? ruleForm.video : ''"></file-upload-new>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="介绍" prop="neirong">
          <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" placeholder="介绍" v-model="ruleForm.neirong" :readonly="ro.neirong">
          </el-input>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="点击量" prop="dianjicishu">
          <el-input v-model="ruleForm.dianjicishu" placeholder="点击量" clearable :readonly="ro.dianjicishu"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="时间" prop="shijian">
          <el-date-picker v-model="ruleForm.shijian" type="datetime" format="yyyy-MM-dd HH:mm:ss"
              value-format="yyyy-MM-dd HH:mm:ss" placeholder="时间" :readonly="ro.shijian">
          </el-date-picker>
        </el-form-item>

          <!--提交及返回按钮-->
          <el-form-item class="dy-add-el-form-item">
            <el-button class="dy-add-button" type="primary" @click="onSubmit">提交</el-button>
            <el-button class="dy-back-button" @click="back">返回</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      baseUrl: this.$config.baseUrl,
      xingbieOptions: ['男','女'],
      typeOptions: [{ value: '0', label: '管理' }, { value: '2', label: '用户' }],
      shenheDFLTOptions: ['否','是'],
      zhuangtaiDFLTOptions: ['未审核','已通过','未通过'],
      shenpiDFLTOptions: ['未审核','已通过','未通过'],
      zhifuDFLTOptions: ['未支付','已支付'],
      users: { loginname: localStorage.getItem('adminName') },
      leibiemingcheng: '',
      //父表实体
      leibieDetail: {},
      ro: {
        biaoti: false,
        image: false,
        video: false,
        leibieid: false,
        neirong: false,
        dianjicishu: false,
        shijian: false,

      },
      ruleForm: {
        leibieid: '',
        biaoti: '',
        image: '',
        video: '',
        neirong: '',
        dianjicishu: 0,
        shijian: this.getCurrentTime(1),

      },
      rules: {
        biaoti: [{ required: true, message: '名称不能为空', trigger: 'blur' },],
        image: [],
        // image: [{ required: true, message: '封面不能为空', trigger: 'blur' },],
        video: [],
        // video: [{ required: true, message: '视频不能为空', trigger: 'blur' },],
        leibieid: [{ required: true, message: '类别不能为空', trigger: 'blur' }, { validator: this.$validate.isIntNumer, trigger: 'blur' },],
        neirong: [],
        // neirong: [{ required: true, message: '介绍不能为空', trigger: 'blur' },],
        dianjicishu: [],
        // dianjicishu: [{ required: true, message: '点击量不能为空', trigger: 'blur' },],
        shijian: [{ required: true, message: '时间不能为空', trigger: 'blur' },],

      },

    };
  },
  computed: {

  },
  created() {
    this.init();

  },
  methods: {
    //获取当前日期或时间（yyyy-MM-dd 或 yyyy-MM-dd hh:mm:ss）
    getCurrentTime(type) {
      var date = new Date();
      var year = date.getFullYear();
      /* 在日期格式中，月份是从0开始的，因此要加0
       * 使用三元表达式在小于10的前面加0，以达到格式统一  如 09:11:05
       * */
      var month = date.getMonth() + 1 < 10 ? "0" + (date.getMonth() + 1) : date.getMonth() + 1;
      var day = date.getDate() < 10 ? "0" + date.getDate() : date.getDate();
      var hours = date.getHours() < 10 ? "0" + date.getHours() : date.getHours();
      var minutes = date.getMinutes() < 10 ? "0" + date.getMinutes() : date.getMinutes();
      var seconds = date.getSeconds() < 10 ? "0" + date.getSeconds() : date.getSeconds();
      if (type && type == 1) {
        // 拼接
        return year + "-" + month + "-" + day + " " + hours + ":" + minutes + ":" + seconds;
      } else {
        return year + "-" + month + "-" + day
      }
    },
    typeChange(value) {
      // 
      console.log(value);
      let obj = {};
      obj = this.typeOptions.find((item) => { // 这里的userList就是上面遍历的数据源
        return item.value === value; // 筛选出匹配数据
      });
      console.log(obj.label);
      this.ruleForm.typename = obj.label;
    },
    // 初始化
    init() {
      if (this.$route.query.id) {
        this.ruleForm.leibieid = this.$route.query.id;
        this.$http.get('leibie/detail/' + this.$route.query.id, {}).then(res => {
          if (res.data.code == 0) {
            this.leibieDetail = res.data.data;
            //需要将父表的字段值填充到子表表单，参考如下代码：
            //this.ruleForm.leibieid = this.leibieDetail.id
          }
        });
      }
      if (this.$route.query.mingcheng) {
        this.leibiemingcheng = this.$route.query.mingcheng;
      }
      this.$http.get('users/session').then(({ data }) => {
        if (data && data.code === 0) {
          // this.users = data.data;
          this.ruleForm.usersid = data.data.id;
          localStorage.setItem("users", data.data);
          localStorage.setItem("usersid", data.data.id);
        } else {
          let message = this.$message
          message.error(data.message);
        }
      });
    },

    // 提交
    onSubmit() {
      this.$refs["ruleForm"].validate(valid => {
        if (valid) {
          this.$http.post('shipin/add', this.ruleForm).then(res => {
            if (res.data.code == 0) {
              this.$message({
                message: '操作成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.$router.go(-1);
                }
              });
            } else {
              this.$message({
                message: res.data.message,
                type: 'error',
                duration: 1500
              });
            }
          });
        }
      });
    },
    // 获取uuid
    getUUID() {
      return new Date().getTime();
    },
    // 返回
    back() {
      this.$router.go(-1);
    },
    //封面上传回调
    imageUploadChange(fileUrl) {
      this.ruleForm.image= fileUrl;
    },
    //视频上传回调
    videoUploadChange(fileUrl) {
      this.ruleForm.video= fileUrl;
    },
 
 
  }
};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>

</style>
