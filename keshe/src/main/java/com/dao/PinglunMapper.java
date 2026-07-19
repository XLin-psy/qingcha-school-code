package com.dao;

import com.entity.Pinglun;
import com.entity.PinglunExample;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * @ClassName PinglunMapper
 * @Description 评论模块数据持久层
 */
public interface PinglunMapper {

    //根据条件获取评论表pinglun的数据数量
    int countByExample(PinglunExample example);

    //根据条件删除评论表pinglun的数据
    int deleteByExample(PinglunExample example);

    //根据主键ID列删除评论表pinglun的数据
    int deleteByPrimaryKey(Integer id);

    //插入评论表pinglun的实体数据（包含null值）
    int insert(Pinglun record);

    //插入评论表pinglun的实体数据（不包含null值）
    int insertSelective(Pinglun record);

    //根据条件获取评论表pinglun的数据列表
    List<Pinglun> selectByExample(PinglunExample example);

    //根据主键ID列获取评论表pinglun的数据实体
    Pinglun selectByPrimaryKey(Integer id);

    //根据条件更新评论表pinglun的实体数据（不包含null值）
    int updateByExampleSelective(@Param("record") Pinglun record, @Param("example") PinglunExample example);

    //根据条件更新评论表pinglun的实体数据（包含null值）
    int updateByExample(@Param("record") Pinglun record, @Param("example") PinglunExample example);

    //根据主键ID列更新评论表pinglun的实体数据（不包含null值）
    int updateByPrimaryKeySelective(Pinglun record);

    //根据主键ID列更新评论表pinglun的实体数据（包含null值）
    int updateByPrimaryKey(Pinglun record);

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
