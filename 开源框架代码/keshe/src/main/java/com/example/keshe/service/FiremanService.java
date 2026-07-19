package com.example.keshe.service;

import com.example.keshe.entity.Fireman;

import java.util.List;

public interface FiremanService {
    List<Fireman> findAllFiremen();
    List<Fireman> findFiremenByPage(int pageNum, int pageSize, String search);
    int getTotalCount(String search);
    Fireman findFiremanById(Integer id);
    int addFireman(Fireman fireman);
    int updateFireman(Fireman fireman);
    int deleteFireman(Integer id);
    int batchDeleteFiremen(List<Integer> ids);
    List<Fireman> searchFiremen(String keyword);
}