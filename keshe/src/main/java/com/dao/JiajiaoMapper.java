package com.dao;

import com.entity.Jiajiao;
import com.entity.JiajiaoExample;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * @ClassName JiajiaoMapper
 * @Description 招聘家教模块数据持久层
 */
public interface JiajiaoMapper {

    //根据条件获取招聘家教表jiajiao的数据数量
    int countByExample(JiajiaoExample example);

    //根据条件删除招聘家教表jiajiao的数据
    int deleteByExample(JiajiaoExample example);

    //根据主键ID列删除招聘家教表jiajiao的数据
    int deleteByPrimaryKey(Integer id);

    //插入招聘家教表jiajiao的实体数据（包含null值）
    int insert(Jiajiao record);

    //插入招聘家教表jiajiao的实体数据（不包含null值）
    int insertSelective(Jiajiao record);

    //根据条件获取招聘家教表jiajiao的数据列表
    List<Jiajiao> selectByExample(JiajiaoExample example);

    //根据主键ID列获取招聘家教表jiajiao的数据实体
    Jiajiao selectByPrimaryKey(Integer id);

    //根据条件更新招聘家教表jiajiao的实体数据（不包含null值）
    int updateByExampleSelective(@Param("record") Jiajiao record, @Param("example") JiajiaoExample example);

    //根据条件更新招聘家教表jiajiao的实体数据（包含null值）
    int updateByExample(@Param("record") Jiajiao record, @Param("example") JiajiaoExample example);

    //根据主键ID列更新招聘家教表jiajiao的实体数据（不包含null值）
    int updateByPrimaryKeySelective(Jiajiao record);

    //根据主键ID列更新招聘家教表jiajiao的实体数据（包含null值）
    int updateByPrimaryKey(Jiajiao record);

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
