package com.dao;

import com.entity.Shipin;
import com.entity.ShipinExample;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * @ClassName ShipinMapper
 * @Description 早教课程模块数据持久层
 */
public interface ShipinMapper {

    //根据条件获取早教课程表shipin的数据数量
    int countByExample(ShipinExample example);

    //根据条件删除早教课程表shipin的数据
    int deleteByExample(ShipinExample example);

    //根据主键ID列删除早教课程表shipin的数据
    int deleteByPrimaryKey(Integer id);

    //插入早教课程表shipin的实体数据（包含null值）
    int insert(Shipin record);

    //插入早教课程表shipin的实体数据（不包含null值）
    int insertSelective(Shipin record);

    //根据条件获取早教课程表shipin的数据列表
    List<Shipin> selectByExample(ShipinExample example);

    //根据主键ID列获取早教课程表shipin的数据实体
    Shipin selectByPrimaryKey(Integer id);

    //根据条件更新早教课程表shipin的实体数据（不包含null值）
    int updateByExampleSelective(@Param("record") Shipin record, @Param("example") ShipinExample example);

    //根据条件更新早教课程表shipin的实体数据（包含null值）
    int updateByExample(@Param("record") Shipin record, @Param("example") ShipinExample example);

    //根据主键ID列更新早教课程表shipin的实体数据（不包含null值）
    int updateByPrimaryKeySelective(Shipin record);

    //根据主键ID列更新早教课程表shipin的实体数据（包含null值）
    int updateByPrimaryKey(Shipin record);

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
