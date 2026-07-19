package com.example.keshe.service.impl;

import com.example.keshe.dao.FiremanDao;
import com.example.keshe.entity.Fireman;
import com.example.keshe.service.FiremanService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FiremanServiceImpl implements FiremanService {
    private static final Logger logger = LoggerFactory.getLogger(FiremanServiceImpl.class);
    @Autowired
    private FiremanDao firemanDao;

    // 注入文件上传目录（从配置文件读取）
    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    @Transactional(readOnly = true)
    public List<Fireman> findAllFiremen() {
        List<Fireman> firemen = firemanDao.selectAllFiremen();
        // 处理图片路径，确保返回给前端的路径是完整的可访问路径
        processPhotoPaths(firemen);
        return firemen;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Fireman> findFiremenByPage(int pageNum, int pageSize, String search) {
        int offset = (pageNum - 1) * pageSize;
        List<Fireman> firemen = firemanDao.selectFiremenByPage(offset, pageSize, search);
        // 处理图片路径，确保返回给前端的路径是完整的可访问路径
        processPhotoPaths(firemen);
        return firemen;
    }

    @Override
    @Transactional(readOnly = true)
    public int getTotalCount(String search) {
        return firemanDao.selectTotalCount(search);
    }

    @Override
    @Transactional(readOnly = true)
    public Fireman findFiremanById(Integer id) {
        Fireman fireman = firemanDao.selectFiremanById(id);
        if (fireman != null) {
            // 处理单个消防员的图片路径
            processPhotoPath(fireman);
        }
        return fireman;
    }

    @Override
    @Transactional
    public int addFireman(Fireman fireman) {
        return firemanDao.insertFireman(fireman);
    }

    @Override
    @Transactional
    public int updateFireman(Fireman fireman) {
        if (fireman == null || fireman.getId() == null) {
            logger.error("更新消防员信息时参数错误，fireman: {}", fireman);
            return 0;
        }
        logger.info("开始更新消防员信息，ID: {}", fireman.getId());
        int result = firemanDao.updateFireman(fireman);
        logger.info("更新结果：{}", result > 0? "成功" : "失败");
        return result;
    }

    @Override
    @Transactional
    public int deleteFireman(Integer id) {
        return firemanDao.deleteFireman(id);
    }

    @Override
    @Transactional
    public int batchDeleteFiremen(List<Integer> ids) {
        return firemanDao.batchDeleteFiremen(ids);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Fireman> searchFiremen(String keyword) {
        List<Fireman> firemen = firemanDao.searchFiremen(keyword);
        // 处理图片路径，确保返回给前端的路径是完整的可访问路径
        processPhotoPaths(firemen);
        return firemen;
    }

    // 处理多个消防员的图片路径
    private void processPhotoPaths(List<Fireman> firemen) {
        for (Fireman fireman : firemen) {
            processPhotoPath(fireman);
        }
    }

    // 处理单个消防员的图片路径
    private void processPhotoPath(Fireman fireman) {
        if (fireman != null && fireman.getPhoto() != null) {
            // 如果路径不是以 /uploads/ 开头，说明不是完整的可访问路径，需要拼接
            if (!fireman.getPhoto().startsWith("/uploads/")) {
                fireman.setPhoto("/uploads/" + fireman.getPhoto().substring(fireman.getPhoto().lastIndexOf("/") + 1));
            }
        }
    }
}