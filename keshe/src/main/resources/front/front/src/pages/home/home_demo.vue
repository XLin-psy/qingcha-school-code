<template>
	<div class="dy-index-home-div">

		<!--图片列表 样式2 -->
		<div v-if="tpList2.length > 0" class="dy-index-home-tp-list2-div"  v-show="true">
			<div class="dy-index-home-tp-list2-title-div">
				<span class="dy-index-home-tp-list2-title-span">商品信息</span>
			</div>
			<div class="dy-index-home-tp-list2-info-div">
				<div  class="dy-index-home-tp-list2-info-first-div"
					 @click="toDetail('shangpinDetail', tpList2[0].id)">
					<img :src="baseUrl + tpList2[0].image" />
					<div class="dy-index-home-tp-list2-info-title-div">
						<div>
							{{ tpList2[0].mingcheng }}
							<span class="dy-list-div-box-item-price" v-if="tpList2[0].jiage">{{ '\u3000' + '\u3000' }}￥{{
								tpList2[0].jiage }}</span>
						</div>

					</div>
				</div>
				<div class="dy-index-home-tp-list2-info-div-2">
					<div v-if="tpList2.length > 1"  @click="toDetail('shangpinDetail', tpList2[1].id)" class="dy-index-home-tp-list2-info-item-div-2">
						<img :src="baseUrl + tpList2[1].image" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList2[1].mingcheng }}
								<span class="dy-list-div-box-item-price" v-if="tpList2[1].jiage">{{ '\u3000' + '\u3000'
								}}￥{{
	tpList2[1].jiage }}</span>
							</div>
						</div>
					</div>
					<div v-if="tpList2.length > 2" @click="toDetail('shangpinDetail', tpList2[2].id)"
						 class="dy-index-home-tp-list2-info-item-div-2" style="float: right;">
						<img :src="baseUrl + tpList2[2].image" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList2[2].mingcheng }}
								<span class="dy-list-div-box-item-price" v-if="tpList2[2].jiage">{{ '\u3000' + '\u3000'
								}}￥{{
	tpList2[2].jiage }}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="dy-index-home-tp-list2-info-div-2">
					<div v-if="tpList2.length > 3" @click="toDetail('shangpinDetail', tpList2[3].id)"
						 class="dy-index-home-tp-list2-info-item-div-2">
						<img :src="baseUrl + tpList2[3].image" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList2[3].mingcheng }}
								<span class="dy-list-div-box-item-price" v-if="tpList2[3].jiage">{{ '\u3000' + '\u3000'
								}}￥{{
	tpList2[3].jiage }}</span>
							</div>
						</div>
					</div>
					<div v-if="tpList2.length > 4" @click="toDetail('shangpinDetail', tpList2[4].id)"
						 class="dy-index-home-tp-list2-info-item-div-2" style="float: right;">
						<img :src="baseUrl + tpList2[4].image" alt="" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList2[4].mingcheng }}
								<span class="dy-list-div-box-item-price" v-if="tpList2[4].jiage">{{ '\u3000' + '\u3000'
								}}￥{{+tpList2[4].jiage }}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div @click="moreBtn('shangpinManaTp')" class="dy-index-home-more-div-2">
				<span>查看更多</span>
				<i v-if="true" class="el-icon-d-arrow-right"></i>
			</div>

		</div>

		
		<!--图片列表 样式2 -->
		<div v-if="tpList4.length > 0 && false" class="dy-index-home-tp-list2-div" v-show="true">
			<div class="dy-index-home-tp-list2-title-div">
				<span class="dy-index-home-tp-list2-title-span">公告</span>
			</div>
			<div class="dy-index-home-tp-list2-info-div">
				<div v-if="tpList4.length > 0" class="dy-index-home-tp-list2-info-first-div"
					@click="toDetail('gonggaoDetail', tpList4[0].id)">
					<img :src="baseUrl + tpList4[0].tupian" />
					<div class="dy-index-home-tp-list2-info-title-div">
						<div>
							{{ tpList4[0].biaoti }}
							<span class="dy-list-div-box-item-price" v-if="tpList4[0].jiage">{{ '\u3000' + '\u3000' }}￥{{
								tpList4[0].jiage }}</span>
						</div>

					</div>
				</div>
				<div class="dy-index-home-tp-list2-info-div-2">
					<div v-if="tpList4.length > 1"  @click="toDetail('gonggaoDetail', tpList4[1].id)" class="dy-index-home-tp-list2-info-item-div-2">
						<img :src="baseUrl + tpList4[1].tupian" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList4[1].biaoti }}
								<span class="dy-list-div-box-item-price" v-if="tpList4[1].jiage">{{ '\u3000' + '\u3000'
								}}￥{{
	tpList4[1].jiage }}</span>
							</div>
						</div>
					</div>
					<div v-if="tpList4.length > 2" @click="toDetail('gonggaoDetail', tpList4[2].id)"
						class="dy-index-home-tp-list2-info-item-div-2" style="float: right;">
						<img :src="baseUrl + tpList4[2].tupian" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList4[2].biaoti }}
								<span class="dy-list-div-box-item-price" v-if="tpList4[2].jiage">{{ '\u3000' + '\u3000'
								}}￥{{
	tpList4[2].jiage }}</span>
							</div>
						</div>
					</div>
				</div>
				<div class="dy-index-home-tp-list2-info-div-2">
					<div v-if="tpList4.length > 3" @click="toDetail('gonggaoDetail', tpList4[3].id)"
						class="dy-index-home-tp-list2-info-item-div-2">
						<img :src="baseUrl + tpList4[3].tupian" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList4[3].biaoti }}
								<span class="dy-list-div-box-item-price" v-if="tpList4[3].jiage">{{ '\u3000' + '\u3000'
								}}￥{{
	tpList4[3].jiage }}</span>
							</div>
						</div>
					</div>
					<div v-if="tpList4.length > 4" @click="toDetail('gonggaoDetail', tpList4[4].id)"
						class="dy-index-home-tp-list2-info-item-div-2" style="float: right;">
						<img :src="baseUrl + tpList4[4].tupian" alt="" />
						<div class="dy-index-home-tp-list2-info-title-div">
							<div>
								{{ tpList4[4].biaoti }}
								<span class="dy-list-div-box-item-price" v-if="tpList4[4].jiage">{{ '\u3000' + '\u3000'
								}}￥{{+tpList4[4].jiage }}</span>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div @click="moreBtn('gonggaoManaTp')" class="dy-index-home-more-div-2">
				<span>查看更多</span>
				<i v-if="true" class="el-icon-d-arrow-right"></i>
			</div>

		</div>

		<!--图片列表 样式1 -->
		<div v-if="tpList.length > 0" class="dy-index-home-tp-list-div"  v-show="true">
			<div class="dy-index-home-tp-list-title-div">
				<span class="dy-index-home-tp-list-title-span">公告信息</span>
			</div>
			<!-- 图片数据列表 -->
			<div class="dy-index-home-tp-list-item-div">
				<div v-for="(item, index) in tpList" :key="index" @click="toDetail('gonggaoDetail', item.id)"
					class="dy-index-home-tp-list-div-box">
					<img class="dy-index-home-tp-list-div-box-item-img" :src="baseUrl + item.tupian" />
					<div class="dy-index-home-tp-list-div-box-item-info">
						<div class="dy-index-home-tp-list-div-box-item-mingcheng">
							{{ item.biaoti }}
							<span class="dy-index-home-tp-list-div-box-item-price" v-if="item.jiage">
								&nbsp;&nbsp;&nbsp;&nbsp;￥{{ item.jiage }}
							</span>
						</div>
					</div>
				</div>
			</div>
			<div class="dy-index-home-more-div" @click="moreBtn('gonggaoManaTp')">
				<span>查看更多</span>
				<i class="el-icon-d-arrow-right"></i>
			</div>
		</div>
		
		<!-- 图片列表 样式3 -->
		<div v-if="tpList3.length > 0" class="dy-index-home-tp-list3-div" v-show="false">
			<div class="dy-index-home-tp-list3-title-div">
				<span class="dy-index-home-tp-list3-title-span">公告展示</span>
			</div>
			<div>
				<div id="dySwiper" class="swiper-container dy-index-home-tp-list3-swiper">
					<div class="swiper-wrapper">
						<div class="swiper-slide" v-for="(item, index) in tpList3" :key="index"
							@click="toDetail('gonggaoDetail', item.id)">
							<img :src="baseUrl + item.tupian" alt="" />
							<p>{{ item.biaoti }}<span v-show="item.jiage"> ￥{{ item.jiage }}</span></p>
						</div>
					</div>
					<div class="swiper-button-next"></div>
					<div class="swiper-button-prev"></div>
				</div>
			</div>
			<div class="dy-index-home-more-div-3" @click="moreBtn('gonggaoManaTp')">
				<span>查看更多</span>
				<i v-if="true" class="el-icon-d-arrow-right"></i>
			</div>


		</div>

		<!--文字列表 样式1 -->
		<div v-if="wzList.length > 0" class="dy-index-home-wz-list-div"  v-show="false">
			<div class="dy-index-home-wz-list-title-div">
				<span class="dy-index-home-wz-list-title-span">介绍</span>
			</div>
			<div v-if="wzList.length" class="dy-index-home-wz-list-item-info-div">
				<div v-if="wzList.length > 0" @click="toDetail('dxDetail', wzList[0].id)"
					class="dy-index-home-wz-list-item-first-info-div">
					<img :src="wzImgUrl" />
					<div class="dy-index-home-wz-list-item-first-info-title-div">{{ wzList[0].leibie }}</div>
					<div class="dy-index-home-wz-list-item-first-info-time-div">{{ wzList[0].addtime }}</div>
					<div style="display: -webkit-box;margin-bottom: 6px;overflow: hidden; white-space: normal; text-overflow: ellipsis;-webkit-box-orient: vertical;-webkit-line-clamp: 3;" class="dy-index-home-wz-list-item-first-info-content-div">{{ wzList[0].content }}</div>
				</div>
				<div v-if="wzList.length > 1" class="dy-index-home-wz-list-item-other-info-div">
					<div v-for="(item, index) in wzList" v-if="index < 4 && index > 0" :key="index"
						@click="toDetail('dxDetail', item.id)" class="dy-index-home-wz-list-item-other-info-detail-div">
						<div class="dy-index-home-wz-list-item-other-info-title-div">{{ item.leibie }}</div>
						<div v-if="item.addtime" class="dy-index-home-wz-list-item-other-info-time-div">{{ item.addtime }}
						</div>
						<div style="display: -webkit-box;margin-bottom: 6px;overflow: hidden; white-space: normal; text-overflow: ellipsis;-webkit-box-orient: vertical;-webkit-line-clamp: 3;" class="dy-index-home-wz-list-item-other-info-content-div">{{ item.content }}</div>
					</div>
				</div>
			</div>

			<div class="dy-index-home-more-div" @click="moreBtn('dxMana')">
				<span>查看更多</span>
				<i v-if="true" class="el-icon-d-arrow-right"></i>
			</div>
		</div>

		<!--文字列表 样式2 -->
		<div v-if="wzList2.length > 0" class="dy-index-home-wz-list2-div" v-show="true">
			<div class="dy-index-home-wz-list2-title-div">
				<span class="dy-index-home-wz-list2-title-span">介绍</span>
			</div>
			<div class="dy-index-home-wz-list2-info-div">
				<div v-for="(item, index) in wzList2" :key="index" @click="toDetail('dxDetail', item.id)" class="dy-index-home-wz-list2-item-div">
					<div class="dy-index-home-wz-list2-item-title-div">{{ item.leibie }}</div>
					<div class="dy-index-home-wz-list2-item-title2-div">{{ item.addtime }}</div>
					<div style="display: -webkit-box;margin-bottom: 6px;overflow: hidden; white-space: normal; text-overflow: ellipsis;-webkit-box-orient: vertical;-webkit-line-clamp: 2;" class="dy-index-home-wz-list2-item-content-div">{{ item.content }}</div>
					<div class="dy-index-home-wz-list2-item-title3-div">{{ "0"+(index+1) }}</div>
				</div>
			</div>

			<div class="dy-index-home-wz-list2-more-div" @click="moreBtn('dxMana')">
				<span>查看更多</span>
				<i v-if="true" class="el-icon-d-arrow-right"></i>
			</div>
		</div>


	</div>
