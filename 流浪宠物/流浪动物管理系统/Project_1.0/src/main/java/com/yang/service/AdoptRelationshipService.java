package com.yang.service;

import com.yang.bean.AdoptRelationship;
import com.yang.mapper.AdoptRelationshipMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/10-14:03
 */
@Service
public class AdoptRelationshipService {

    @Autowired
    private AdoptRelationshipMapper adoptRelationshipMapper;


    /**
     * 更新 申请领养动物 表
     * @param userId 申请人
     * @param animalId 申请领养的动物
     * @return
     */
    public int insertAdoptRequest(Integer userId,Integer animalId)
    {
        AdoptRelationship relationship = adoptRelationshipMapper.getAdoptRelationshipByUserIDAndAnimalID(userId, animalId);
        //说明当前用户已经对该动物发起过一次领养申请，不能发起第二次
        if(relationship!=null)
        {
            return 0;
        }
        else
        {
            //当前 adoptRelationship 表为空
            int number = adoptRelationshipMapper.getNumberOfAdoptRelationship();
            if(number!=0)
            {
                int i = adoptRelationshipMapper.insertAdoptRequest(null,userId, animalId);
                if(i!=0)
                {
                    return 1;
                }
                else
                {
                    return 0;
                }
            }
            else {
                int i = adoptRelationshipMapper.insertAdoptRequestAtFirst(1,userId, animalId);
                if(i!=0)
                {
                    return 1;
                }
                else
                {
                    return 0;
                }
            }

        }

    }

    public Map<Integer, AdoptRelationship> getAdoptRelationship(Integer userid)
    {
        Map<Integer, AdoptRelationship> map = adoptRelationshipMapper.getAdoptRelationship(userid);
        if(map!=null)
        {
            return map;
        }
        else
        {
            return null;
        }
    }

    public List<AdoptRelationship> getAdoptRelationshipAtUntreated(Integer startNo,Integer pageSize)
    {
        List<AdoptRelationship> l =
                adoptRelationshipMapper.getAdoptRelationshipAtUntreated(startNo,pageSize);
        return l;
    }


    public int getNumberOfAdoptRelationship()
    {
        return adoptRelationshipMapper.getNumberOfAdoptRelationship();
    }

    public int updateAdoptRelationshipByAgreeToAdopt( Integer userId, Integer animalId,
                                                      Integer adminId, Date date)
    {
        int i = adoptRelationshipMapper.updateAdoptRelationshipByAgreeToAdopt(userId, animalId, adminId, date);
        if(i!=0)
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }

    public int getNumberOfAdoptRelationshipAtUntreated()
    {
        return adoptRelationshipMapper.getNumberOfAdoptRelationshipAtUntreated();
    }

    public int updateAdoptRelationshipByRefuseToAdopt(Integer userId, Integer animalId,
                                                      Integer adminId)
    {
        int i = adoptRelationshipMapper.updateAdoptRelationshipByRefuseToAdopt(userId, animalId, adminId);
        if(i!=0)
        {
            return 1;
        }
        else {
            return 0;
        }
    }

    public List<AdoptRelationship> getAdoptRelationshipInfoByUserIdAndAnimalId(Integer userId, Integer startNo,
                                                                               Integer pageSize)
    {
        return adoptRelationshipMapper.getAdoptRelationshipInfoByUserIdAndAnimalId(userId,startNo,pageSize);
    }

    public int getNumberOfAdoptPatsByUserId(Integer userId)
    {
        return adoptRelationshipMapper.getNumberOfAdoptPatsByUserId(userId);
    }

    public int updateAdoptRelationshipByAgainRequest(Integer userId,Integer animalId)
    {
        return adoptRelationshipMapper.updateAdoptRelationshipByAgainRequest(userId,animalId);
    }

    public int deleteAdoptRelationshipByApplicationCanceled(Integer userId,Integer animalId)
    {
        return adoptRelationshipMapper.deleteAdoptRelationshipByApplicationCanceled(userId,animalId);
    }

    public List<AdoptRelationship> getAdoptRelationshipByUserId(Integer userid)
    {
        return adoptRelationshipMapper.getAdoptRelationshipByUserId(userid);
    }
}
