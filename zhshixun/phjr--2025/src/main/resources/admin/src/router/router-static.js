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
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import qiye from '@/views/modules/qiye/list'
	import yinxingguanliyuan from '@/views/modules/yinxingguanliyuan/list'
	import users from '@/views/modules/users/list'
	import fengkongguanliyuan from '@/views/modules/fengkongguanliyuan/list'
	import daikuanfuwu from '@/views/modules/daikuanfuwu/list'
	import daikuanjilu from '@/views/modules/daikuanjilu/list'
	import fengkongshuju from '@/views/modules/fengkongshuju/list'
	import daiqianyue from '@/views/modules/daiqianyue/list'
	import yiqianyue from '@/views/modules/yiqianyue/list'
	import daihaikuan from '@/views/modules/daihaikuan/list'
	import yiyuqi from '@/views/modules/yiyuqi/list'
	import haikuanjilu from '@/views/modules/haikuanjilu/list'
	import jianglijilu from '@/views/modules/jianglijilu/list'
	import xuanchuanxinxi from '@/views/modules/xuanchuanxinxi/list'
	import kabao from '@/views/modules/kabao/list'
	import news from '@/views/modules/news/list'
	import friendlink from '@/views/modules/friendlink/list'
	import messages from '@/views/modules/messages/list'
	import menu from '@/views/modules/menu/list'
	import discussdaikuanfuwu from '@/views/modules/discussdaikuanfuwu/list'
	import discussxuanchuanxinxi from '@/views/modules/discussxuanchuanxinxi/list'
	import discussnews from '@/views/modules/discussnews/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/qiye',
		name: '企业',
		component: qiye
	}
	,{
		path: '/yinxingguanliyuan',
		name: '银行管理员',
		component: yinxingguanliyuan
	}
	,{
		path: '/users',
		name: '平台管理员',
		component: users
	}
	,{
		path: '/fengkongguanliyuan',
		name: '风控管理员',
		component: fengkongguanliyuan
	}
	,{
		path: '/daikuanfuwu',
		name: '贷款服务',
		component: daikuanfuwu
	}
	,{
		path: '/daikuanjilu',
		name: '贷款记录',
		component: daikuanjilu
	}
	,{
		path: '/daikuanjilustat',
		name: '贷款记录统计',
		component: daikuanjilu
	}
	,{
		path: '/fengkongshuju',
		name: '风控数据',
		component: fengkongshuju
	}
	,{
		path: '/daiqianyue',
		name: '待签约',
		component: daiqianyue
	}
	,{
		path: '/yiqianyue',
		name: '已签约',
		component: yiqianyue
	}
	,{
		path: '/daihaikuan',
		name: '待还款',
		component: daihaikuan
	}
	,{
		path: '/daihaikuanstat',
		name: '待还款统计',
		component: daihaikuan
	}
	,{
		path: '/yiyuqi',
		name: '已逾期',
		component: yiyuqi
	}
	,{
		path: '/yiyuqistat',
		name: '已逾期统计',
		component: yiyuqi
	}
	,{
		path: '/haikuanjilu',
		name: '还款记录',
		component: haikuanjilu
	}
	,{
		path: '/haikuanjilustat',
		name: '还款记录统计',
		component: haikuanjilu
	}
	,{
		path: '/jianglijilu',
		name: '奖励记录',
		component: jianglijilu
	}
	,{
		path: '/xuanchuanxinxi',
		name: '宣传信息',
		component: xuanchuanxinxi
	}
	,{
		path: '/kabao',
		name: '卡包',
		component: kabao
	}
	,{
		path: '/news',
		name: '活动资讯',
		component: news
	}
	,{
		path: '/friendlink',
		name: '友情链接',
		component: friendlink
	}
	,{
		path: '/messages',
		name: '用户留言',
		component: messages
	}
	,{
		path: '/menu',
		name: '菜单',
		component: menu
	}
	,{
		path: '/discussdaikuanfuwu',
		name: '评论',
		component: discussdaikuanfuwu
	}
	,{
		path: '/discussxuanchuanxinxi',
		name: '评论',
		component: discussxuanchuanxinxi
	}
	,{
		path: '/discussnews',
		name: '活动资讯评论',
		component: discussnews
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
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
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
