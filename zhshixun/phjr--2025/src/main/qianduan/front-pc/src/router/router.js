import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Messages from '../pages/messages/list'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import qiyeList from '../pages/qiye/list'
import qiyeDetail from '../pages/qiye/detail'
import qiyeAdd from '../pages/qiye/add'
import yinxingguanliyuanList from '../pages/yinxingguanliyuan/list'
import yinxingguanliyuanDetail from '../pages/yinxingguanliyuan/detail'
import yinxingguanliyuanAdd from '../pages/yinxingguanliyuan/add'
import fengkongguanliyuanList from '../pages/fengkongguanliyuan/list'
import fengkongguanliyuanDetail from '../pages/fengkongguanliyuan/detail'
import fengkongguanliyuanAdd from '../pages/fengkongguanliyuan/add'
import daikuanfuwuList from '../pages/daikuanfuwu/list'
import daikuanfuwuDetail from '../pages/daikuanfuwu/detail'
import daikuanfuwuAdd from '../pages/daikuanfuwu/add'
import daikuanjiluList from '../pages/daikuanjilu/list'
import daikuanjiluDetail from '../pages/daikuanjilu/detail'
import daikuanjiluAdd from '../pages/daikuanjilu/add'
import fengkongshujuList from '../pages/fengkongshuju/list'
import fengkongshujuDetail from '../pages/fengkongshuju/detail'
import fengkongshujuAdd from '../pages/fengkongshuju/add'
import daiqianyueList from '../pages/daiqianyue/list'
import daiqianyueDetail from '../pages/daiqianyue/detail'
import daiqianyueAdd from '../pages/daiqianyue/add'
import yiqianyueList from '../pages/yiqianyue/list'
import yiqianyueDetail from '../pages/yiqianyue/detail'
import yiqianyueAdd from '../pages/yiqianyue/add'
import daihaikuanList from '../pages/daihaikuan/list'
import daihaikuanDetail from '../pages/daihaikuan/detail'
import daihaikuanAdd from '../pages/daihaikuan/add'
import yiyuqiList from '../pages/yiyuqi/list'
import yiyuqiDetail from '../pages/yiyuqi/detail'
import yiyuqiAdd from '../pages/yiyuqi/add'
import haikuanjiluList from '../pages/haikuanjilu/list'
import haikuanjiluDetail from '../pages/haikuanjilu/detail'
import haikuanjiluAdd from '../pages/haikuanjilu/add'
import jianglijiluList from '../pages/jianglijilu/list'
import jianglijiluDetail from '../pages/jianglijilu/detail'
import jianglijiluAdd from '../pages/jianglijilu/add'
import xuanchuanxinxiList from '../pages/xuanchuanxinxi/list'
import xuanchuanxinxiDetail from '../pages/xuanchuanxinxi/detail'
import xuanchuanxinxiAdd from '../pages/xuanchuanxinxi/add'
import kabaoList from '../pages/kabao/list'
import kabaoDetail from '../pages/kabao/detail'
import kabaoAdd from '../pages/kabao/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import friendlinkList from '../pages/friendlink/list'
import friendlinkDetail from '../pages/friendlink/detail'
import friendlinkAdd from '../pages/friendlink/add'
import menuList from '../pages/menu/list'
import menuDetail from '../pages/menu/detail'
import menuAdd from '../pages/menu/add'
import discussdaikuanfuwuList from '../pages/discussdaikuanfuwu/list'
import discussdaikuanfuwuDetail from '../pages/discussdaikuanfuwu/detail'
import discussdaikuanfuwuAdd from '../pages/discussdaikuanfuwu/add'
import discussxuanchuanxinxiList from '../pages/discussxuanchuanxinxi/list'
import discussxuanchuanxinxiDetail from '../pages/discussxuanchuanxinxi/detail'
import discussxuanchuanxinxiAdd from '../pages/discussxuanchuanxinxi/add'
import discussnewsList from '../pages/discussnews/list'
import discussnewsDetail from '../pages/discussnews/detail'
import discussnewsAdd from '../pages/discussnews/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'messages',
					component: Messages
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'qiye',
					component: qiyeList
				},
				{
					path: 'qiyeDetail',
					component: qiyeDetail
				},
				{
					path: 'qiyeAdd',
					component: qiyeAdd
				},
				{
					path: 'yinxingguanliyuan',
					component: yinxingguanliyuanList
				},
				{
					path: 'yinxingguanliyuanDetail',
					component: yinxingguanliyuanDetail
				},
				{
					path: 'yinxingguanliyuanAdd',
					component: yinxingguanliyuanAdd
				},
				{
					path: 'fengkongguanliyuan',
					component: fengkongguanliyuanList
				},
				{
					path: 'fengkongguanliyuanDetail',
					component: fengkongguanliyuanDetail
				},
				{
					path: 'fengkongguanliyuanAdd',
					component: fengkongguanliyuanAdd
				},
				{
					path: 'daikuanfuwu',
					component: daikuanfuwuList
				},
				{
					path: 'daikuanfuwuDetail',
					component: daikuanfuwuDetail
				},
				{
					path: 'daikuanfuwuAdd',
					component: daikuanfuwuAdd
				},
				{
					path: 'daikuanjilu',
					component: daikuanjiluList
				},
				{
					path: 'daikuanjiluDetail',
					component: daikuanjiluDetail
				},
				{
					path: 'daikuanjiluAdd',
					component: daikuanjiluAdd
				},
				{
					path: 'fengkongshuju',
					component: fengkongshujuList
				},
				{
					path: 'fengkongshujuDetail',
					component: fengkongshujuDetail
				},
				{
					path: 'fengkongshujuAdd',
					component: fengkongshujuAdd
				},
				{
					path: 'daiqianyue',
					component: daiqianyueList
				},
				{
					path: 'daiqianyueDetail',
					component: daiqianyueDetail
				},
				{
					path: 'daiqianyueAdd',
					component: daiqianyueAdd
				},
				{
					path: 'yiqianyue',
					component: yiqianyueList
				},
				{
					path: 'yiqianyueDetail',
					component: yiqianyueDetail
				},
				{
					path: 'yiqianyueAdd',
					component: yiqianyueAdd
				},
				{
					path: 'daihaikuan',
					component: daihaikuanList
				},
				{
					path: 'daihaikuanDetail',
					component: daihaikuanDetail
				},
				{
					path: 'daihaikuanAdd',
					component: daihaikuanAdd
				},
				{
					path: 'yiyuqi',
					component: yiyuqiList
				},
				{
					path: 'yiyuqiDetail',
					component: yiyuqiDetail
				},
				{
					path: 'yiyuqiAdd',
					component: yiyuqiAdd
				},
				{
					path: 'haikuanjilu',
					component: haikuanjiluList
				},
				{
					path: 'haikuanjiluDetail',
					component: haikuanjiluDetail
				},
				{
					path: 'haikuanjiluAdd',
					component: haikuanjiluAdd
				},
				{
					path: 'jianglijilu',
					component: jianglijiluList
				},
				{
					path: 'jianglijiluDetail',
					component: jianglijiluDetail
				},
				{
					path: 'jianglijiluAdd',
					component: jianglijiluAdd
				},
				{
					path: 'xuanchuanxinxi',
					component: xuanchuanxinxiList
				},
				{
					path: 'xuanchuanxinxiDetail',
					component: xuanchuanxinxiDetail
				},
				{
					path: 'xuanchuanxinxiAdd',
					component: xuanchuanxinxiAdd
				},
				{
					path: 'kabao',
					component: kabaoList
				},
				{
					path: 'kabaoDetail',
					component: kabaoDetail
				},
				{
					path: 'kabaoAdd',
					component: kabaoAdd
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'friendlink',
					component: friendlinkList
				},
				{
					path: 'friendlinkDetail',
					component: friendlinkDetail
				},
				{
					path: 'friendlinkAdd',
					component: friendlinkAdd
				},
				{
					path: 'menu',
					component: menuList
				},
				{
					path: 'menuDetail',
					component: menuDetail
				},
				{
					path: 'menuAdd',
					component: menuAdd
				},
				{
					path: 'discussdaikuanfuwu',
					component: discussdaikuanfuwuList
				},
				{
					path: 'discussdaikuanfuwuDetail',
					component: discussdaikuanfuwuDetail
				},
				{
					path: 'discussdaikuanfuwuAdd',
					component: discussdaikuanfuwuAdd
				},
				{
					path: 'discussxuanchuanxinxi',
					component: discussxuanchuanxinxiList
				},
				{
					path: 'discussxuanchuanxinxiDetail',
					component: discussxuanchuanxinxiDetail
				},
				{
					path: 'discussxuanchuanxinxiAdd',
					component: discussxuanchuanxinxiAdd
				},
				{
					path: 'discussnews',
					component: discussnewsList
				},
				{
					path: 'discussnewsDetail',
					component: discussnewsDetail
				},
				{
					path: 'discussnewsAdd',
					component: discussnewsAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
