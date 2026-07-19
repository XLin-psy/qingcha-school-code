import Vue from 'vue'
import VueRouter from 'vue-router'
import VueResource from 'vue-resource'
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import router from './router/router'
import BaiduMap from 'vue-baidu-map'
import VueQuillEditor from 'vue-quill-editor'
import 'quill/dist/quill.core.css'
import 'quill/dist/quill.snow.css'
import 'quill/dist/quill.bubble.css'
import '@/assets/css/iconfont.css'
import config from './config/config'
import validate from './common/validate'
import { isAuth,getCurDateTime,getCurDate } from './common/system'
import App from './App.vue'
import Breadcrumb from '@/components/Breadcrumb'
import FileUpload from '@/components/FileUpload'
import Editor from "@/components/Editor";
// import aplayer from 'vue-aplayer';
import store from './store'

import SystemMenu from '@/components/SystemMenu'
import FileUploadNew from '@/components/FileUploadNew'
import '@/assets/css/dy.css'

Vue.config.productionTip = false;

Vue.prototype.$config = config;
Vue.prototype.$validate = validate;
Vue.prototype.isAuth = isAuth;
Vue.prototype.getCurDateTime = getCurDateTime;
Vue.prototype.getCurDate = getCurDate;

Vue.use(VueRouter);
Vue.use(VueResource);
Vue.use(ElementUI);
Vue.use(BaiduMap, {});
Vue.use(VueQuillEditor);

Vue.component('Breadcrumb', Breadcrumb);
Vue.component('file-upload', FileUpload);
Vue.component('editor', Editor);
Vue.component('system-menu', SystemMenu);
Vue.component('file-upload-new', FileUploadNew);
// Vue.component('aplayer', aplayer);

Vue.http.options.root = config.baseUrl;
Vue.http.options.withCredentials = true;
Vue.http.headers.common['Token'] = localStorage.getItem('Token') ? localStorage.getItem('Token').replace('"', '').replace('"', '') : "";
Vue.http.interceptors.push(function(request, next) {
　next((response) => {
    console.log("main.js-拦截器-response=",response,"结尾");
    //http接口调用时候先进入拦截器，接口不存在时候不跳转登录页面
    if (response.status == 404) {
      return response;
    }
    //session接口验证token失败跳转登录
    if (response.status != 404 && (response.data.code == 401 || response.data.code == 403)) {
      this.$router.replace('/login').catch(err => {});
      //return response;
    } else {
      return response;
    }
  });
});

router.afterEach((to, from) => {
  if (from.path == '/login') {
    Vue.http.headers.common['Token'] = localStorage.getItem('Token');
  }
})

new Vue({
  render: h => h(App),
  router,
  store,
}).$mount('#app')
