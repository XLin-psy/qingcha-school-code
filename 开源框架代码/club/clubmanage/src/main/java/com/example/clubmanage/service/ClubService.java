package com.example.clubmanage.service;

import com.example.clubmanage.entity.Club;
import java.util.List;
import java.util.Map;

public interface ClubService {
    List<Club> findAllClubs();
    List<Map<String, Object>> getClubCountByStyle();
    List<Club> findClubsByPage(int pageNum, int pageSize, String search);
    int getTotalCount(String search);
    Club findClubById(Integer id);
    int addClub(Club club);
    int updateClub(Club club);
    int deleteClub(Integer id);
    int batchDeleteClubs(List<Integer> ids);
    List<Club> searchClubs(String keyword);
}