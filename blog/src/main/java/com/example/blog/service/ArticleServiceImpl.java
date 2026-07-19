package com.example.blog.service;

import com.example.blog.dao.ArticleMapper;
import com.example.blog.dao.StatisticMapper;
import com.example.blog.model.entity.Article;
import com.example.blog.model.entity.Statistic;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
;

import java.util.List;

@Service
public class ArticleServiceImpl implements IArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private StatisticMapper statisticMapper;

    @Override
    @Transactional(readOnly = true)
    public PageInfo<Article> selectArticleWithPage(Integer page, Integer count) {
        // 计算分页的起始位置
        int start = (page - 1) * count;
        // 查询分页数据
        List<Article> articles = articleMapper.selectArticleWithPage(start, count);
        // 查询总记录数
        int total = articleMapper.countArticle();
        // 创建PageInfo对象
        PageInfo<Article> pageInfo = new PageInfo<>(articles);
        pageInfo.setPageNum(page);
        pageInfo.setPageSize(count);
        pageInfo.setTotal(total);
        return pageInfo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Article> getHeatArticles() {
        // 查询热度前10的文章统计信息
        List<Statistic> statistics = statisticMapper.getStatistic();
        // 根据统计信息获取文章ID
        List<Article> heatArticles = articleMapper.selectArticlesByIds(statistics.stream()
                .map(Statistic::getArticleId)
                .limit(10)
                .toArray(Integer[]::new));
        return heatArticles;
    }
}