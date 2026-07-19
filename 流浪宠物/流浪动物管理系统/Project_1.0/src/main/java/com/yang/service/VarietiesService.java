package com.yang.service;

import com.yang.bean.Varieties;
import com.yang.mapper.VarietiesMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/9-21:19
 */
@Service
public class VarietiesService {

    @Autowired
    private VarietiesMapper varietiesMapper;

    public Map<Integer, Varieties> getAllVarieties()
    {
        Map<Integer, Varieties> allVarieties = varietiesMapper.getAllVarieties();
        return allVarieties;
    }

    public Varieties getVarietiesById(Integer id)
    {
        Varieties varietiesById = varietiesMapper.getVarietiesById(id);
        return varietiesById;
    }
}
