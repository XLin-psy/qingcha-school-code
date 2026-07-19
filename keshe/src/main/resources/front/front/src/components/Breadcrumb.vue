<template>
  <div class="dy-breadcrumb-div" >
    <el-breadcrumb separator="/" :style='{"fontSize":"14px","lineHeight":"1"}'>
      <el-breadcrumb-item><router-link :to="{ path: '/index/home' }">首页</router-link></el-breadcrumb-item>
      <el-breadcrumb-item>{{breadcrumbItemName}}</el-breadcrumb-item>
    </el-breadcrumb>
  </div>
</template>

<script>
  export default {
    name: 'Breadcrumb',
    props: {
      breadcrumbItemName: {
        type: String,
      }
    }
  }
</script>

<style lang='scss' scoped>

</style>