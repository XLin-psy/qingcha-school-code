package com.example.clubmanage.service.impl;

import com.example.clubmanage.dao.ClubDao;
import com.example.clubmanage.entity.Club;
import com.example.clubmanage.service.ClubService;
import com.example.clubmanage.util.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class ClubServiceImpl implements ClubService {
    private static final Logger logger = LoggerFactory.getLogger(ClubServiceImpl.class);

    @Autowired
    private ClubDao clubDao;

    @Override
    public List<Club> findAllClubs() {
        return clubDao.selectAllClubs();
    }

    @Override
    public List<Map<String, Object>> getClubCountByStyle() {
        return clubDao.countClubsByStyle();
    }

    @Override
    public List<Club> findClubsByPage(int pageNum, int pageSize, String search) {
        int offset = (pageNum - 1) * pageSize;
        return clubDao.selectClubsByPage(offset, pageSize, search);
    }

    @Override
    public int getTotalCount(String search) {
        return clubDao.selectTotalCount(search);
    }

    @Override
    public Club findClubById(Integer id) {
        return clubDao.selectClubById(id);
    }

    @Override
    public int addClub(Club club) {
        return clubDao.insertClub(club);
    }

    @Override
    public int updateClub(Club club) {
        if (club == null) {
            logger.error("更新社团时传入的 Club 对象为空");
            return 0;
        }
        if (club.getId() == null) {
            logger.error("更新社团时传入的 Club 对象 ID 为空");
            return 0;
        }
        logger.info("开始更新社团信息，社团 ID: {}, 名称: {}, 风格: {}, 描述: {}, 成员数量: {}, 文件路径: {}",
                club.getId(), club.getName(), club.getStyle(), club.getDescription(), club.getMemberCount(), club.getLogoPath());
        int result = clubDao.updateClub(club); // 正确接收 int 类型的返回值
        logger.info("社团信息更新完成，更新结果: {}", result > 0? "成功" : "失败");
        return result;
    }

    @Override
    public int deleteClub(Integer id) {
        return clubDao.deleteClub(id);
    }

    @Override
    public int batchDeleteClubs(List<Integer> ids) {
        return clubDao.batchDeleteClubs(ids);
    }

    @Override
    public List<Club> searchClubs(String keyword) {
        return clubDao.searchClubs(keyword);
    }
}