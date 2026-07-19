<template>
	<div class="news-detail-box">
		<div class="back_box">
			<el-button class="backBtn" size="mini" @click="backClick">
				<span class="icon iconfont icon-jiantou33"></span>
				<span class="text">返回</span>
			</el-button>
		</div>
		<div class="news-detail-view">
			<div class="title-box">
				<div>活动资讯</div>
			</div>
			<div class="news-detail">
				<div class="detail-title">{{detail.title}}</div>
				<div class="infoBox">
					<div class="time_item">
						<span class="icon iconfont icon-shijian21"></span>
						<span class="label">发布时间：</span>
						<span class="text">{{detail.addtime.split(' ')[0]}}</span>
					</div>
					<div class="publisher_item">
						<span class="icon iconfont icon-geren16"></span>
						<span class="label">发布人：</span>
						<span class="text">{{detail.name}}</span>
					</div>
					<div class="like_item">
						<span class="icon iconfont icon-zan10"></span>
						<span class="label">点赞数：</span>
						<span class="text">{{detail.thumbsupnum}}</span>
					</div>
					<div class="collect_item">
						<span class="icon iconfont icon-shoucang10"></span>
						<span class="label">收藏量：</span>
						<span class="text">{{detail.storeupnum}}</span>
					</div>
				</div>
				<div class="operate">
					<div class="zan-btn" @click="zanClick" >
						<span class="icon iconfont" :class="zanType?'icon-guanzhu-zhihui':'icon-shoucang04'" ></span>
						<span class="text" >{{zanType?'取消点赞':'点赞'}}</span>
					</div>
					<div class="collect-btn" @click="collectClick" >
						<span class="icon iconfont" :class="collectType?'icon-shoucang10':'icon-shoucang10'" ></span>
						<span class="text" >{{collectType?'取消收藏':'收藏'}}</span>
					</div>
				</div>
				
				<div class="content-detail ql-snow ql-editor" v-html="detail.content"></div>
			</div>
			<!-- option -->
			<div class="option-box">
				<div class="prev-btn" @click="prepDetailClick">
					<span class="text">上一篇：{{currentIndex==0?'没有了':allList[currentIndex - 1].title}}</span>
					<span class="icon iconfont icon-jiantou08"></span>
				</div>
				<div class="next-btn" @click="nextDetailClick">
					<span class="text">下一篇：{{currentIndex==allList.length - 1?'没有了':allList[currentIndex + 1].title}}</span>
					<span class="icon iconfont icon-jiantou09"></span>
				</div>
			</div>
			<el-tabs class="detail" v-model="activeName" type="border-card">
				<el-tab-pane label="评论" name="discuss">
					<el-form class="add commentForm" :model="form" :rules="rules" ref="form">
						<el-form-item class="comment-item" label="评论" prop="content">
							<editor
								myQuillEditor="content"
								v-model="form.content" 
								class="editor" 
								action="file/upload">
							</editor>
						</el-form-item>
						<el-form-item class="comment-btn">
							<el-button class="submitBtn" type="primary" @click="submitForm('form')">立即提交</el-button>
							<el-button class="resetBtn" @click="resetForm('form')">重置</el-button>
						</el-form-item>
					</el-form>
					
					<div v-if="infoList.length" class="comment-list">
						<div class="comment-item" v-for="item in infoList" :key="item.id" @mouseenter="discussEnter(item.id)"
							@mouseleave="discussLeave">
							<div class="user">
								<img v-if="item.avatarurl" :src="baseUrl + item.avatarurl">
								<img v-if="!item.avatarurl" :src="require('@/assets/touxiang.png')">
								<div class="name">{{item.nickname}}</div>
							</div>
							<div class="content-block-ask">
								<div class="ql-snow ql-editor" v-html="item.content"></div>
								<div class="commentBtn">
									<el-button class="delBtn" type="text" v-if="showIndex==item.id&&userid==item.userid" @click="discussDel(item.id)">删除</el-button>
								</div>
							</div>
							<div class="content-block-ask" v-if="item.reply">
								回复：<span class="ql-snow ql-editor" v-html="item.reply"></span>
							</div>
						</div>
					</div>
					<el-pagination
						background
						id="pagination" class="pagination"
						:pager-count="7"
						:page-size="pageSize"
						prev-text="<"
						next-text=">"
						:hide-on-single-page="true"
						:layout='["total","prev","pager","next","sizes","jumper"].join()'
						:total="total"
						@current-change="curChange"
						@prev-click="prevClick"
						@next-click="nextClick"
						></el-pagination>
				</el-tab-pane>
			</el-tabs>

			<!-- 联系我们 -->
			<div class="contactus">
				<div class="contactus-title">联系我们</div>
				<div class="contactus-list">
					<div class="phone_item">
						<div class="label">手机：</div>
						<div class="text">13823888888</div>
					</div>
					<div class="mobile_item">
						<div class="label">电话：</div>
						<div class="text">0753-1234567</div>
					</div>
					<div class="email_item">
						<div class="label">邮箱：</div>
						<div class="text">13823888888@qq.com</div>
					</div>
					<div class="addr_item">
						<div class="label">地址：</div>
						<div class="text">广东省xxx市</div>
					</div>
				</div>
				<span class="icon iconfont icon-xiugai6"></span>
			</div>
		</div>
	</div>
