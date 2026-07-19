package com.j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.j.pojo.Orders;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface OrderMapper extends BaseMapper<Orders> {

    int orderPeople(String oStart);

    int orderPeopleByDid(@Param("o_start") String oStart, @Param("d_id") int dId);

    List<String> orderGender();

    Orders findOrderByOid(int oId);

    Integer updateOrderByAdd(Orders order);

    List<String> orderSection(@Param("startTime") String startTime, @Param("endTime") String endTime);

    List<Orders> findOrderByNull(@Param("dId") int dId, @Param("oStart") String oStart);

    List<Orders> findOrderByPid(int pId);
}
