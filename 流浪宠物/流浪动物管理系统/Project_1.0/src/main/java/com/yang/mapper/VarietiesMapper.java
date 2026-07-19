package com.yang.mapper;

import com.yang.bean.Varieties;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/9-21:15
 */
@Mapper
public interface VarietiesMapper {

    @MapKey(value = "VarietiesID")
    public HashMap<Integer, Varieties> getAllVarieties();

    public Varieties getVarietiesById(@Param("id") Integer id);
}
