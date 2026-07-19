package com.j.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.j.pojo.Bed;
import org.springframework.stereotype.Repository;

/**
 * @ClassName:BedMapper
 * @Author:J
 * @Description:
 * @DateTime:2023/10/19 16:09
 **/
@Repository
public interface BedMapper extends BaseMapper<Bed> {
    int bedPeople(String bStart);


}
