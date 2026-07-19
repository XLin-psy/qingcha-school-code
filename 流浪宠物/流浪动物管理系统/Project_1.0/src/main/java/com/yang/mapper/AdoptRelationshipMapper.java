package com.yang.mapper;

import com.yang.bean.AdoptRelationship;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/10-14:01
 */
@Mapper
public interface AdoptRelationshipMapper {


    /**
     * @Description 根据用户id和动物id，返回领养关系
     * @param userid
     * @param animalId
     * @return
     */
    public AdoptRelationship getAdoptRelationshipByUserIDAndAnimalID(@Param("userid") Integer userid,
                                                                     @Param("animalId") Integer animalId);

    /**
     * @Description  adoptrelationship表中已有数据，不是第一插入
     *  向 adoptrelationship 表中插入一条领养申请，领养时间，审核人暂时都为空，状态和处理与否暂时都是0
     * @param userID
     * @param animalID
     * @return
     */
    public int insertAdoptRequest(Integer id,@Param("userID") Integer userID,@Param("animalID") Integer animalID);

    /**
     * @Description 第一次向adoptrelationship表中插入数据
     * @param id
     * @param userID
     * @param animalID
     * @return
     */
    public int insertAdoptRequestAtFirst(@Param("id") Integer id,@Param("userID") Integer userID,@Param("animalID") Integer animalID);

    /**
     * @Description 查询当前用户的所有领养请求
     * @param userId 当前用户ID
     * @return map
     */
    @MapKey("id")
    public Map<Integer, AdoptRelationship> getAdoptRelationship(@Param("userId") Integer userId);


    /**
     * @Description 返回领养关系表的总数
     * @return 返回总数
     */
    public int getNumberOfAdoptRelationship();


    /**
     * @Description 得到未处理的请求的次数
     * @return 次数
     */
    public int getNumberOfAdoptRelationshipAtUntreated();

    /**
     * @Description 返回所以为处理的领养请求
     * @return 列表
     */
    public List<AdoptRelationship> getAdoptRelationshipAtUntreated(@Param("startNo") Integer startNo,
                                                                   @Param("pageSize") Integer pageSize);

    /**
     * @Description 更新 领养关系表
     * @param userId 领养人id
     * @param animalId 领养动物id
     * @param adminId 审核者id
     * @param date 领养时间
     * @return 更新成功与否
     */
    public int updateAdoptRelationshipByAgreeToAdopt(@Param("userId") Integer userId,
                                                     @Param("animalId") Integer animalId,
                                                     @Param("adminId") Integer adminId,
                                                     @Param("date") Date date);


    /**
     * @Description 由于拒绝领养更新 领养关系表
     * @param userId 申请者编号
     * @param animalId 申请领养的动物的编号
     * @param adminId 审核者编号
     * @return 返回更新成功与否
     */
    public int updateAdoptRelationshipByRefuseToAdopt(@Param("userId") Integer userId,
                                                     @Param("animalId") Integer animalId,
                                                     @Param("adminId") Integer adminId);
    /**
     * @Description 根据用户编号和领养动物编号返回领养关系（分页查询）
     * @param userId 用户编号
     * @param startNo 分页查询开始的号码
     * @param pageSize 页面大小
     * @return 分页查询的结果
     */
    public List<AdoptRelationship> getAdoptRelationshipInfoByUserIdAndAnimalId(@Param("userId") Integer userId,
                                                                               @Param("startNo") Integer startNo,
                                                                               @Param("pageSize") Integer pageSize);


    /**
     * @Description 得到用户领养的动物数
     * @param userId 用户编号
     * @return
     */
    public int getNumberOfAdoptPatsByUserId(@Param("userId") Integer userId);

    /**
     * @Description 由于用户再次发起领养请求 更新 领养表
     * @param animalId 领养动物编号
     * @param userId 用户编号
     * @return
     */
    public int updateAdoptRelationshipByAgainRequest(@Param("userId") Integer userId,@Param("animalId") Integer animalId);


    /**
     * @Description 撤销申请，前提是该申请没有 被处理
     * @param userId 用户编号
     * @param animalId 动物编号
     * @return
     */
    public int deleteAdoptRelationshipByApplicationCanceled(@Param("userId") Integer userId,@Param("animalId") Integer animalId);


    /**
     * @Description 根据用户编号返回领养关系
     * @param userid 用户编号
     * @return
     */
    public List<AdoptRelationship> getAdoptRelationshipByUserId(Integer userid);
}
