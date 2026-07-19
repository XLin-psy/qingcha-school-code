package com.yang.mapper;

import com.yang.bean.Notice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.io.FileInputStream;
import java.util.Date;
import java.util.List;

/**
 * 作者：星河滚烫
 * 时间：2021/1/14-15:54
 */
@Mapper
public interface NoticeMapper {

    public int insertNewNotice(@Param("noticeId") Integer noticeId,
                               @Param("animalName")String animalName,
                               @Param("userId")Integer userId,
                               @Param("lostDate")Date lostDate,
                               @Param("varietiesId")Integer varietiesId,
                               @Param("fis")FileInputStream fis,
                               @Param("sex")Integer sex,
                               @Param("describe")String describe,
                               @Param("lostPlace") String lostPlace,
                               @Param("releaseDate") Date releaseDate);
    public int findMaxNoticeId();

    public int getNumOfNoticeId();


    public List<Notice> getAllNotice(@Param("startNo") Integer startNo,
                                     @Param("pageSize") Integer pageSize);

    public List<Notice> getNoticeByUserId(Integer userId);

    public int deleteInfo(@Param("userId") Integer userId,
                          @Param("infoId") Integer infoId,
                          @Param("RetrieveDate") Date RetrieveDate);

}
