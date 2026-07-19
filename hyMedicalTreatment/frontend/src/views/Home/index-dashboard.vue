<template>
  <el-container>
    <!-- 头部区域 -->
    <el-header height="76px">
      <h2>数据面板</h2>
      <!-- 面包屑导航区域 -->
      <el-breadcrumb separator="/">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
        <el-breadcrumb-item>数据面板</el-breadcrumb-item>
      </el-breadcrumb>
    </el-header>
    <!-- 主体内容区域 -->
    <el-main>
      <div class="dashboard-container">
        <!-- 数据卡片已完全移除 -->
        <div id="histogram" class="histogram"></div>
        <!-- 销售城市量柱状图表 -->
        <div class="chartcontainer">
          <div class="rectangle">
            <h1 style="color: gray">医院科室</h1>
            <div id="piechart" class="piechart"></div>
          </div>
        </div>



        <!-- 医生人数表格 -->
      </div>
    </el-main>
  </el-container>
</template>

<script>
import {mapGetters} from "vuex";
import * as echarts from "echarts";
import "echarts/extension/bmap/bmap";
import {getAllDashboardInfo} from "@/api/admin/dashboardApi";
// import { getAllDoctors, getDoctorKind } from '@/api/doctor'
// import { getAllDrugs } from '@/api/drug'
// import { getAllSales } from '@/api/sale'
// import { getAllCompany } from '@/api/company_policy'

export default {
  name: "DataDashboard",
  components: {},
  computed: {
    ...mapGetters(["name"]),
  },
  data() {
    return {
      docLevelType: ["主任医师", "普通医师", "实习医师"],
      docLevel: [],
      picData: []
    };
  },
  mounted() {
    this.initData();
      // this.initMap()
      // this.barchart()
  },
  created() {
  },
  methods: {

    initData() {
      getAllDashboardInfo().then((res) => {
        let dashboardData = res && res.data && res.data.data && res.data.data.data || {};
        console.log(dashboardData)
        console.log(dashboardData.docLevel)
        if (dashboardData.docLevel) {
          this.docLevel.push(dashboardData.docLevel.l1 || 0)
          this.docLevel.push(dashboardData.docLevel.l2 || 0)
          this.docLevel.push(dashboardData.docLevel.l3 || 0)
        }
        this.histogram();
        let treatMap = dashboardData.treatMap || {}
        for (var item in treatMap) {
          this.picData.push({
            name: item,
            value: treatMap[item]
          })
        }
        this.piechart();
        console.log(this.picData)
      }).catch(error => {
        console.error('获取仪表板数据失败:', error);
      })
    },
    histogram() {
      var chartDom = document.getElementById("histogram");
      // 确保容器高度正确设置
      chartDom.style.height = '180px';
      var myChart = echarts.init(chartDom);
      var option;

      option = {
        title: {
          text: "医生职级",
          left: "60px",
          padding: [10, 10, 10, 0],
        },
        tooltip: {
          trigger: "axis",
          axisPointer: {
            type: "shadow",
          },
        },
        grid: {
          left: "3%",
          right: "4%",
          bottom: "3%",
          containLabel: true,
        },
        xAxis: {
          type: "category",
          data: this.docLevelType,
        },
        yAxis: {
          type: "value",
        },
        series: [
          {
            data: [
              {
                value: this.docLevel[0],
                itemStyle: {
                  color: "#2ecc71",
                },
              },
              {
                value: this.docLevel[1],
                itemStyle: {
                  color: "#70a1ff",
                },
              },
              {
                value: this.docLevel[2],
                itemStyle: {
                  color: "#eccc68",
                },
              },
            ],
            type: "bar",
          },
        ],
      };

      option && myChart.setOption(option);
      
      // 添加窗口大小变化时重新调整图表大小的事件监听
      window.addEventListener('resize', function() {
        myChart.resize();
      });
    },


    piechart() {
      var pieChart = echarts.init(document.getElementById("piechart"));

      var option = {
        title: {
          text: "",
        },
        tooltip: {
          trigger: "item",
          formatter: "{a} <br/>{b}: {c} ({d}%)",
        },
        legend: {
          orient: "vertical",
          left: "left",
        },
        series: [
          {
            name: "医师人数",
            type: "pie",
            radius: ["50%", "70%"],
            avoidLabelOverlap: false,
            label: {
              show: false,
              position: "center",
            },
            emphasis: {
              label: {
                show: true,
                fontSize: "30",
                fontWeight: "bold",
              },
            },
            labelLine: {
              show: false,
            },
            data: this.picData
          },
        ],
      };
      pieChart.clear();
      pieChart.setOption(option, true); //true是设置是否可动态更新数据
    },
  },
};
</script>

<style scoped>
.el-container {
  height: 100%;
}

.el-container .el-header {
  background-color: #fff;
  border-bottom: 1px solid #d9e8f6;
  padding: 15px 20px 0 20px;
}

