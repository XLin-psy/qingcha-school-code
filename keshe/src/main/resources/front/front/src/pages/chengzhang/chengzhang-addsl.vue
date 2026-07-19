<template>
  <div>
    <!--面包屑-->
    <breadcrumb breadcrumbItemName="成长记录添加"></breadcrumb>
    <!--主体内容-->
    <div class="dy-add-detail-div">
      <div class="dy-add-detail-attr-div">
        <!--添加表单项-->
        <el-form ref="ruleForm" :model="ruleForm" :rules="rules" label-width="150px">
          <el-form-item class="dy-add-el-form-item" label="姓名" prop="yingerid">
          <el-select v-model="ruleForm.yingerid" placeholder="请选择姓名">
            <el-option v-for="(item, index) in yingerOptions" v-bind:key="item.id" :label="item.xingming"
              :value="item.id">
            </el-option>
          </el-select>
      </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="身高" prop="shengao">
          <el-input v-model="ruleForm.shengao" placeholder="身高" clearable :readonly="ro.shengao"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="体重" prop="tizhong">
          <el-input v-model="ruleForm.tizhong" placeholder="体重" clearable :readonly="ro.tizhong"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="医疗记录" prop="neirong">
          <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" placeholder="医疗记录" v-model="ruleForm.neirong" :readonly="ro.neirong">
          </el-input>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="添加日期" prop="riqi">
          <el-date-picker v-model="ruleForm.riqi" type="date" format="yyyy-MM-dd"
              value-format="yyyy-MM-dd" placeholder="添加日期" :readonly="ro.riqi">
          </el-date-picker>
        </el-form-item>
        <el-form-item class="dy-add-el-form-item" label="家长" prop="usersid">
          <el-select v-model="ruleForm.usersid" placeholder="请选择家长">
            <el-option v-for="(item, index) in usersOptions" v-bind:key="item.id" :label="item.loginname"
              :value="item.id">
            </el-option>
          </el-select>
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
      ro: {
        yingerid: false,
        shengao: false,
        tizhong: false,
        neirong: false,
        riqi: false,
        usersid: false,

      },
      ruleForm: {
        yingerid: '',
        shengao: '',
        tizhong: '',
        neirong: '',
        riqi: this.getCurrentTime(),
        usersid: localStorage.getItem('usersid'),

      },
      rules: {
        yingerid: [{ required: true, message: '姓名不能为空', trigger: 'blur' }, { validator: this.$validate.isIntNumer, trigger: 'blur' },],
        shengao: [{ required: true, message: '身高不能为空', trigger: 'blur' },],
        tizhong: [{ required: true, message: '体重不能为空', trigger: 'blur' },],
        neirong: [],
        // neirong: [{ required: true, message: '医疗记录不能为空', trigger: 'blur' },],
        riqi: [{ required: true, message: '添加日期不能为空', trigger: 'blur' },],
        usersid: [{ required: true, message: '家长不能为空', trigger: 'blur' }, { validator: this.$validate.isIntNumer, trigger: 'blur' },],

      },
        yingerOptions: [],
        usersOptions: [],

    };
  },
  computed: {

  },
  created() {
    this.init();
    this.getYingerList();
    this.getUsersList();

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
          this.$http.post('chengzhang/add', this.ruleForm).then(res => {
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
 
    //获取所有姓名
    getYingerList() {
      this.$http.get('yinger/search',).then(res => {
        if (res && res.data.code == 0) {
          this.yingerOptions = res.data.data;
        }
      });
    },
    //获取所有家长
    getUsersList() {
      this.$http.get('users/search',).then(res => {
        if (res && res.data.code == 0) {
          this.usersOptions = res.data.data;
        }
      });
    },
 
  }
};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>

</style>
