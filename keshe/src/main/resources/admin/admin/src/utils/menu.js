const menu = {
  list() {
      return [
        {
          "type": "0",
          "typename": "管理员",
          "backMenu": [
            {
              "menu": "用户管理",
              "iconClass":"el-icon-user",
              "child": [
                {
                  "menu": "用户添加",
                  "routerName": "usersadd",
                  "iconClass":"el-icon-circle-plus",
                },
                {
                  "menu": "用户列表",
                  "routerName": "usersmana",
                  "iconClass":"el-icon-menu",
                },
                {
                  "menu": "修改密码",
                  "routerName": "UpdatePassword",
                  "iconClass":"el-icon-edit-outline",
                },
                {
                  "menu": "修改资料",
                  "routerName": "center",
                  "iconClass":"el-icon-s-check",
                }
              ]
            },
            {
              "menu": "轮播图管理",
              "iconClass":"el-icon-s-flag",
              "child": [
                {
                  "menu": "轮播图添加",
                  "routerName": "lunboadd"
                },
                {
                  "menu": "轮播图列表",
                  "routerName": "lunbomana"
                }
              ]
            },
            {
              "menu": "公告管理",
              "iconClass":"el-icon-s-platform",
              "child": [
                {
                  "menu": "公告添加",
                  "routerName": "gonggaoadd"
                },
                {
                  "menu": "公告列表",
                  "routerName": "gonggaomana"
                },
        
              ]
            },
            {
              "menu": "成长记录管理",
              "iconClass":"el-icon-setting",
              "child": [
      
                {
                  "menu": "成长记录列表",
                  "routerName": "chengzhangmana"
                },
              ]
            },
            {
              "menu": "成长计划管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "成长计划添加",
                  "routerName": "gexingaddsl"
                },
                {
                  "menu": "成长计划列表",
                  "routerName": "gexingmana"
                },
              ]
            },
            {
              "menu": "招聘家教管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "招聘家教添加",
                  "routerName": "jiajiaoadd"
                },
                {
                  "menu": "招聘家教列表",
                  "routerName": "jiajiaomana"
                },
              ]
            },
            
   
            
            {
              "menu": "早教课程管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "类别添加",
                  "routerName": "leibieadd"
                },
                {
                  "menu": "类别列表",
                  "routerName": "leibiemana"
                },
                {
                  "menu": "早教课程添加",
                  "routerName": "shipinadd"
                },
                {
                  "menu": "早教课程列表",
                  "routerName": "shipinmana"
                },
                {
                  "menu": "评论列表",
                  "routerName": "pinglunmana"
                },
                {
                  "menu": "收藏列表",
                  "routerName": "shoucangmana"
                },
              ]
            },
    
            {
              "menu": "婴儿信息管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "婴儿信息添加",
                  "routerName": "yingeradd"
                },
                {
                  "menu": "婴儿信息列表",
                  "routerName": "yingermana"
                },
              ]
            },
            {
              "menu": "走失记录管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "走失记录添加",
                  "routerName": "zoushiadd"
                },
                {
                  "menu": "走失记录列表",
                  "routerName": "zoushimana"
                },
              ]
            },

            {
              "menu": "系统管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "友情链接添加",
                  "routerName": "lianjieadd"
                },
                {
                  "menu": "友情链接列表",
                  "routerName": "lianjiemana"
                },
                {
                  "menu": "介绍添加",
                  "routerName": "dxadd"
                },
                {
                  "menu": "介绍列表",
                  "routerName": "dxmana"
                },
                {
                  "menu": "留言列表",
                  "routerName": "liuyanmana"
                }
              ]
            }
          ]
        },
        {
          "type": "2",
          "typename": "用户",
          "backMenu": [
            {
              "menu": "用户管理",
              "iconClass":"el-icon-user",
              "child": [
      
                {
                  "menu": "修改密码",
                  "routerName": "UpdatePassword",
                  "iconClass":"el-icon-edit-outline",
                },
                {
                  "menu": "修改资料",
                  "routerName": "center",
                  "iconClass":"el-icon-s-check",
                }
              ]
            },
            
            {
              "menu": "成长记录管理",
              "iconClass":"el-icon-setting",
              "child": [
      
                {
                  "menu": "成长记录列表",
                  "routerName": "chengzhangmanamy"
                },
              ]
            },
            {
              "menu": "成长计划管理",
              "iconClass":"el-icon-setting",
              "child": [
       
                {
                  "menu": "成长计划列表",
                  "routerName": "gexingchakanmy"
                },
              ]
            },
            {
              "menu": "招聘家教管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "招聘家教添加",
                  "routerName": "jiajiaoadd"
                },
                {
                  "menu": "招聘家教列表",
                  "routerName": "jiajiaomanamy"
                },
              ]
            },
            
   
            
            {
              "menu": "早教课程管理",
              "iconClass":"el-icon-setting",
              "child": [
   
                {
                  "menu": "评论列表",
                  "routerName": "pinglunmanamy"
                },
                {
                  "menu": "收藏列表",
                  "routerName": "shoucangmanamy"
                },
              ]
            },
    
            {
              "menu": "婴儿信息管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "婴儿信息添加",
                  "routerName": "yingeradd"
                },
                {
                  "menu": "婴儿信息列表",
                  "routerName": "yingermanamy"
                },
              ]
            },
            {
              "menu": "走失记录管理",
              "iconClass":"el-icon-setting",
              "child": [
                {
                  "menu": "走失记录添加",
                  "routerName": "zoushiadd"
                },
                {
                  "menu": "走失记录列表",
                  "routerName": "zoushimanamy"
                },
              ]
            },

            {
              "menu": "系统管理",
              "iconClass":"el-icon-setting",
              "child": [
        
                {
                  "menu": "留言列表",
                  "routerName": "liuyanchakanmy"
                }
              ]
            }
          ]
        },
 
        ]
  }
}
export default menu;
