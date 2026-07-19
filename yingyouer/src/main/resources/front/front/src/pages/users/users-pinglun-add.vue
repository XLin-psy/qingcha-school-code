<template>
  <div>
    <!--面包屑-->
    <breadcrumb breadcrumbItemName="用户评论添加"></breadcrumb>
    <!--主体内容-->
    <div class="dy-add-detail-div">
      <div class="dy-add-detail-attr-div">
        <!--添加表单项-->
        <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="150px">
          <el-form-item class="dy-add-el-form-item" label="用户" prop="usersid">
            <el-select v-model="usersloginname" disabled>
              </el-select>
          </el-form-item>
          <el-form-item class="dy-add-el-form-item" label="标题" prop="biaoti">
          <el-input v-model="ruleForm.biaoti" placeholder="标题" clearable :readonly="ro.biaoti"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="视频名称" prop="shipinid">
          <el-select v-model="ruleForm.shipinid" placeholder="请选择视频名称">
            <el-option v-for="(item, index) in shipinOptions" v-bind:key="item.id" :label="item.biaoti"
              :value="item.id">
            </el-option>
          </el-select>
      </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="内容" prop="neirong">
          <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" placeholder="内容" v-model="ruleForm.neirong" :readonly="ro.neirong">
          </el-input>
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
      usersloginname: '',
      //父表实体
      usersDetail: {},
      ro: {
        biaoti: false,
        shipinid: false,
        neirong: false,
        shijian: false,
        usersid: false,

      },
      ruleForm: {
        usersid: '',
        biaoti: '',
        shipinid: '',
        neirong: '',
        shijian: this.getCurrentTime(1),

      },
      rules: {
        biaoti: [{ required: true, message: '标题不能为空', trigger: 'blur' },],
        shipinid: [{ required: true, message: '视频名称不能为空', trigger: 'blur' }, { validator: this.$validate.isIntNumer, trigger: 'blur' },],
        neirong: [],
        // neirong: [{ required: true, message: '内容不能为空', trigger: 'blur' },],
        shijian: [{ required: true, message: '时间不能为空', trigger: 'blur' },],
        usersid: [{ required: true, message: '用户不能为空', trigger: 'blur' }, { validator: this.$validate.isIntNumer, trigger: 'blur' },],

      },
        shipinOptions: [],

    };
  },
  computed: {

  },
  created() {
    this.init();
    this.getShipinList();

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
        this.ruleForm.usersid = this.$route.query.id;
        this.$http.get('users/detail/' + this.$route.query.id, {}).then(res => {
          if (res.data.code == 0) {
            this.usersDetail = res.data.data;
            //需要将父表的字段值填充到子表表单，参考如下代码：
            //this.ruleForm.usersid = this.usersDetail.id
          }
        });
      }
      if (this.$route.query.mingcheng) {
        this.usersloginname = this.$route.query.mingcheng;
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
          this.$http.post('pinglun/add', this.ruleForm).then(res => {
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
 
    //获取所有视频名称
    getShipinList() {
      this.$http.get('shipin/all',).then(res => {
        if (res && res.data.code == 0) {
          this.shipinOptions = res.data.data;
        }
      });
    },
 
  }
};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>

</style>
