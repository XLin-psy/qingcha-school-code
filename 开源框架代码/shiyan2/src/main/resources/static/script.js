$(document).ready(function () {
    // 加载商品列表
    loadProducts();

    // 添加商品表单提交事件
    $('#addProductForm').submit(function (e) {
        e.preventDefault();
        var name = $('#addName').val();
        var price = $('#addPrice').val();

        $.ajax({
            type: 'POST',
            url: '/products',
            contentType: 'application/json',
            data: JSON.stringify({ name: name, price: price }),
            success: function () {
                loadProducts();
                $('#addName').val('');
                $('#addPrice').val('');
            },
            error: function (error) {
                console.log('添加商品失败:', error);
            }
        });
    });

    // 修改商品表单提交事件
    $('#updateProductForm').submit(function (e) {
        e.preventDefault();
        var id = $('#updateId').val();
        var name = $('#updateName').val();
        var price = $('#updatePrice').val();

        $.ajax({
            type: 'PUT',
            url: '/products',
            contentType: 'application/json',
            data: JSON.stringify({ id: id, name: name, price: price }),
            success: function () {
                loadProducts();
                $('#updateId').val('');
                $('#updateName').val('');
                $('#updatePrice').val('');
            },
            error: function (error) {
                console.log('修改商品失败:', error);
            }
        });
    });

    // 商品删除按钮点击事件
    $(document).on('click', '.deleteButton', function () {
        var id = $(this).data('id');
        $.ajax({
            type: 'DELETE',
            url: '/products/' + id,
            success: function () {
                loadProducts();
            },
            error: function (error) {
                console.log('删除商品失败:', error);
            }
        });
    });

    // 商品编辑按钮点击事件
    $(document).on('click', '.editButton', function () {
        var id = $(this).data('id');
        var name = $(this).closest('tr').find('td:eq(1)').text();
        var price = $(this).closest('tr').find('td:eq(2)').text();

        $('#updateId').val(id);
        $('#updateName').val(name);
        $('#updatePrice').val(price);
    });

    // 搜索按钮点击事件
    $('#searchButton').click(function () {
        var searchKeyword = $('#searchInput').val();
        searchProducts(searchKeyword);
    });

    function loadProducts() {
        $.ajax({
            type: 'GET',
            url: '/products',
            success: function (products) {
                var tableBody = $('#productTable tbody');
                tableBody.empty();
                products.forEach(function (product) {
                    var row = $('<tr>');
                    row.append($('<td>').text(product.id));
                    row.append($('<td>').text(product.name));
                    row.append($('<td>').text(product.price));
                    var actions = $('<td>');
                    var editButton = $('<button class="editButton">编辑</button>').data('id', product.id);
                    var deleteButton = $('<button class="deleteButton">删除</button>').data('id', product.id);
                    actions.append(editButton).append(' ').append(deleteButton);
                    row.append(actions);
                    tableBody.append(row);
                });
            },
            error: function (error) {
                console.log('加载商品列表失败:', error);
            }
        });
    }

    function searchProducts(keyword) {
        $.ajax({
            type: 'GET',
            url: '/products/search?keyword=' + keyword,
            success: function (products) {
                var tableBody = $('#productTable tbody');
                tableBody.empty();
                products.forEach(function (product) {
                    var row = $('<tr>');
                    row.append($('<td>').text(product.id));
                    row.append($('<td>').text(product.name));
                    row.append($('<td>').text(product.price));
                    var actions = $('<td>');
                    var editButton = $('<button class="editButton">编辑</button>').data('id', product.id);
                    var deleteButton = $('<button class="deleteButton">删除</button>').data('id', product.id);
                    actions.append(editButton).append(' ').append(deleteButton);
                    row.append(actions);
                    tableBody.append(row);
                });
            },
            error: function (error) {
                console.log('搜索商品失败:', error);
            }
        });
    }
});