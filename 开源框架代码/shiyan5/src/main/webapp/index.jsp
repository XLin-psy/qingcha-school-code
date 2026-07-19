<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Menu and User List</title>
    <link rel="stylesheet" href="/webjars/zTree_v3/css/zTreeStyle/zTreeStyle.css" type="text/css">
    <script src="/webjars/jquery/3.6.0/jquery.min.js"></script>
    <script src="/webjars/zTree_v3/js/jquery.ztree.core.min.js"></script>
    <script type="text/javascript">
        $(document).ready(function() {
            // 加载菜单
            $.getJSON("/menus", function(data) {
                var zTreeObj = $.fn.zTree.init($("#menuTree"), {
                    data: {
                        simpleData: {
                            enable: true,
                            idKey: "id",
                            pIdKey: "parentId",
                            rootPId: null
                        }
                    }
                }, data);
            });

            // 加载用户列表
            function loadUsers(keyword, pageNum, pageSize) {
                $.getJSON("/users", {
                    keyword: keyword,
                    pageNum: pageNum,
                    pageSize: pageSize
                }, function(data) {
                    var users = data.list;
                    var html = "";
                    for (var i = 0; i < users.length; i++) {
                        html += "<tr>";
                        html += "<td>" + users[i].id + "</td>";
                        html += "<td>" + users[i].username + "</td>";
                        html += "<td>" + users[i].email + "</td>";
                        html += "</tr>";
                    }
                    $("#userTable tbody").html(html);

                    // 分页信息
                    var pagination = "";
                    pagination += "当前页: " + data.pageNum + " / 总页数: " + data.pages;
                    pagination += "  总记录数: " + data.total;
                    $("#pagination").html(pagination);
                });
            }

            // 初始加载用户列表
            loadUsers("", 1, 10);

            // 搜索按钮点击事件
            $("#searchBtn").click(function() {
                var keyword = $("#keyword").val();
                loadUsers(keyword, 1, 10);
            });
        });
    </script>
</head>
<body>
<h1>菜单列表</h1>
<ul id="menuTree" class="ztree"></ul>

<h1>用户列表</h1>
<input type="text" id="keyword" placeholder="输入关键词">
<button id="searchBtn">搜索</button>
<table id="userTable" border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>用户名</th>
        <th>邮箱</th>
    </tr>
    </thead>
    <tbody></tbody>
</table>
<div id="pagination"></div>
</body>
</html>