package com.yang.mapper;

import com.alibaba.druid.sql.ast.statement.SQLForeignKeyImpl;
import com.yang.bean.AdoptRelationship;
import com.yang.bean.Animal;
import com.yang.bean.Varieties;
import jdk.nashorn.internal.ir.RuntimeNode;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.io.FileInputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 作者：星河滚烫
 * 时间：2021/1/4-20:55
 */
@Mapper
public interface AnimalMapper {

    /**
     * @Description
     * @return 返回未被领养的所有动物
     */
    @MapKey("animalID")
    public Map<Integer,Animal> getAllAnimal();

    /**
     * @Description 返回所有动物总数
     * @return
     */
    public Integer getNumberOfAnimals();


    /**
     * @Description 返回状态为 0 的动物总数
     * @return
     */
    public Integer getNumberOfAnimalsAtUntreated();

    /**
     * @Description 动物的分页查询
     * @param startNo
     * @param pageSize
     * @return
     */
    public List<Animal> getAnimalsBySeparate(@Param("startNo") Integer startNo,
                                                    @Param("pageSize") Integer pageSize);


    /**
     * @Description 根据动物ID返回动物对象
     * @param id 动物ID
     * @return 返回该动物对象
     */
    public Animal getAnimalById(@Param("id") Integer id);

    /**
     * @Description 更新动物照片
     * @param animalId 动物id
     * @param photoFis 照片的输入流
     * @return
     */
    public int updateAnimalPhotos(@Param("animalId") Integer animalId,
                                  @Param("photoFis") FileInputStream photoFis);

    /**
     * @Description 更新动物信息
     * @param name 动物名
     * @param varietiesId 种类id
     * @param activity 活动地点
     * @param condition 领养条件
     * @param depict 描述
     * @param sex 性别
     * @param state 状态，是否被领养
     * @return 更新成功与否
     */
    public int updateAnimalInfo(@Param("name") String name,
                                @Param("varietiesId") Integer varietiesId,
                                @Param("activity") String activity,
                                @Param("condition") String condition,
                                @Param("depict") String depict,
                                @Param("sex") Integer sex,
                                @Param("state") Integer state,
                                @Param("animalId") Integer animalId);

    /**
     * @Description 更新动物状态 因为动物被领养，将动物状态改为 1 表示已领养
     * @param animalId
     * @return
     */
    public int updateAnimalStateByAgreeToAdopt(@Param("animalId") Integer animalId);

    /**
     * @Description 查询出当前最大的动物id
     * @return
     */
    public int findMaxAnimalId();


    /**
     * @Description 向流浪动物表中新增一条记录
     * @param name 动物名
     * @param userid 上报人编号
     * @param findDate 发现时间
     * @param varietiesId 动物种类编号
     * @param activity 动物活动地点
     * @param depict 动物特征描述
     * @param sex 动物性别
     * @param state 动物状态，被领养与否
     * @param animalId 动物编号
     * @return
     */
    public int insertNewAnimal(@Param("name") String name,
                                @Param("userId") Integer userid,
                                @Param("findDate") Date findDate,
                                @Param("varietiesId") Integer varietiesId,
                                @Param("activity") String activity,
                                @Param("depict") String depict,
                                @Param("sex") Integer sex,
                                @Param("state") Integer state,
                                @Param("animalId") Integer animalId);

}
