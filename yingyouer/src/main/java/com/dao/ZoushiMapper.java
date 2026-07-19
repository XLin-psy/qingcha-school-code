package com.dao;

import com.entity.Zoushi;
import com.entity.ZoushiExample;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ZoushiMapper
 * @Description 走失记录模块数据持久层
 */
public interface ZoushiMapper {

    //根据条件获取走失记录表zoushi的数据数量
    int countByExample(ZoushiExample example);

    //根据条件删除走失记录表zoushi的数据
    int deleteByExample(ZoushiExample example);

    //根据主键ID列删除走失记录表zoushi的数据
    int deleteByPrimaryKey(Integer id);

    //插入走失记录表zoushi的实体数据（包含null值）
    int insert(Zoushi record);

    //插入走失记录表zoushi的实体数据（不包含null值）
    int insertSelective(Zoushi record);

    //根据条件获取走失记录表zoushi的数据列表
    List<Zoushi> selectByExample(ZoushiExample example);

    //根据主键ID列获取走失记录表zoushi的数据实体
    Zoushi selectByPrimaryKey(Integer id);

    //根据条件更新走失记录表zoushi的实体数据（不包含null值）
    int updateByExampleSelective(@Param("record") Zoushi record, @Param("example") ZoushiExample example);

    //根据条件更新走失记录表zoushi的实体数据（包含null值）
    int updateByExample(@Param("record") Zoushi record, @Param("example") ZoushiExample example);

    //根据主键ID列更新走失记录表zoushi的实体数据（不包含null值）
    int updateByPrimaryKeySelective(Zoushi record);

    //根据主键ID列更新走失记录表zoushi的实体数据（包含null值）
    int updateByPrimaryKey(Zoushi record);

    //根据条件统计数量count
    Integer selectCount(Map<String, Object> params);

    //根据条件求和sum
    Integer selectSum(Map<String, Object> params);

    //按字段分组统计数量count
    List<Map<String, Object>> selectCountGroup(Map<String, Object> params);

    //按字段分组求和sum
    List<Map<String, Object>> selectSumGroup(Map<String, Object> params);

    //按日期或时间统计数量count
    List<Map<String, Object>> selectCountGroupByDate(Map<String, Object> params);

    //按日期或时间求和sum
    List<Map<String, Object>> selectSumGroupByDate(Map<String, Object> params);

    //关联父表按父表列统计数量count
    List<Map<String, Object>> selectCountGroupByFatherId(Map<String, Object> params);

    //关联父表按父表列求和sum
    List<Map<String, Object>> selectSumGroupByFatherId(Map<String, Object> params);
}
