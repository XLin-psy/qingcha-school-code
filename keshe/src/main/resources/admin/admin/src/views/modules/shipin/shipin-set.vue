<template>
  <div v-if="this.parent.shipinSetFlag">
    <el-form class="dy-add-set-detail-el-form" ref="ruleForm" :model="ruleForm" :rules="rules" label-width="110px">
      <template>
        <el-form-item class="dy-add-set-detail-el-form-item" label="名称" prop="biaoti">
          <el-input v-model="ruleForm.biaoti" placeholder="请输入名称" clearable
            :readonly="ro.biaoti"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="封面" prop="image">
          <file-upload tip="点击上传封面" action="common/uploadfile" :limit="1" :multiple="true"
            @change="imageUploadChange" :fileUrls="ruleForm.image ? getFileSrc(ruleForm.image) : ''"></file-upload>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="视频" prop="video">
          <file-upload-new action="common/uploadfile" :limit="1" :multiple="true"
            @change="videoUploadChange" :fileUrls="ruleForm.video ? ruleForm.video : ''"></file-upload-new>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="类别" prop="leibieid">
          <el-select v-model="ruleForm.leibieid" :readonly="ro.leibieid" placeholder="请选择类别">
            <el-option v-for="(item, index) in leibieOptions" v-bind:key="item.id" :label="item.mingcheng"
              :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="介绍" prop="neirong">
          <el-input style="min-width: 200px; max-width: 600px;" type="textarea" :rows="8" placeholder="请输入介绍"
            v-model="ruleForm.neirong" :readonly="ro.neirong">
          </el-input>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="点击量" prop="dianjicishu">
          <el-input v-model="ruleForm.dianjicishu" placeholder="请输入点击量" clearable
            :readonly="ro.dianjicishu"></el-input>
        </el-form-item>
        <el-form-item class="dy-add-set-detail-el-form-item" label="时间" prop="shijian">
          <el-date-picker v-model="ruleForm.shijian" type="datetime" format="yyyy-MM-dd HH:mm:ss"
            value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择时间" :readonly="ro.shijian">
          </el-date-picker>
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
        biaoti: false,
        image: false,
        video: false,
        leibieid: false,
        neirong: false,
        dianjicishu: false,
        shijian: false,

      },
      ruleForm: {
        users: { loginname: ''},
        biaoti: '',
        image: '',
        video: '',
        leibieid: '',
        neirong: '',
        dianjicishu: 0,
        shijian: this.getCurrentTime(1),

      },
      rules: {
        biaoti: [{ required: true, message: '名称不能为空', trigger: 'blur' },],
        image: [],
        video: [],
        leibieid: [{ required: true, message: '类别不能为空', trigger: 'blur' }, { validator: validateIntNumber, trigger: 'blur' },],
        neirong: [],
        dianjicishu: [],
        shijian: [{ required: true, message: '时间不能为空', trigger: 'blur' },],

      },
      xingbieOptions: ["男","女"],
      typeOptions: this.$userstypes,
      shenheDFLTOptions: ["是","否"],
      zhuangtaiDFLTOptions: ["未审核","已通过","未通过"],
      shenpiDFLTOptions: ["未审核","已通过","未通过"],
      zhifuDFLTOptions: ["未支付","已支付"],
        leibieOptions: [],

    };
  },
  props: ["parent"],
  computed: {
  },
  created() {
 
    this.getLeibieList();
   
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
        this.parent.shipinSetFlag = false;
        this.parent.shipinDetailFlag = false;
      } else {
        this.$router.replace('/shipinmana')
      }
    },

    // 获取早教课程详情数据
    info(id) {
      this.$http({
        url: `shipin/info/${id}`,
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
            url: `shipin/update`,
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
                    this.parent.shipinSetFlag = false;
                    this.parent.shipinDetailFlag = false;
                    this.parent.search();
                  } else if(this.$storage.get('type') && this.$storage.get('type') == '0') {
                    this.$router.replace('/shipinmana')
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

    //封面上传回调
    imageUploadChange(fileUrls) {
      this.ruleForm.image= fileUrls;
    },
    //视频上传回调
    videoUploadChange(fileUrls) {
      this.ruleForm.video= fileUrls;
    },
 
    //获取所有类别
    getLeibieList() {
      this.$http({
        url: "leibie/search",
        method: "get",
        params: null
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.leibieOptions = data.data;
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