</template>

<script>
	export default {
		//数据集合
		data() {
			return {
				id: 0,
				detail: {},
				zanType: false,
				zanForm: {},
				collectType:false,
				collectForm: {},
				baseUrl:'',
				total: 1,
				pageSize: 5,
				totalPage: 1,
				showIndex: -1,
				infoList: [],
				rules: {
					content: [
						{ required: true, message: '请输入内容', trigger: 'blur' }
					],
				},
				userid: Number(localStorage.getItem('frontUserid')),
				form: {
					content: '',
					userid: Number(localStorage.getItem('frontUserid')),
					nickname: localStorage.getItem('username'),
					avatarurl: '',
				},
				activeName:'discuss',
				currentIndex: 0,
				allList: [],
				storeupType: false,
			}
		},
		created() {
			if(this.$route.query.storeupType&&this.$route.query.storeupType!=0) {
				this.storeupType = true
			}
			this.id = this.$route.query.id
			this.baseUrl = this.$config.baseUrl;
			this.getDetail()
			this.getNewsList()
		},
		watch:{
			$route(newValue) {
				this.id = this.$route.query.id
			    this.getDetail()
			}
		},
		methods: {
			backClick() {
				if(this.storeupType){
					history.back()
				}else {
					this.$router.push({path: '/index/news'});
				}
			},
			getNewsList() {
				let params = {page:1, limit: 100,sort:'addtime',order:'desc'};
				this.$http.get('news/list', {params: params}).then(res => {
					if (res.data.code == 0) {
						for(let x in res.data.data.list){
							if(res.data.data.list[x].id == this.id){
								this.currentIndex = Number(x)
								break
							}
						}
						this.allList = res.data.data.list
					}
				});
			},
			// 上一篇
			prepDetailClick(){
				if(this.currentIndex == 0){
					this.$message.error('已经是第一篇了')
					return false
				}
				this.currentIndex--
				this.$router.push({path: '/index/newsDetail', query: {id: this.allList[this.currentIndex].id}});
			},
			// 下一篇
			nextDetailClick(){
				if(this.currentIndex == this.allList.length - 1){
					this.$message.error('已经是最后一篇了')
					return false
				}
				this.currentIndex++
				this.$router.push({path: '/index/newsDetail', query: {id: this.allList[this.currentIndex].id}});
			},
			// 跳转详情
			toDetail(id){
				this.$router.push({path: '/index/newsDetail', query: {id: id}});
			},
			getDetail(){
				this.$http.get(`news/detail/${this.id}`,{}).then(res=>{
					if(res.data&&res.data.code==0){
						this.detail = res.data.data
						window.scrollTo(0, 100)
						this.getZan()
						this.getCollect()
						this.getDiscussList(1);
					}
				})
			},
			getDiscussList(page) {
				this.$http.get('discussnews/list', {params: {page, limit: this.pageSize, refid: this.detail.id}}).then(res => {
					if (res.data.code == 0) {
						for(let x in res.data.data.list) {
							res.data.data.list[x].content = res.data.data.list[x].content.replace(/img src/gi,"img style=\"width:30%;\" src");
						}
						this.infoList = res.data.data.list;
						this.total = res.data.data.total;
						this.pageSize = Number(res.data.data.pageSize);
						this.totalPage = res.data.data.totalPage;
					}
				});
			},
			discussEnter(index){
				this.showIndex = index
			},
			discussLeave(){
				this.showIndex = -1
			},
			discussDel(id){
				this.$confirm('是否删除此评论？')
					.then(_ => {
						this.$http.post('discussnews/delete',[id]).then(res=>{
							if(res.data&&res.data.code==0){
								this.$message({
									type: 'success',
									message: '删除成功!',
									duration: 1500,
									onClose: () => {
										this.getDiscussList(1);
									}
								});
							}
						})
					}).catch(_ => {});
			},
			submitForm(formName) {
				this.$refs[formName].validate((valid) => {
					if (valid) {
						this.form.refid = this.detail.id;
						this.form.avatarurl = localStorage.getItem('frontHeadportrait')?localStorage.getItem('frontHeadportrait'):'';
						this.$http.post('discussnews/add', this.form).then(res => {
							if (res.data.code == 0) {
								this.form.content = '';
								this.getDiscussList(1);
								this.$message({
									type: 'success',
									message: '评论成功!',
									duration: 1500,
								});
							}
						});
					} else {
						return false;
					}
				});
			},
			resetForm(formName) {
				this.$refs[formName].resetFields();
			},
			curChange(page) {
				this.getDiscussList(page);
			},
			prevClick(page) {
				this.getDiscussList(page);
			},
			nextClick(page) {
				this.getDiscussList(page);
			},
			getZan() {
				this.$http.get('storeup/list', {
					params: {
						page: 1,
						limit: 1,
						type: '21',
						userid: Number(localStorage.getItem('frontUserid')),
						tablename: 'news',
						refid: this.id
					}
				}).then(res=>{
					if(res.data&&res.data.code==0){
						if(res.data.data.list.length){
							this.zanType = true
							this.zanForm = res.data.data.list[0]
						}else{
							this.zanType = false
						}
					}
				})
			},
			zanClick() {
				if(this.zanType){
					this.$http.post('storeup/delete', [this.zanForm.id]).then(res => {
						if (res.data && res.data.code == 0) {
							this.$message.success('取消成功')
							this.detail.thumbsupnum--
							this.$http.post('news/update',this.detail).then(obj=>{})
							this.getZan()
						}
					})
				}else{
					let data = {
						name: this.detail.title,
						picture: this.detail.picture?this.detail.picture.split(',')[0]:'',
						refid: this.detail.id,
						type: '21',
						tablename: 'news',
						userid: Number(localStorage.getItem('frontUserid')),
					}
					this.$http.post('storeup/add', data).then(res => {
						if (res.data && res.data.code == 0) {
							this.$message.success('点赞成功')
							this.detail.thumbsupnum++
							this.$http.post('news/update',this.detail).then(obj=>{})
							this.getZan()
						}
					})
				}
			},
			getCollect(){
				this.$http.get('storeup/list', {
					params: {
						page: 1,
						limit: 1,
						type: '1',
						userid: Number(localStorage.getItem('frontUserid')),
						tablename: 'news',
						refid: this.id
					}
				}).then(res=>{
					if(res.data&&res.data.code==0){
						if(res.data.data.list.length){
							this.collectType = true
							this.collectForm = res.data.data.list[0]
						}else{
							this.collectType = false
						}
					}
				})
			},
			collectClick(){
				if(this.collectType){
					this.$http.post('storeup/delete', [this.collectForm.id]).then(res => {
						if (res.data && res.data.code == 0) {
							this.$message.success('取消成功')
							this.detail.storeupnum--
							this.$http.post('news/update',this.detail).then(obj=>{})
							this.getCollect()
						}
					})
				}else{
					let data = {
						name: this.detail.title,
						picture: this.detail.picture?this.detail.picture.split(',')[0]:'',
						refid: this.detail.id,
						type: '1',
						tablename: 'news',
						userid: Number(localStorage.getItem('frontUserid')),
					}
					this.$http.post('storeup/add', data).then(res => {
						if (res.data && res.data.code == 0) {
							this.detail.storeupnum++
							this.$http.post('news/update',this.detail).then(obj=>{})
							this.$message.success('收藏成功')
							this.getCollect()
						}
					})
				}
			},
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	
	.news-detail-box {
				padding: 0 calc((100% - 1200px)/2) 20px;
				margin: 0px auto;
				background: #fff;
				width: 100%;
				position: relative;
				.news-detail-view {
						width: 100%;
						.title-box {
								background: none;
								display: none;
								width: 100%;
								height: auto;
								div {
										padding: 10px;
										color: #333;
										background: rgba(255,255,255,.1);
										display: block;
										width: 100%;
										font-size: 32px;
										border-color: #76d5ee60;
										border-width: 4px 0;
										line-height: 1.5;
										border-style: solid;
										text-align: center;
									}
			}
			.news-detail {
								padding: 0px;
								background: #fff;
								width: 100%;
								position: relative;
								.detail-title {
										color: #333;
										font-weight: 600;
										font-size: 24px;
										line-height: 44px;
										text-align: left;
									}
				.infoBox {
										padding: 10px 0;
										color: #999;
										display: flex;
										width: 100%;
										font-size: 15px;
										border-color: #e6e6e6;
										border-width: 0 0 0px;
										justify-content: flex-start;
										align-items: center;
										border-style: solid;
										.time_item {
												padding: 0;
												margin: 0 20px 0 0;
												.icon {
														margin: 0 2px 0 0;
														line-height: 1.5;
													}
						.label {
														display: none;
														line-height: 1.5;
													}
						.text {
														line-height: 1.5;
													}
					}
					.publisher_item {
												padding: 0;
												margin: 0 20px 0 0;
												.icon {
														margin: 0 2px 0 0;
														line-height: 1.5;
													}
						.label {
														display: none;
														line-height: 1.5;
													}
						.text {
														line-height: 1.5;
													}
					}
					.like_item {
												padding: 0;
												margin: 0 20px 0 0;
												.icon {
														margin: 0 2px 0 0;
														line-height: 1.5;
													}
						.label {
														display: none;
														line-height: 1.5;
													}
						.text {
														line-height: 1.5;
													}
					}
					.collect_item {
												padding: 0;
												margin: 0 20px 0 0;
												.icon {
														margin: 0 2px 0 0;
														line-height: 1.5;
													}
						.label {
														display: none;
														line-height: 1.5;
													}
						.text {
														line-height: 1.5;
													}
					}
					.view_item {
												padding: 0;
												.icon {
														margin: 0 2px 0 0;
														line-height: 1.5;
													}
						.label {
														display: none;
														line-height: 1.5;
													}
						.text {
														line-height: 1.5;
													}
					}
				}
				.operate {
										padding: 10px 0;
										display: flex;
										width: 100%;
										justify-content: flex-end;
										align-items: center;
										.zan-btn {
												cursor: pointer;
												padding: 0 15px;
												margin: 0 20px 0 0;
												background: none;
												display: flex;
												justify-content: center;
												align-items: center;
												.icon {
														margin: 0 2px 0 0;
														color: #333;
														font-size: 16px;
														line-height: 40px;
													}
						.text {
														color: #333;
														font-size: 16px;
														line-height: 40px;
													}
					}
					.zan-btn:hover {
												border-radius: 4px;
												background: #157ED2;
												.icon {
														color: #fff;
													}
						.text {
														color: #fff;
													}
					}
					.collect-btn {
												cursor: pointer;
												padding: 0 15px;
												background: none;
												display: flex;
												justify-content: center;
												align-items: center;
												.icon {
														margin: 0 2px 0 0;
														color: #333;
														font-size: 16px;
														line-height: 40px;
													}
						.text {
														color: #333;
														font-size: 16px;
														line-height: 40px;
													}
					}
					.collect-btn:hover {
												border-radius: 4px;
												background: #157ED2;
												.icon {
														color: #fff;
													}
						.text {
														color: #fff;
													}
					}
				}
				.content-detail {
										padding: 0 0 10px;
										color: #666;
										width: 100%;
										font-size: 16px;
										line-height: 1.8;
										height: auto;
									}
			}
			.option-box {
								padding: 0;
								margin: 0px auto 20px;
								background: #fff;
								display: flex;
								width: 100%;
								justify-content: space-between;
								height: auto;
								.prev-btn {
										cursor: pointer;
										padding: 0;
										background: none;
										.text {
												color: #333;
												font-size: 16px;
												line-height: 40px;
											}
					.icon {
												color: #fff;
												font-size: 16px;
												line-height: 40px;
											}
				}
				.prev-btn:hover {
										background: #007aff;
										.text {
												color: #fff;
											}
					.icon {
												color: #fff;
											}
				}
				.next-btn {
										cursor: pointer;
										padding: 0;
										background: none;
										.text {
												color: #333;
												font-size: 16px;
												line-height: 40px;
											}
					.icon {
												color: #fff;
												font-size: 16px;
												line-height: 40px;
											}
				}
				.next-btn:hover {
										background: #007aff;
										.text {
												color: #fff;
											}
					.icon {
												color: #fff;
											}
				}
			}
			.detail.el-tabs {
								border: 0px solid #DCDFE6;
								box-shadow: none;
								background: none;
								width: 100%;
								& /deep/ .el-tabs__header .el-tabs__nav-wrap {
					margin-bottom: 0;
				}
				/deep/ .el-tabs__header {
										padding: 0px;
										background: #fff;
										display: block;
										width: 100%;
										border-color: #ddd;
										border-width: 0 0 1px 0;
										line-height: 1.5;
										border-style: solid;
										text-align: center;
									}
				
				/deep/ .el-tabs__header .el-tabs__item {
										border: 0;
										padding: 0 20px;
										margin: 0;
										color: #fff;
										font-weight: 500;
										display: inline-block;
										font-size: 16px;
										line-height: 40px;
										background: none;
										position: relative;
										list-style: none;
										min-width: 100px;
										height: 40px;
									}
				
				/deep/ .el-tabs__header .el-tabs__item:hover {
										color: #fff;
										background: #157ED2;
									}
				
				/deep/ .el-tabs__header .el-tabs__item.is-active {
										color: #fff;
										background: #157ED2;
										font-size: 16px;
									}
				
				/deep/ .el-tabs__content {
										padding: 20px 0;
										background: #fff;
										width: 100%;
									}
				.commentForm {
										box-shadow: none;
										padding: 15px;
										margin: 0 0 20px;
										width: 100%;
										.comment-item {
												display: flex;
												width: 100%;
												height: auto;
												.editor {
														border: 0px solid #ddd;
														border-radius: 4px;
														box-shadow: none;
														outline: none;
														color: #333;
														width: 100%;
														font-size: 14px;
														line-height: 32px;
													}
						.editor /deep/ .avatar-uploader {
							height: 0;
							line-height: 0;
						}
						.editor /deep/.ql-toolbar {
							background: none;
						}
						.editor /deep/.ql-container {
							background: none;
							min-height: 180px;
						}
						.editor /deep/.ql-container .ql-blank::before {
							color: #999;
						}
					}
					.comment-btn {
												padding: 0 0 0 80px;
												margin: 10px 0 0;
												background: none;
												width: 100%;
												text-align: left;
												height: auto;
												.submitBtn {
														border: 0;
														cursor: pointer;
														padding: 0 20px;
														margin: 0 20px 0 0;
														color: #fff;
														font-size: 15px;
														line-height: 40px;
														border-radius: 4px;
														outline: none;
														background: #157ED2;
														width: auto;
														min-width: 100px;
														height: 40px;
													}
						.submitBtn:hover {
														opacity: 0.7;
													}
						.resetBtn {
														border: 0;
														cursor: pointer;
														padding: 0 20px;
														margin: 0 20px 0 0;
														color: rgba(255, 255, 255, 1);
														font-size: 15px;
														line-height: 40px;
														border-radius: 4px;
														outline: none;
														background: #999;
														width: auto;
														min-width: 100px;
														height: 40px;
													}
						.resetBtn:hover {
														opacity: 0.7;
													}
					}
				}
				.comment-list {
										box-shadow: none;
										padding: 0 20px;
										.comment-item {
												padding: 8px 0;
												margin: 0 0 20px;
												width: 100%;
												border-color: #999;
												border-width: 0 0 0px 0;
												align-items: center;
												border-style: solid;
												height: auto;
												.user {
														padding: 5px 10px;
														background: none;
														display: flex;
														width: 100%;
														border-color: #eee;
														border-width: 1px;
														align-items: center;
														border-style: solid;
														height: auto;
														img {
																border-radius: 100%;
																margin: 0 10px 0 0;
																object-fit: cover;
																width: 40px;
																height: 40px;
															}
							.name {
																color: #333;
																font-size: 16px;
															}
						}
						.content-block-ask {
														border-radius: 4px;
														padding: 8px;
														box-shadow: none;
														margin: 10px 0px 0px;
														word-wrap: break-word;
														color: #666;
														background: none;
														font-size: 15px;
														line-height: 30px;
														.commentBtn {
																margin: 8px 0 0 0;
																display: flex;
																width: 100%;
																justify-content: flex-end;
																align-items: center;
																height: 40px;
																.delBtn {
																		border: 0;
																		cursor: pointer;
																		border-radius: 4px;
																		padding: 0 20px;
																		margin: 0 10px;
																		outline: none;
																		color: rgba(255, 255, 255, 1);
																		background: rgba(255, 0, 0, 1);
																		width: auto;
																		font-size: 14px;
																		line-height: 40px;
																		height: 40px;
																	}
							}
						}
					}
				}
			}
			.contactus {
								box-shadow: 0 1px 6px rgba(0,0,0,.1);
								margin: 0 0 0 -210px;
								top: 250px;
								left: 0;
								background: #fff;
								width: 200px;
								position: absolute;
								height: auto;
								.contactus-title {
										color: #fff;
										background: red;
										width: 100%;
										font-size: 14px;
										line-height: 44px;
										text-align: center;
									}
				.contactus-list {
										padding: 5px 5px 20px;
										width: 100%;
										height: auto;
										.phone_item {
												display: flex;
												width: 100%;
												height: auto;
												.label {
														color: #333;
														font-size: 14px;
														line-height: 30px;
													}
						.text {
														color: #333;
														flex: 1;
														font-size: 14px;
														line-height: 30px;
													}
					}
					.mobile_item {
												display: flex;
												width: 100%;
												height: auto;
												.label {
														color: #333;
														font-size: 14px;
														line-height: 30px;
													}
						.text {
														color: #333;
														flex: 1;
														font-size: 14px;
														line-height: 30px;
													}
					}
					.email_item {
												display: flex;
												width: 100%;
												height: auto;
												.label {
														color: #333;
														font-size: 14px;
														line-height: 30px;
													}
						.text {
														color: #333;
														flex: 1;
														font-size: 14px;
														line-height: 30px;
													}
					}
					.addr_item {
												display: flex;
												width: 100%;
												height: auto;
												.label {
														color: #333;
														font-size: 14px;
														line-height: 30px;
													}
						.text {
														color: #333;
														flex: 1;
														font-size: 14px;
														line-height: 30px;
													}
					}
				}
				.icon {
										border-radius: 100%;
										margin: 0 0 0 -15px;
										color: #fff;
										left: 50%;
										bottom: -15px;
										background: red;
										width: 32px;
										font-size: 14px;
										line-height: 32px;
										position: absolute;
										text-align: center;
									}
			}
		}
	}
</style>