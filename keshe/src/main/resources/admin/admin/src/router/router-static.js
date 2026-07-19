import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import register from '@/views/register'
import center from '@/views/center'
import chengzhangchakan from '@/views/modules/chengzhang/chakan'
import chengzhangmana from '@/views/modules/chengzhang/mana'
import chengzhangadd from '@/views/modules/chengzhang/chengzhang-add'
import chengzhangchakanmy from '@/views/modules/chengzhang/chakanmy'
import chengzhangmanamy from '@/views/modules/chengzhang/manamy'
import chengzhangmanamybyyingerusersid from '@/views/modules/chengzhang/manamybyyingerusersid'
import chengzhangaddsl from '@/views/modules/chengzhang/chengzhang-addsl'
import dxchakan from '@/views/modules/dx/chakan'
import dxmana from '@/views/modules/dx/mana'
import dxadd from '@/views/modules/dx/dx-add'
import gexingchakan from '@/views/modules/gexing/chakan'
import gexingmana from '@/views/modules/gexing/mana'
import gexingadd from '@/views/modules/gexing/gexing-add'
import gexingchakanmy from '@/views/modules/gexing/chakanmy'
import gexingmanamy from '@/views/modules/gexing/manamy'
import gexingaddsl from '@/views/modules/gexing/gexing-addsl'
import gonggaochakan from '@/views/modules/gonggao/chakan'
import gonggaomana from '@/views/modules/gonggao/mana'
import gonggaoadd from '@/views/modules/gonggao/gonggao-add'
import jiajiaochakan from '@/views/modules/jiajiao/chakan'
import jiajiaomana from '@/views/modules/jiajiao/mana'
import jiajiaoadd from '@/views/modules/jiajiao/jiajiao-add'
import jiajiaochakanmy from '@/views/modules/jiajiao/chakanmy'
import jiajiaomanamy from '@/views/modules/jiajiao/manamy'
import jiajiaoaddsl from '@/views/modules/jiajiao/jiajiao-addsl'
import leibiechakan from '@/views/modules/leibie/chakan'
import leibiemana from '@/views/modules/leibie/mana'
import leibieadd from '@/views/modules/leibie/leibie-add'
import lianjiechakan from '@/views/modules/lianjie/chakan'
import lianjiemana from '@/views/modules/lianjie/mana'
import lianjieadd from '@/views/modules/lianjie/lianjie-add'
import liuyanchakan from '@/views/modules/liuyan/chakan'
import liuyanmana from '@/views/modules/liuyan/mana'
import liuyanadd from '@/views/modules/liuyan/liuyan-add'
import liuyanchakanmy from '@/views/modules/liuyan/chakanmy'
import liuyanmanamy from '@/views/modules/liuyan/manamy'
import liuyanaddsl from '@/views/modules/liuyan/liuyan-addsl'
import lunbochakan from '@/views/modules/lunbo/chakan'
import lunbomana from '@/views/modules/lunbo/mana'
import lunboadd from '@/views/modules/lunbo/lunbo-add'
import pinglunchakan from '@/views/modules/pinglun/chakan'
import pinglunmana from '@/views/modules/pinglun/mana'
import pinglunadd from '@/views/modules/pinglun/pinglun-add'
import pinglunchakanmy from '@/views/modules/pinglun/chakanmy'
import pinglunmanamy from '@/views/modules/pinglun/manamy'
import pinglunaddsl from '@/views/modules/pinglun/pinglun-addsl'
import shipinchakan from '@/views/modules/shipin/chakan'
import shipinmana from '@/views/modules/shipin/mana'
import shipinadd from '@/views/modules/shipin/shipin-add'
import shoucangchakan from '@/views/modules/shoucang/chakan'
import shoucangmana from '@/views/modules/shoucang/mana'
import shoucangadd from '@/views/modules/shoucang/shoucang-add'
import shoucangchakanmy from '@/views/modules/shoucang/chakanmy'
import shoucangmanamy from '@/views/modules/shoucang/manamy'
import shoucangaddsl from '@/views/modules/shoucang/shoucang-addsl'
import userschakan from '@/views/modules/users/chakan'
import usersmana from '@/views/modules/users/mana'
import usersadd from '@/views/modules/users/users-add'
import yingerchakan from '@/views/modules/yinger/chakan'
import yingermana from '@/views/modules/yinger/mana'
import yingeradd from '@/views/modules/yinger/yinger-add'
import yingerchakanmy from '@/views/modules/yinger/chakanmy'
import yingermanamy from '@/views/modules/yinger/manamy'
import yingeraddsl from '@/views/modules/yinger/yinger-addsl'
import zoushichakan from '@/views/modules/zoushi/chakan'
import zoushimana from '@/views/modules/zoushi/mana'
import zoushiadd from '@/views/modules/zoushi/zoushi-add'
import zoushichakanmy from '@/views/modules/zoushi/chakanmy'
import zoushimanamy from '@/views/modules/zoushi/manamy'
import zoushiaddsl from '@/views/modules/zoushi/zoushi-addsl'


