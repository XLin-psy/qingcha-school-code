package com.dao;

import com.entity.Gexing;
import com.entity.GexingExample;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * @ClassName GexingMapper
 * @Description 成长计划模块数据持久层
 */
public interface GexingMapper {

    //根据条件获取成长计划表gexing的数据数量
    int countByExample(GexingExample example);

    //根据条件删除成长计划表gexing的数据
    int deleteByExample(GexingExample example);

    //根据主键ID列删除成长计划表gexing的数据
    int deleteByPrimaryKey(Integer id);

    //插入成长计划表gexing的实体数据（包含null值）
    int insert(Gexing record);

    //插入成长计划表gexing的实体数据（不包含null值）
    int insertSelective(Gexing record);

    //根据条件获取成长计划表gexing的数据列表
    List<Gexing> selectByExample(GexingExample example);

    //根据主键ID列获取成长计划表gexing的数据实体
    Gexing selectByPrimaryKey(Integer id);

    //根据条件更新成长计划表gexing的实体数据（不包含null值）
    int updateByExampleSelective(@Param("record") Gexing record, @Param("example") GexingExample example);

    //根据条件更新成长计划表gexing的实体数据（包含null值）
    int updateByExample(@Param("record") Gexing record, @Param("example") GexingExample example);

    //根据主键ID列更新成长计划表gexing的实体数据（不包含null值）
    int updateByPrimaryKeySelective(Gexing record);

    //根据主键ID列更新成长计划表gexing的实体数据（包含null值）
    int updateByPrimaryKey(Gexing record);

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
