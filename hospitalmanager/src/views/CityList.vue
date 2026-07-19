<template>
  <el-card>
    <!-- 搜索栏及增加销售地点 -->
    <el-row type="flex">
      <el-col :span="8">
        <el-input v-model="query" placeholder="请输入城市名称或省份查询">
          <el-button
              slot="append"
              icon="el-icon-search"
              @click="requestCities"
          ></el-button>
        </el-input>
      </el-col>
      <el-col :span="4"></el-col>
      <el-col :span="4">
        <el-button type="primary" @click="addFormVisible = true"
                   style="font-size: 18px;"
        >
          <i class="el-icon-plus" style="font-size: 22px;"></i>
          增加销售地点
        </el-button>
      </el-col>
      <el-col :span="4"></el-col>
      <!-- 导入导出按钮 -->
      <el-col :span="2">
        <el-upload
            class="upload-demo"
            action="#"
            accept=".xlsx,.xls"
            :show-file-list="false"
            :before-upload="beforeUpload"
            style="display: inline-block;"
        >
          <el-button size="small" type="success">导入Excel</el-button>
        </el-upload>
      </el-col>

      <el-col :span="2">
        <el-button size="small" type="success" @click="exportCities"
        >导出Excel</el-button
        >
      </el-col>
    </el-row>

    <!-- 表格 -->
    <el-table :data="cityData" stripe style="width: 100%" border>
      <el-table-column prop="cityId" label="城市ID" width="100"></el-table-column>
      <el-table-column prop="cityName" label="城市名称" width="120"></el-table-column>
      <el-table-column prop="province" label="省份" width="120"></el-table-column>
      <el-table-column prop="longitude" label="经度" width="100"></el-table-column>
      <el-table-column prop="latitude" label="纬度" width="100"></el-table-column>
      <el-table-column prop="address" label="详细地址"></el-table-column>

      <el-table-column label="操作" width="200" fixed="right">
        <template slot-scope="scope">
          <el-button
              style="font-size: 14px;"
              type="success"
              @click="modifyDialog(scope.row.cityId)"
          ><i class="el-icon-edit" style="font-size: 22px;"></i></el-button>
          <el-button
              style="font-size: 14px;"
              type="danger"
              @click="deleteDialog(scope.row.cityId)"
          ><i class="el-icon-delete" style="font-size: 22px;"></i></el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :current-page="pageNumber"
        :page-size="size"
        :page-sizes="[5, 10, 20, 50]"
        :total="total"
    >
    </el-pagination>

    <!-- 增加销售地点对话框 -->
    <el-dialog title="增加销售地点" :visible.sync="addFormVisible">
      <el-form :model="addForm" :rules="rules" ref="addRuleForm" label-width="100px">
        <el-form-item label="城市名称" prop="cityName">
          <el-input v-model="addForm.cityName" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="省份" prop="province">
          <el-input v-model="addForm.province" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="经度" prop="longitude">
          <el-input v-model.number="addForm.longitude" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="纬度" prop="latitude">
          <el-input v-model.number="addForm.latitude" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="详细地址" prop="address">
          <el-input
              type="textarea"
              :rows="3"
              placeholder="请输入详细地址（至少5个字符）"
              v-model="addForm.address"
          ></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="addFormVisible = false" style="font-size: 18px;">
          <i class="el-icon-close" style="font-size: 20px;"></i> 取 消
        </el-button>
        <el-button type="primary" @click="handleAddSubmit" style="font-size: 18px;">
          <i class="el-icon-check" style="font-size: 20px;"></i> 确 定
        </el-button>
      </div>
    </el-dialog>

    <!-- 修改销售地点对话框 -->
    <el-dialog title="修改销售地点信息" :visible.sync="modifyFormVisible">
      <el-form :model="modifyForm" :rules="rules" ref="modifyRuleForm" label-width="100px">
        <el-form-item label="城市ID" prop="cityId">
          <el-input v-model.number="modifyForm.cityId" autocomplete="off" disabled></el-input>
        </el-form-item>
        <el-form-item label="城市名称" prop="cityName">
          <el-input v-model="modifyForm.cityName" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="省份" prop="province">
          <el-input v-model="modifyForm.province" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="经度" prop="longitude">
          <el-input v-model.number="modifyForm.longitude" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="纬度" prop="latitude">
          <el-input v-model.number="modifyForm.latitude" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="详细地址" prop="address">
          <el-input
              type="textarea"
              :rows="3"
              placeholder="请输入详细地址"
              v-model="modifyForm.address"
          ></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="modifyFormVisible = false" style="font-size: 18px;">
          <i class="el-icon-close" style="font-size: 20px;"></i> 取 消
        </el-button>
        <el-button type="primary" @click="modifyCity('modifyRuleForm')" style="font-size: 18px;">
          <i class="el-icon-check" style="font-size: 20px;"></i> 确 定
        </el-button>
      </div>
    </el-dialog>
  </el-card>
</template>

