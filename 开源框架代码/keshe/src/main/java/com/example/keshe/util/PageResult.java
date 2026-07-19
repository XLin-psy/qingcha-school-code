package com.example.keshe.util;

import java.util.List;

/**
 * 1. 通用分页结果封装类（核心功能）
 * 作用：统一封装分页查询结果，提供标准化数据格式
 * 特性：
 * - 泛型支持（任意数据类型）
 * - 不可变性（通过构造函数初始化，无setter方法）
 * - 清晰的分页元信息（总记录数、当前页、每页大小）
 * 场景：
 * - 前端表格分页（如Element-UI的Pagination组件）
 * - 接口文档标准化（Swagger展示统一响应结构）
 */
public class PageResult<T> {
    /**
     * 2. 当前页数据列表（必填）
     * 约定：
     * - 空列表时返回empty list（非null）
     * - 包含当前页所有可见记录（与pageSize一致）
     */
    private final List<T> records;

    /**
     * 3. 总记录数（必填）
     * 作用：
     * - 计算总页数（total / pageSize 向上取整）
     * - 前端分页组件显示总数据量
     * 类型：long 支持千万级数据（避免int溢出）
     */
    private final long total;

    /**
     * 4. 当前页码（1-based）
     * 约定：
     * - 从1开始（符合前端分页组件习惯）
     * - 与数据库offset的关系：offset = (pageNum - 1) * pageSize
     */
    private final int pageNum;

    /**
     * 5. 每页记录数（前端请求参数）
     * 约束：
     * - 建议设置最大值（如100）防止内存溢出
     * - 与数据库limit参数一致
     */
    private final int pageSize;


    /**
     * 6. 全参构造函数（唯一初始化方式）
     * 参数校验：
     * - records 允许empty list，但禁止null（避免NPE）
     * - total >= 0（合法的记录数）
     * - pageNum >= 1（页码从1开始）
     * - pageSize > 0（每页至少1条）
     * 最佳实践：在调用处添加参数校验（如Service层）
     */
    public PageResult(List<T> records, long total, int pageNum, int pageSize) {
        if (records == null) {
            throw new IllegalArgumentException("records cannot be null");
        }
        if (total < 0) {
            throw new IllegalArgumentException("total cannot be negative");
        }
        if (pageNum < 1) {
            throw new IllegalArgumentException("pageNum must be >= 1");
        }
        if (pageSize <= 0) {
            throw new IllegalArgumentException("pageSize must be > 0");
        }
        this.records = records;
        this.total = total;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }

    /**
     * 7. 获取当前页数据（不可修改）
     * 设计决策：
     * - 返回原始List（非拷贝），但通过final修饰防止引用被修改
     * - 前端如需修改，应创建新列表（保证不可变性）
     */
    public List<T> getRecords() {
        return records;
    }

    /**
     * 8. 获取总记录数
     * 典型用途：
     * 前端计算总页数：Math.ceil(total / pageSize)
     */
    public long getTotal() {
        return total;
    }

    /**
     * 9. 获取当前页码
     * 约定：
     * 与前端请求的pageNum一致（用于分页组件回显）
     */
    public int getPageNum() {
        return pageNum;
    }

    /**
     * 10. 获取每页大小
     * 用途：
     * 前端保存用户选择的每页显示数量
     */
    public int getPageSize() {
        return pageSize;
    }



}