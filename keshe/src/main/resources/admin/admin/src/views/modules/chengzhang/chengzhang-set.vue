<template>
  <div v-if="this.parent.chengzhangSetFlag">
    <el-form class="dy-add-set-detail-el-form" ref="ruleForm" :model="ruleForm" :rules="rules" label-width="110px">
      <template>
        <el-form-item class="dy-add-set-detail-el-form-item" label="姓名" prop="yingerid">
          <el-select v-model="ruleForm.yingerid" :readonly="ro.yingerid" placeholder="请选择姓名">
            <el-option v-for="(item, index) in yingerOptions" v-bind:key="item.id" :label="item.xingming"
              :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="身高/m" prop="shengao">
          <el-input v-model="ruleForm.shengao" placeholder="请输入身高" clearable
            :readonly="ro.shengao"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="体重/kg" prop="tizhong">
          <el-input v-model="ruleForm.tizhong" placeholder="请输入体重" clearable
            :readonly="ro.tizhong"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="医疗记录" prop="neirong">
          <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" placeholder="请输入医疗记录"
            v-model="ruleForm.neirong" :readonly="ro.neirong">
          </el-input>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="添加日期" prop="riqi">
          <el-date-picker v-model="ruleForm.riqi" type="date" format="yyyy-MM-dd"
            value-format="yyyy-MM-dd" placeholder="请选择添加日期" :readonly="ro.riqi">
          </el-date-picker>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="家长" prop="usersid">
          <el-select v-model="ruleForm.users.loginname" :readonly="ro.usersid" disabled>
          </el-select>
        </el-form-item>

      </template>
      <el-form-item class="dy-add-set-detail-el-form-item-2">
        <el-button class="dy-add-button" @click="onSubmit">提交</el-button>
        <el-button class="dy-back-button" @click="back">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
<script>
// 数字，邮件，手机，url，身份证校验
import { isNumber, isIntNumer, isEmail, isPhone, isMobile, isURL, checkIdCard } from "@/utils/validate";
export default {
  data() {
    let self = this
    var validateIdCard = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!checkIdCard(value)) {
        callback(new Error("请输入正确的身份证号码"));
      } else {
        callback();
      }
    };
    var validateUrl = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isURL(value)) {
        callback(new Error("请输入正确的URL地址"));
      } else {
        callback();
      }
    };
    var validateMobile = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isMobile(value)) {
        callback(new Error("请输入正确的手机号码"));
      } else {
        callback();
      }
    };
    var validatePhone = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isPhone(value)) {
        callback(new Error("请输入正确的电话号码"));
      } else {
        callback();
      }
    };
    var validateEmail = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isEmail(value)) {
        callback(new Error("请输入正确的邮箱地址"));
      } else {
        callback();
      }
    };
    var validateNumber = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isNumber(value)) {
        callback(new Error("请输入数字"));
      } else {
        callback();
      }
    };
    var validateIntNumber = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isIntNumer(value)) {
        callback(new Error("请输入整数"));
      } else {
        callback();
      }
    };
    var validateRate = (rule, value, callback) => {
      if (value == 0) {
        callback(new Error("分数选择范围为1-5"));
      } else {
        callback();
      }
    };
    return {
      id: 0,
      users: { loginname: this.$storage.get('adminName') },
      ro: {
        yingerid: false,
        shengao: false,
        tizhong: false,
        neirong: false,
        riqi: false,
        usersid: false,

      },
      ruleForm: {
        users: { loginname: ''},
        yingerid: '',
        shengao: '',
        tizhong: '',
        neirong: '',
        riqi: this.getCurrentTime(),
        usersid: '',

      },
      rules: {
        yingerid: [{ required: true, message: '姓名不能为空', trigger: 'blur' }, { validator: validateIntNumber, trigger: 'blur' },],
     shengao: [
        { required: true, message: '请输入身高', trigger: 'blur' },
        { pattern: /^\d+(\.\d{1,2})?$/, message: '请输入有效的数字，最多两位小数', trigger: 'blur' }
      ],
      tizhong: [
        { required: true, message: '请输入体重', trigger: 'blur' },
        { pattern: /^\d+(\.\d{1,2})?$/, message: '请输入有效的数字，最多两位小数', trigger: 'blur' }
      ],
        neirong: [],
        riqi: [{ required: true, message: '添加日期不能为空', trigger: 'blur' },],
        usersid: [{ required: true, message: '家长不能为空', trigger: 'blur' }, { validator: validateIntNumber, trigger: 'blur' },],

      },
      xingbieOptions: ["男","女"],
      typeOptions: this.$userstypes,
      shenheDFLTOptions: ["是","否"],
      zhuangtaiDFLTOptions: ["未审核","已通过","未通过"],
      shenpiDFLTOptions: ["未审核","已通过","未通过"],
      zhifuDFLTOptions: ["未支付","已支付"],
        yingerOptions: [],
        usersOptions: [],

    };
  },
  props: ["parent"],
  computed: {
  },
  created() {
 
    this.getYingerList();
    this.getUsersList();
   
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
      // console.log(value);
      let obj = {};
      obj = this.typeOptions.find((item) => { //遍历typeOptions
        return item.value === value; // 筛选出匹配数据
      });
      // console.log(obj.label);
      this.ruleForm.typename = obj.label;
    },
    // 初始化
    init(id) {
      if(id){
        this.id=id;
        this.info(id);
      }
    },

    // 返回
    back() {
      if (this.parent) {
        this.parent.showFlag = true;
        this.parent.chengzhangSetFlag = false;
        this.parent.chengzhangDetailFlag = false;
      } else {
        this.$router.replace('/chengzhangmana')
      }
    },

    // 获取成长记录详情数据
    info(id) {
      this.$http({
        url: `chengzhang/info/${id}`,
        method: "get"
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
          if (this.ruleForm.fenshu) {
            this.ruleForm.fenshu = Number(this.ruleForm.fenshu);
          }
          if (this.ruleForm.loginpw) {
            this.ruleForm.loginpw = "";
          }
        } else {
          this.$message.error(data.message);
        }
      });
    },

    // 提交
    onSubmit() {
      this.$refs["ruleForm"].validate(valid => {
        if (valid) {
          this.$http({
            url: `chengzhang/update`,
            method: "post",
            data: this.ruleForm
          }).then(({ data }) => {
            if (data && data.code === 0) {
              this.$message({
                message: "操作成功",
                type: "success",
                duration: 1500,
                onClose: () => {
                  if (this.parent) {
                    this.parent.showFlag = true;
                    this.parent.chengzhangSetFlag = false;
                    this.parent.chengzhangDetailFlag = false;
                    this.parent.search();
                  } else if(this.$storage.get('type') && this.$storage.get('type') == '0') {
                    this.$router.replace('/chengzhangmana')
                  }
                }
              });
            } else {
              this.$message.error(data.message);
            }
          });
        }
      });
    },

 
    //获取所有姓名
    getYingerList() {
      this.$http({
        url: "yinger/search",
        method: "get",
        params: null
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.yingerOptions = data.data;
        }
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
<style lang="scss">
.search-box {
  position: absolute;
}

.el-date-editor.el-input {
  width: auto;
}
</style>
