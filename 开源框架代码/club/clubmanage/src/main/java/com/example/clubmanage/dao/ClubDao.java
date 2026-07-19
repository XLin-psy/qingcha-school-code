package com.example.clubmanage.dao;

import com.example.clubmanage.entity.Club;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface ClubDao {
    // 查询所有社团
    List<Club> selectAllClubs();

    // 按风格统计社团数量
    List<Map<String, Object>> countClubsByStyle();

    // 分页查询
    List<Club> selectClubsByPage(@Param("offset") int offset, @Param("pageSize") int pageSize,
                                 @Param("search") String search);

    // 获取总数(用于分页)
    int selectTotalCount(@Param("search") String search);

    // 根据ID查询社团
    Club selectClubById(Integer id);

    // 新增社团
    int insertClub(Club club);

    // 更新社团
    int updateClub(Club club);

    // 删除社团
    int deleteClub(Integer id);

    // 批量删除
    int batchDeleteClubs(@Param("ids") List<Integer> ids);

    // 模糊查询
    List<Club> searchClubs(@Param("keyword") String keyword);
}