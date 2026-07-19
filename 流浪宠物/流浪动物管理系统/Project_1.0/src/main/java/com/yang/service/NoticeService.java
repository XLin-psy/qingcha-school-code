package com.yang.service;

import com.yang.bean.Notice;
import com.yang.mapper.NoticeMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.util.Date;
import java.util.List;

/**
 * 作者：星河滚烫
 * 时间：2021/1/14-16:08
 */
@Service
public class NoticeService {


    @Autowired
    private NoticeMapper noticeMapper;
    public int insertNewNotice(Notice notice,FileInputStream fis)
    {
       return noticeMapper.insertNewNotice(notice.getNoticeId(),notice.getAnimalName(),notice.getUserId(),
                notice.getLostDate(),notice.getVarietiesId(),fis,notice.getSex(),notice.getDescribe(),
                notice.getLostPlace(),notice.getReleaseDate());
    }

    public Integer findMaxNoticeId()
    {
        return noticeMapper.findMaxNoticeId();
    }
    public Integer getNumOfNoticeId()
    {
        return noticeMapper.getNumOfNoticeId();
    }

    public List<Notice> getAllNotice(Integer startNo, Integer pageSize)
    {

        return noticeMapper.getAllNotice(startNo,pageSize);
    }

    public List<Notice> getNoticeByUserId(Integer userId){
        return noticeMapper.getNoticeByUserId(userId);
    }

    public int deleteInfo(Integer userId, Integer infoId,
                          Date RetrieveDate)
    {
        return noticeMapper.deleteInfo(userId,infoId,RetrieveDate);
    }
}