</template>
    
<script>
export default {
	//数据集合
	data() {
		return {
			baseUrl: this.$config.baseUrl,
			wzImgUrl: require('../../assets/img/index-home-list-1.jpg'),
			wzImgUrl2: require('../../assets/img/index-home-list-1.jpg'),
			wzImgs: ['index-home-list-1.jpg', 'index-home-list-2.jpg', 'index-home-list-3.jpg', 'index-home-list-4.jpg', 'index-home-list-5.jpg'],
			tpList: [], //样式1图片列表数据
			wzList: [], //样式1文字列表数据

			tpList2: [], //样式2图片列表数据
			
			wzList2: [], //样式2文字列表数据

			tpList3: [], //样式3图片列表数据
			tpList4: [], //样式3图片列表数据
		}
	},
	created() {
		// this.$router.push({ path: 'gonggaoManaTp'});
		this.wzImgs.sort(() => {
			return (0.5 - Math.random())
		});
		this.wzImgUrl = require('../../assets/img/' + this.wzImgs[0])
		this.wzImgUrl2 = require('../../assets/img/' + this.wzImgs[1])

		this.getTpList(); //调用获取样式1图片列表数据方法

		this.getTpList2(); //调用获取样式2图片列表数据方法

		this.getTpList3(); //调用获取样式3图片列表数据方法
		this.getTpList4(); //调用获取样式3图片列表数据方法


		this.getWzList(); //调用获取样式1文字列表数据方法

		this.getWzList2(); //调用获取样式2文字列表数据方法
	},
	//方法集合
	methods: {
		//获取样式1图片列表数据方法
		getTpList() {
			this.$http.get('gonggao/manaqian', {
				params: {
					pageNo: 1,
					pageSize: 4,
					//usersId: localStorage.getItem('usersid'),
					sortProperty: 'id'  //排序字段
				}
			}).then(res => {
				if (res.data.code == 0) {
					this.tpList = res.data.data.records;
				}
			});
		},
		//获取样式2图片列表数据方法
		getTpList2() {
			this.$http.get('shangpin/manaqian', {
			//this.$http.get('gonggao/manaqian', {
				params: {
					pageNo: 1,
					pageSize: 5,
					//usersId: localStorage.getItem('usersid'),
					sortProperty: 'id'  //排序字段
				}
			}).then(res => {
				if (res.data.code == 0) {
					this.tpList2 = res.data.data.records;
				}
			});
		},

		//获取样式2图片列表数据方法
		getTpList4() {
			//this.$http.get('shangpin/manaqian', {
			this.$http.get('gonggao/manaqian', {
				params: {
					pageNo: 1,
					pageSize: 5,
					//usersId: localStorage.getItem('usersid'),
					sortProperty: 'id'  //排序字段
				}
			}).then(res => {
				if (res.data.code == 0) {
					this.tpList4 = res.data.data.records;
				}
			});
		},

		//获取样式3图片列表数据方法
		getTpList3() {
			this.$http.get('gonggao/manaqian', {
				params: {
					pageNo: 1,
					pageSize: 4,
					//usersId: localStorage.getItem('usersid'),
					sortProperty: 'id'
				}
			}).then(res => {
				if (res.data.code == 0) {
					this.tpList3 = res.data.data.records;
					this.$nextTick(() => {
						new Swiper('#dySwiper', {
							loop: true,
							speed: 500,
							slidesPerView: Number(3),
							spaceBetween: Number(10),
							autoplay: { "delay": 3000, "disableOnInteraction": false },
							centeredSlides: true,
							watchSlidesProgress: true,
							on: {
								setTranslate: function () {
									var slides = this.slides
									for (var i = 0; i < slides.length; i++) {
										var slide = slides.eq(i)
										var progress = slides[i].progress
										slide.css({
											'opacity': '',
											'background': ''
										});
										slide.transform(''); //清除样式
										slide.transform('scale(' + (1.5 - Math.abs(progress) / 4) + ')');
									}
								},
								setTransition: function (transition) {
									for (var i = 0; i < this.slides.length; i++) {
										var slide = this.slides.eq(i)
										slide.transition(transition);
									}
								},
							},
							navigation: { "nextEl": ".swiper-button-next", "prevEl": ".swiper-button-prev" },
						});
					})
				}
			});
		},

		//获取样式1文字列表数据方法
		getWzList() {
			this.$http.get('dx/manaqian', {
				params: {
					pageNo: 1,
					pageSize: 6,
					//usersId: localStorage.getItem('usersid'),
					sortProperty: 'id' //排序字段
				}
			}).then(res => {
				if (res.data.code == 0) {
					this.wzList = res.data.data.records;
				}
			});
		},

		//获取样式2文字列表数据方法
		getWzList2() {
			this.$http.get('dx/manaqian', {
				params: {
					pageNo: 1,
					pageSize: 10,
					//usersId: localStorage.getItem('usersid'),
					sortProperty: 'id' //排序字段
				}
			}).then(res => {
				if (res.data.code == 0) {
					this.wzList2 = res.data.data.records;
				}
			});
		},
		toDetail(path, id) {
			this.$router.push({ path: '/index/' + path, query: { id: id } });
		},
		moreBtn(path) {
			this.$router.push({ path: '/index/' + path });
		}
	}
}
</script>
    
<style rel="stylesheet/scss" lang="scss" scoped>
</style>
    