package com.dao;

import com.entity.Chengzhang;
import com.entity.ChengzhangExample;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ChengzhangMapper
 * @Description 成长记录模块数据持久层
 */
public interface ChengzhangMapper {

    //根据条件获取成长记录表chengzhang的数据数量
    int countByExample(ChengzhangExample example);

    //根据条件删除成长记录表chengzhang的数据
    int deleteByExample(ChengzhangExample example);

    //根据主键ID列删除成长记录表chengzhang的数据
    int deleteByPrimaryKey(Integer id);

    //插入成长记录表chengzhang的实体数据（包含null值）
    int insert(Chengzhang record);

    //插入成长记录表chengzhang的实体数据（不包含null值）
    int insertSelective(Chengzhang record);

    //根据条件获取成长记录表chengzhang的数据列表
    List<Chengzhang> selectByExample(ChengzhangExample example);

    //根据主键ID列获取成长记录表chengzhang的数据实体
    Chengzhang selectByPrimaryKey(Integer id);

    //根据条件更新成长记录表chengzhang的实体数据（不包含null值）
    int updateByExampleSelective(@Param("record") Chengzhang record, @Param("example") ChengzhangExample example);

    //根据条件更新成长记录表chengzhang的实体数据（包含null值）
    int updateByExample(@Param("record") Chengzhang record, @Param("example") ChengzhangExample example);

    //根据主键ID列更新成长记录表chengzhang的实体数据（不包含null值）
    int updateByPrimaryKeySelective(Chengzhang record);

    //根据主键ID列更新成长记录表chengzhang的实体数据（包含null值）
    int updateByPrimaryKey(Chengzhang record);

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
