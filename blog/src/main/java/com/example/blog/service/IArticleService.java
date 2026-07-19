package com.example.blog.service;

import com.example.blog.model.entity.Article;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface IArticleService {
    // 分页查询文章列表
    public PageInfo<Article> selectArticleWithPage(Integer page, Integer count);
    // 统计前10的热度文章信息
    public List<Article> getHeatArticles();
}