package com.yang.util;

/**
 * 作者：星河滚烫
 * 时间：2021/1/5-15:49
 */
public class PageSupport {

    //当前页码-来自于用户输入
    private int currentPageNo = 1;

    //总数量（表）
    private int totalCount = 0;

    //页面容量
    private int pageSize = 0;

    //总页数-totalCount/pageSize（+1）
    private int totalPageCount = 1;

    //返回当前页面
    public int getCurrentPageNo()
    {
        return currentPageNo;
    }

    //设置当前页面
    public void setCurrentPageNo(int currentPageNo)
    {
        if (currentPageNo > 0)
        {
            this.currentPageNo = currentPageNo;
        }
    }

    //返回总数
    public int getTotalCount()
    {
        return totalCount;
    }

    //设置总数，并根据计算，设置总页面
    public void setTotalCount(int totalCount)
    {
        if (totalCount >= 0)
        {
            this.totalCount = totalCount;
            //设置总页数
            this.setTotalPageCountByCalculation();
        }
    }

    //返回页面大小
    public int getPageSize()
    {
        return pageSize;
    }

    //设置页面大小
    public void setPageSize(int pageSize)
    {
        if (pageSize > 0)
        {
            this.pageSize = pageSize;
        }
    }

    //返回总页数
    public int getTotalPageCount()
    {
        return totalPageCount;
    }

    //通过计算设置总页数
    public void setTotalPageCountByCalculation()
    {
        if (this.totalCount % this.pageSize == 0)
        {
            this.totalPageCount = this.totalCount / this.pageSize;
        } else if (this.totalCount % this.pageSize > 0)
        {
            this.totalPageCount = this.totalCount / this.pageSize + 1;
        } else
        {
            this.totalPageCount = 0;
        }
    }

}