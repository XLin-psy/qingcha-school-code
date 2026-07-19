package com.yang.util;

import java.util.ArrayList;

/**
 * 作者：星河滚烫
 * 时间：2021/1/8-20:22
 */
public class PaginationTool {

    /**
     * @Description 分页查询的工具类
     * @param currentPage 当前页面号
     * @param sum 要分页的记录的总数
     * @param pageSupport 分页支持类
     * @param pageSize 页面大小，即：一页要显示几条记录
     * @return 页面号的数组
     */
    public static ArrayList<Integer> paginationTool(Integer currentPage,Integer sum,PageSupport pageSupport,Integer pageSize)
    {
        //设置当前页面
        pageSupport.setCurrentPageNo(currentPage);

        pageSupport.setPageSize(pageSize);

        //设置页面容量
        //根据传来的参数sum，通过计算设置分页后的总页数
        pageSupport.setTotalCount(sum);

        //返回总页面数
        int totalPageCount = pageSupport.getTotalPageCount();
        System.out.println("页面总数"+totalPageCount);

        //页面数的List
        ArrayList<Integer> pageCountList = new ArrayList<>();
        int i=0;
        while (totalPageCount!=0)
        {
            pageCountList.add(i);
            i++;
            totalPageCount--;
        }
        return pageCountList;
    }

}