//2.配置路由   注意：名字
const routes = [{
  path: '/index',
  name: '首页',
  component: Index,
  children: [{
    // 这里不设置值，是把main作为默认页面
    path: '/',
    name: '首页',
    component: Home,
    meta: { icon: '', title: 'center' }
  }
  , {
    path: '/updatePassword',
    name: '修改密码',
    component: UpdatePassword,
    meta: { icon: '', title: 'updatePassword' }
  }, {
    path: '/center',
    name: '修改资料',
    component: center,
    meta: { icon: '', title: 'center' }
  }
  , {
    path: '/chengzhangchakan',
    name: '成长记录查看',
    component: chengzhangchakan
  }
  , {
    path: '/chengzhangmana',
    name: '成长记录查询',
    component: chengzhangmana
  }
  , {
    path: '/chengzhangadd',
    name: '成长记录添加',
    component: chengzhangadd
  }
  , {
    path: '/chengzhangchakanmy',
    name: '查看我的成长记录',
    component: chengzhangchakanmy
  }
  , {
    path: '/chengzhangmanamy',
    name: '管理我的成长记录',
    component: chengzhangmanamy
  }
  , {
    path: '/chengzhangmanamybyyingerusersid',
    name: '管理我的成长记录',
    component: chengzhangmanamybyyingerusersid
  }
  , {
    path: '/chengzhangaddsl',
    name: '成长记录添加',
    component: chengzhangaddsl
  }
  , {
    path: '/dxchakan',
    name: '信息介绍查看',
    component: dxchakan
  }
  , {
    path: '/dxmana',
    name: '信息介绍查询',
    component: dxmana
  }
  , {
    path: '/dxadd',
    name: '信息介绍添加',
    component: dxadd
  }
  , {
    path: '/gexingchakan',
    name: '成长计划查看',
    component: gexingchakan
  }
  , {
    path: '/gexingmana',
    name: '成长计划查询',
    component: gexingmana
  }
  , {
    path: '/gexingadd',
    name: '成长计划添加',
    component: gexingadd
  }
  , {
    path: '/gexingchakanmy',
    name: '查看我的成长计划',
    component: gexingchakanmy
  }
  , {
    path: '/gexingmanamy',
    name: '管理我的成长计划',
    component: gexingmanamy
  }
  , {
    path: '/gexingaddsl',
    name: '成长计划添加',
    component: gexingaddsl
  }
  , {
    path: '/gonggaochakan',
    name: '公告查看',
    component: gonggaochakan
  }
  , {
    path: '/gonggaomana',
    name: '公告查询',
    component: gonggaomana
  }
  , {
    path: '/gonggaoadd',
    name: '公告添加',
    component: gonggaoadd
  }
  , {
    path: '/jiajiaochakan',
    name: '招聘家教查看',
    component: jiajiaochakan
  }
  , {
    path: '/jiajiaomana',
    name: '招聘家教查询',
    component: jiajiaomana
  }
  , {
    path: '/jiajiaoadd',
    name: '招聘家教添加',
    component: jiajiaoadd
  }
  , {
    path: '/jiajiaochakanmy',
    name: '查看我的招聘家教',
    component: jiajiaochakanmy
  }
  , {
    path: '/jiajiaomanamy',
    name: '管理我的招聘家教',
    component: jiajiaomanamy
  }
  , {
    path: '/jiajiaoaddsl',
    name: '招聘家教添加',
    component: jiajiaoaddsl
  }
  , {
    path: '/leibiechakan',
    name: '类别查看',
    component: leibiechakan
  }
  , {
    path: '/leibiemana',
    name: '类别查询',
    component: leibiemana
  }
  , {
    path: '/leibieadd',
    name: '类别添加',
    component: leibieadd
  }
  , {
    path: '/lianjiechakan',
    name: '友情链接查看',
    component: lianjiechakan
  }
  , {
    path: '/lianjiemana',
    name: '友情链接查询',
    component: lianjiemana
  }
  , {
    path: '/lianjieadd',
    name: '友情链接添加',
    component: lianjieadd
  }
  , {
    path: '/liuyanchakan',
    name: '留言查看',
    component: liuyanchakan
  }
  , {
    path: '/liuyanmana',
    name: '留言查询',
    component: liuyanmana
  }
  , {
    path: '/liuyanadd',
    name: '留言添加',
    component: liuyanadd
  }
  , {
    path: '/liuyanchakanmy',
    name: '查看我的留言',
    component: liuyanchakanmy
  }
  , {
    path: '/liuyanmanamy',
    name: '管理我的留言',
    component: liuyanmanamy
  }
  , {
    path: '/liuyanaddsl',
    name: '留言添加',
    component: liuyanaddsl
  }
  , {
    path: '/lunbochakan',
    name: '轮播图查看',
    component: lunbochakan
  }
  , {
    path: '/lunbomana',
    name: '轮播图查询',
    component: lunbomana
  }
  , {
    path: '/lunboadd',
    name: '轮播图添加',
    component: lunboadd
  }
  , {
    path: '/pinglunchakan',
    name: '评论查看',
    component: pinglunchakan
  }
  , {
    path: '/pinglunmana',
    name: '评论查询',
    component: pinglunmana
  }
  , {
    path: '/pinglunadd',
    name: '评论添加',
    component: pinglunadd
  }
  , {
    path: '/pinglunchakanmy',
    name: '查看我的评论',
    component: pinglunchakanmy
  }
  , {
    path: '/pinglunmanamy',
    name: '管理我的评论',
    component: pinglunmanamy
  }
  , {
    path: '/pinglunaddsl',
    name: '评论添加',
    component: pinglunaddsl
  }
  , {
    path: '/shipinchakan',
    name: '早教课程查看',
    component: shipinchakan
  }
  , {
    path: '/shipinmana',
    name: '早教课程查询',
    component: shipinmana
  }
  , {
    path: '/shipinadd',
    name: '早教课程添加',
    component: shipinadd
  }
  , {
    path: '/shoucangchakan',
    name: '收藏查看',
    component: shoucangchakan
  }
  , {
    path: '/shoucangmana',
    name: '收藏查询',
    component: shoucangmana
  }
  , {
    path: '/shoucangadd',
    name: '收藏添加',
    component: shoucangadd
  }
  , {
    path: '/shoucangchakanmy',
    name: '查看我的收藏',
    component: shoucangchakanmy
  }
  , {
    path: '/shoucangmanamy',
    name: '管理我的收藏',
    component: shoucangmanamy
  }
  , {
    path: '/shoucangaddsl',
    name: '收藏添加',
    component: shoucangaddsl
  }
  , {
    path: '/userschakan',
    name: '用户查看',
    component: userschakan
  }
  , {
    path: '/usersmana',
    name: '用户查询',
    component: usersmana
  }
  , {
    path: '/usersadd',
    name: '用户添加',
    component: usersadd
  }
  , {
    path: '/yingerchakan',
    name: '婴儿信息查看',
    component: yingerchakan
  }
  , {
    path: '/yingermana',
    name: '婴儿信息查询',
    component: yingermana
  }
  , {
    path: '/yingeradd',
    name: '婴儿信息添加',
    component: yingeradd
  }
  , {
    path: '/yingerchakanmy',
    name: '查看我的婴儿信息',
    component: yingerchakanmy
  }
  , {
    path: '/yingermanamy',
    name: '管理我的婴儿信息',
    component: yingermanamy
  }
  , {
    path: '/yingeraddsl',
    name: '婴儿信息添加',
    component: yingeraddsl
  }
  , {
    path: '/zoushichakan',
    name: '走失记录查看',
    component: zoushichakan
  }
  , {
    path: '/zoushimana',
    name: '走失记录查询',
    component: zoushimana
  }
  , {
    path: '/zoushiadd',
    name: '走失记录添加',
    component: zoushiadd
  }
  , {
    path: '/zoushichakanmy',
    name: '查看我的走失记录',
    component: zoushichakanmy
  }
  , {
    path: '/zoushimanamy',
    name: '管理我的走失记录',
    component: zoushimanamy
  }
  , {
    path: '/zoushiaddsl',
    name: '走失记录添加',
    component: zoushiaddsl
  }

  ]
},
{
  path: '/login',
  name: 'login',
  component: Login,
  meta: { icon: '', title: 'login' }
},
{
  path: '/register',
  name: 'register',
  component: register,
  meta: { icon: '', title: 'register' }
},
{
  path: '/',
  name: '首页',
  redirect: '/index'
}, /*默认跳转路由*/
{
  path: '*',
  component: NotFound
}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})

//路由导航冗余报错（路由重复）
const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
  return originalPush.call(this, location).catch(err => err)
}

export default router;
