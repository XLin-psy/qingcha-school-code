<template>
    <div class="dy-index-top-menu-div">
        <el-menu class="dy-index-top-horizonta-el-menu" :default-active="this.$router.path"
            :unique-opened="true" mode="horizontal" :router="true" @select="handleSelect">
            <el-menu-item index="/index/home">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-s-home"></i>
                <span class="dy-index-top-menu-item-span">首页</span>
            </el-menu-item>
            <!-- <el-menu-item index="/index/dxMana">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-document"></i>
                <span class="dy-index-top-menu-item-span">介绍</span>
            </el-menu-item> -->
            <el-menu-item index="/index/gonggaoManaTp">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-s-help"></i>
                <span class="dy-index-top-menu-item-span">公告</span>
            </el-menu-item>
            <el-menu-item index="/index/zoushimana">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-goods"></i>
                <span class="dy-index-top-menu-item-span">走失信息</span>
            </el-menu-item>
            <el-menu-item index="/index/jiajiaomana">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-shopping-cart-2"></i>
                <span class="dy-index-top-menu-item-span">招聘信息</span>
            </el-menu-item>
            <el-menu-item index="/index/shipinmanatp">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-s-help"></i>
                <span class="dy-index-top-menu-item-span">早教课程</span>
            </el-menu-item> 
            <el-menu-item index="/index/gexingmana">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-s-help"></i>
                <span class="dy-index-top-menu-item-span">成长计划</span>
            </el-menu-item> 
          <!-- <el-submenu index="2">
                <template slot="title">
                    <i v-if="false" class="dy-index-top-menu-item-i el-icon-s-comment"></i>
                    <span class="dy-index-top-menu-item-span">论坛</span>
                </template>
                <el-menu-item index="/index/tieziAdd" class="dy-index-el-menu-item">
                    <i v-if="false" class="dy-index-top-menu-item-i-2 el-icon-edit"></i>
                    <span class="dy-index-top-menu-item-span-2">我要发帖</span>
                </el-menu-item>
                <el-menu-item index="/index/tieziMana" class="dy-index-el-menu-item">
                    <i v-if="false" class="dy-index-top-menu-item-i-2 el-icon-chat-line-square"></i>
                    <span class="dy-index-top-menu-item-span-2">帖子查看</span>
                </el-menu-item>
            </el-submenu> -->
            <el-submenu index="3">
                <template slot="title">
                    <i v-if="false" class="dy-index-top-menu-item-i el-icon-s-comment"></i>
                    <span class="dy-index-top-menu-item-span">在线留言</span>
                </template>
                <el-menu-item index="/index/liuyanAdd" class="dy-index-el-menu-item">
                    <i v-if="false" class="dy-index-top-menu-item-i-2 el-icon-edit"></i>
                    <span class="dy-index-top-menu-item-span-2">我要留言</span>
                </el-menu-item>
                <el-menu-item index="/index/liuyanMana" class="dy-index-el-menu-item">
                    <i v-if="false" class="dy-index-top-menu-item-i-2 el-icon-chat-line-square"></i>
                    <span class="dy-index-top-menu-item-span-2">留言查看</span>
                </el-menu-item>
            </el-submenu>
            <el-menu-item @click="goBackend">
                <i v-if="false" class="dy-index-top-menu-item-i el-icon-user-solid"></i>
                <span class="dy-index-top-menu-item-span">后台管理</span>
            </el-menu-item>
        </el-menu>
    </div>
</template>
<script>
export default{
    methods:{
        handleSelect(keyPath) {
			if (keyPath) {
				localStorage.setItem('keyPath', keyPath)
			}
		},
        goBackend() {
			window.open(`${this.$config.baseUrl}admin/dist/index.html`, "_blank");
		},
    },
}
</script>
<style></style>