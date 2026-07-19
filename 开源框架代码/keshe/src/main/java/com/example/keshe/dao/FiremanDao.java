package com.example.keshe.dao;

import com.example.keshe.entity.Fireman;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 2. 消防员数据访问接口（MyBatis Mapper）
 * 职责：定义数据库操作接口，通过@Mapper标记为MyBatis扫描对象
 * 约定：方法名与XML中的<select>/<insert>等标签的id对应
 / 核心注解：标记为MyBatis数据访问接口
 * 关联文件：src/main/resources/mapper/FiremanDao.xml（需手动创建）
 */

@Mapper
public interface FiremanDao {

    /**
     * 3. 查询所有消防员（无过滤）
     * 对应XML：<select id="selectAllFiremen" resultType="Fireman">
     * 场景：适合数据量较小的场景（如测试环境）
     * 返回：Fireman实体列表（可能为空列表，非null）
     */
    List<Fireman> selectAllFiremen();

    /**
     * 4. 分页查询（带搜索条件）
     * 参数：
     * - offset: 偏移量（pageNum-1)*pageSize
     * - pageSize: 每页数量
     * - search: 搜索关键词（XML中使用LIKE '%${search}%'）
     * 对应XML：<select id="selectFiremenByPage" resultType="Fireman">
     * 注意：MyBatis分页需配合offset/limit（MySQL）或row_number()（Oracle）
     * @Param显式指定键名，XML 中直接使用#{offset}，可读性和可维护性显著提升。
     */
    List<Fireman> selectFiremenByPage(
            @Param("offset") int offset,  // 5. 分页偏移量（从0开始）
            @Param("pageSize") int pageSize, // 每页记录数
            @Param("search") String search); // 模糊搜索关键词（支持姓名/电话等）

    /**
     * 6. 获取总记录数（配合分页）
     * 参数：search 搜索条件（与分页方法的搜索条件一致）
     * 对应XML：<select id="selectTotalCount" resultType="int">
     * 作用：计算符合条件的总记录数，用于前端分页组件显示
     */
    int selectTotalCount(@Param("search") String search);

    /**
     * 7. 根据ID查询单个消防员
     * 参数：id 消防员ID（数据库主键）
     * 对应XML：<select id="selectFiremanById" resultType="Fireman">
     * 返回：
     * - 存在：Fireman实体
     * - 不存在：null（Service层需处理null值）
     */
    Fireman selectFiremanById(Integer id);

    /**
     * 8. 新增消防员（INSERT操作）
     * 参数：fireman 包含新增字段的实体（ID由数据库自增生成）
     * 对应XML：<insert id="insertFireman" parameterType="Fireman">
     * 返回：受影响的行数（1表示成功，0表示失败）
     * 注意：XML中需配置useGeneratedKeys="true"获取自增ID
     */
    int insertFireman(Fireman fireman);

    /**
     * 9. 更新消防员（全量更新，根据ID）
     * 参数：fireman 包含ID和更新字段的实体
     * 对应XML：<update id="updateFireman" parameterType="Fireman">
     * 注意：XML中需使用ID作为WHERE条件，避免全表更新
     * 示例SQL：UPDATE fireman SET name=#{name},... WHERE id=#{id}
     */
    int updateFireman(Fireman fireman);

    /**
     * 10. 单记录删除（根据ID）
     * 参数：id 消防员ID
     * 对应XML：<delete id="deleteFireman" parameterType="int">
     * 注意：物理删除（非逻辑删除），生产环境建议改用逻辑删除（标记is_deleted字段）
     */
    int deleteFireman(Integer id);

    /**
     * 11. 批量删除（高效操作）
     * 参数：ids 消防员ID列表（通过@Param("ids")传递）
     * 对应XML：<delete id="batchDeleteFiremen">
     * 优化：使用MySQL的DELETE ... WHERE id IN (...) 批量删除
     * 示例XML：
     * <delete id="batchDeleteFiremen">
     *   DELETE FROM fireman WHERE id IN
     *   <foreach collection="ids" item="id" separator="," open="(" close=")">
     *     #{id}
     *   </foreach>
     * </delete>
     */
    int batchDeleteFiremen(@Param("ids") List<Integer> ids);

    /**
     * 12. 模糊搜索（多字段匹配）
     * 参数：keyword 搜索关键词（XML中匹配name/phone等字段）
     * 对应XML：<select id="searchFiremen" resultType="Fireman">
     * 示例SQL：
     * SELECT * FROM fireman
     * WHERE name LIKE '%${keyword}%'
     * OR phone LIKE '%${keyword}%'
     */
    List<Fireman> searchFiremen(@Param("keyword") String keyword);
}