.el-container .el-header h2 {
  font-size: 22px;
  margin-bottom: 15px;
  color: #1b2a5f;
  font-weight: 600;
}

.el-breadcrumb {
  font-size: 14px;
}

.el-breadcrumb .el-breadcrumb__item {
  color: #6c757d;
}

.el-breadcrumb .el-breadcrumb__item:last-child {
  color: #4d79ff;
  font-weight: 500;
}

.el-container .el-main {
  box-sizing: border-box;
  margin: 16px;
  background-color: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(30, 60, 120, 0.05);
  overflow-y: auto;
}

/* 自定义滚动条 */
.el-container .el-main::-webkit-scrollbar {
  width: 6px;
}

.el-container .el-main::-webkit-scrollbar-track {
  background: #f5f8ff;
  border-radius: 3px;
}

.el-container .el-main::-webkit-scrollbar-thumb {
  background: #b3d4fc;
  border-radius: 3px;
}

.el-container .el-main::-webkit-scrollbar-thumb:hover {
  background: #9ac3f8;
}

.el-container .el-table {
  padding: 16px;
  border: 0;
  background: #fff;
}

/* 表格样式优化 */
.el-table {
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 1px 4px rgba(30, 60, 120, 0.05);
  background: rgba(255, 255, 255, 0.9);
}

.el-table__header-wrapper th {
  background-color: rgba(248, 250, 252, 0.9) !important;
  color: #1b2a5f;
  font-weight: 600;
  border-bottom: 1px solid #e6f0fa;
}

.el-table__body-wrapper td {
  border-bottom: 1px solid #f0f7ff;
  transition: all 0.2s ease;
  background-color: rgba(255, 255, 255, 0.9) !important;
}

.el-table__row:hover td {
  background-color: #f8fafc;
  color: #4d79ff;
}

.dashboard-container {
  margin: 0;
  height: auto;
  min-height: 600px;
}



.histogram {
  width: 100%;
  height: 180px;
  margin: 0 auto 24px;
  padding: 24px;
  border-radius: 12px;
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.95) 0%, rgba(248, 250, 252, 0.95) 100%);
  box-shadow: 0 4px 16px rgba(77, 121, 255, 0.1);
  border: 1px solid #e6f0fa;
}

.chartcontainer {
  display: flex;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 16px;
}

.rectangle {
  padding: 24px;
  flex: 1;
  min-width: 48%;
  height: 480px;
  border-radius: 12px;
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.95) 0%, rgba(248, 250, 252, 0.95) 100%);
  box-shadow: 0 4px 16px rgba(77, 121, 255, 0.1);
  border: 1px solid #e6f0fa;
  transition: all 0.3s ease;
}

.rectangle:hover {
  box-shadow: 0 6px 20px rgba(77, 121, 255, 0.1);
}

.rectangle h1 {
  color: #1b2a5f !important;
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 2px solid #e6f0fa;
}

.piechart {
    margin-top: 24px;
    width: 100%;
    height: 380px;
  }

.map {
  margin-top: 24px;
  width: 100%;
  height: 380px;
}



/* 链接样式优化 */
.el-table-column a {
  color: #4d79ff;
  text-decoration: none;
  transition: all 0.3s ease;
}

.el-table-column a:hover {
  color: #3356cc;
  text-decoration: underline;
}

/* 政策组件容器样式 */
.policies-container {
  display: flex;
  justify-content: space-between;
  gap: 20px;
  margin-top: 20px;
  width: 100%;
}

/* 单个政策组件样式 */
.policy-component {
  flex: 1;
  background-color: rgba(255, 255, 255, 0.9);
  border-radius: 10px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(30, 60, 120, 0.03);
  border: 1px solid #f0f7ff;
}

.policy-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #e6f0fa;
}

.policy-header h3 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #1b2a5f;
}

.more-link {
  color: #4d79ff;
  text-decoration: none;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s ease;
}

.more-link:hover {
  color: #3356cc;
  transform: translateX(2px);
}

.policy-cards {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.policy-card {
  background: linear-gradient(135deg, #f8fafc 0%, #ffffff 100%);
  border-radius: 8px;
  padding: 16px;
  transition: all 0.3s ease;
  border: 1px solid #e6f0fa;
  display: flex;
  flex-direction: column;
}

.policy-card:hover {
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(77, 121, 255, 0.08);
  border-color: #d9e8f6;
}

.policy-content {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  margin-bottom: 8px;
}

.policy-icon {
  font-size: 20px;
  flex-shrink: 0;
  margin-top: 2px;
}





/* 加载动画 */
@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.histogram, .rectangle {
  animation: fadeInUp 0.5s ease-out;
}

/* 响应式设计 */
@media (max-width: 1200px) {
  .chartcontainer {
    flex-direction: column;
  }
  
  .rectangle {
    min-width: 100%;
  }
}


</style>