<script>
import request from "@/utils/request.js";
export default {
  name: "CityList",
  data() {
    return {
      // 分页参数
      pageNumber: 1,
      size: 10,
      query: "",
      total: 0,

      // 表格数据
      cityData: [],

      // 对话框控制
      addFormVisible: false,
      modifyFormVisible: false,

      // 表单数据
      addForm: {
        cityName: "",
        province: "",
        longitude: null,
        latitude: null,
        address: ""
      },
      modifyForm: {},

      // 表单验证规则
      rules: {
        cityName: [
          { required: true, message: "请输入城市名称", trigger: "blur" },
          { min: 2, max: 20, message: "长度在2到20个字符", trigger: "blur" }
        ],
        province: [
          { required: true, message: "请输入省份", trigger: "blur" },
          { min: 2, max: 20, message: "长度在2到20个字符", trigger: "blur" }
        ],
        longitude: [
          { required: true, message: "请输入经度", trigger: "blur" },
          { type: "number", message: "经度必须为数字", trigger: "blur" }
        ],
        latitude: [
          { required: true, message: "请输入纬度", trigger: "blur" },
          { type: "number", message: "纬度必须为数字", trigger: "blur" }
        ],
        address: [
          { required: true, message: "请输入详细地址", trigger: "blur" },
          { min: 5, max: 200, message: "长度在5到200个字符", trigger: "blur" }
        ]
      }
    };
  },
  methods: {
    // 处理添加提交
    handleAddSubmit() {
      this.$refs.addRuleForm.validate((valid) => {
        if (valid) {
          // 打印表单数据用于调试
          console.log("表单验证通过，提交数据:", this.addForm);

          request.post("/city/addCity", this.addForm)
              .then(res => {
                console.log("添加请求返回结果:", res);
                if (res.data && res.data.status === 200) {
                  this.addFormVisible = false;
                  this.requestCities();
                  this.$message.success("添加销售地点成功！");
                  // 重置表单
                  this.$refs.addRuleForm.resetFields();
                } else {
                  this.$message.error(res.data?.msg || "添加失败，请重试");
                }
              })
              .catch(error => {
                console.error("添加请求发生错误:", error);
                this.$message.error("添加失败，网络错误");
              });
        } else {
          console.log("表单验证未通过");
          // 显示验证错误提示
          this.$message.warning("请检查输入内容是否符合要求");
          return false;
        }
      });
    },

    // 文件上传前处理
    beforeUpload(file) {
      this.uploadExcel(file);
      return false; // 阻止默认上传行为
    },

    // 导入Excel
    uploadExcel(file) {
      let formData = new FormData();
      formData.append("file", file);

      request.post("/city/uploadExcel", formData, {
        headers: { "Content-Type": "multipart/form-data" }
      }).then(res => {
        if (res.data.status === 200) {
          this.$message.success("导入成功");
          this.requestCities();
        } else {
          this.$message.error("导入失败");
        }
      }).catch(error => {
        this.$message.error("导入失败");
        console.error(error);
      });
    },

    // 导出Excel
    exportCities() {
      window.location.href = "http://localhost:9281/city/downloadExcel";
    },

    // 点击修改销售地点信息
    modifyCity(formName) {
      this.$refs[formName].validate((valid) => {
        if (valid) {
          request.post("/city/modifyCity", this.modifyForm)
              .then(res => {
                if (res.data.status !== 200) {
                  return this.$message.error("修改信息失败！");
                }
                this.modifyFormVisible = false;
                this.requestCities();
                this.$message.success("修改销售地点信息成功！");
              })
              .catch(error => {
                this.$message.error("修改信息失败！");
                console.error(error);
              });
        } else {
          return false;
        }
      });
    },

    // 打开修改对话框
    modifyDialog(id) {
      request.get("/city/findCityById", {
        params: { cityId: id }
      }).then(res => {
        if (res.data.status !== 200) {
          this.$message.error("请求数据失败");
          return;
        }
        this.modifyForm = res.data.data;
        this.modifyFormVisible = true;
      }).catch(error => {
        this.$message.error("请求数据失败");
        console.error(error);
      });
    },

    // 删除销售地点操作
    deleteCity(id) {
      request.get("/city/deleteCity", {
        params: { cityId: id }
      }).then(res => {
        if (res.data.status === 200) {
          this.$message.success("删除成功");
          this.requestCities();
        } else {
          this.$message.error("删除失败");
        }
      }).catch(error => {
        this.$message.error("删除失败");
        console.error(error);
      });
    },

    // 删除对话框
    deleteDialog(id) {
      this.$confirm("此操作将删除该销售地点信息, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(() => {
        this.deleteCity(id);
      }).catch(() => {
        this.$message.info("已取消删除");
      });
    },

    // 页面大小改变时触发
    handleSizeChange(size) {
      this.size = size;
      this.requestCities();
    },

    // 页码改变时触发
    handleCurrentChange(num) {
      this.pageNumber = num;
      this.requestCities();
    },

    // 加载销售地点列表
    requestCities() {
      request.get("/city/findAllCities", {
        params: {
          pageNumber: this.pageNumber,
          size: this.size,
          query: this.query,
        },
      }).then(res => {
        if (res.data.status === 200) {
          this.cityData = res.data.data.cities;
          this.total = res.data.data.total;
        } else {
          this.$message.error("获取数据失败");
        }
      }).catch(error => {
        this.$message.error("获取数据失败");
        console.error(error);
      });
    },
  },
  created() {
    this.requestCities();
  },
};
</script>

<style scoped lang="scss">
.el-table {
  margin-top: 20px;
  margin-bottom: 20px;
}
.el-form {
  margin-top: 20px;
}
.el-form-item {
  margin-bottom: 15px;
}
</style>
