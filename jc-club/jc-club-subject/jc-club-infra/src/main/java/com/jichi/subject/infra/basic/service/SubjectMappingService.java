package com.jichi.subject.infra.basic.service;

import com.jichi.subject.infra.basic.entity.SubjectMapping;

import java.util.List;

/**
 * 题目分类关系表(SubjectMapping)表服务接口
 *
 * @author makejava
 * @since 2024-10-27 21:20:56
 */
public interface SubjectMappingService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    SubjectMapping queryById(Long id);

    /**
     * 新增数据
     *
     * @param subjectMapping 实例对象
     * @return 实例对象
     */
    SubjectMapping insert(SubjectMapping subjectMapping);

    /**
     * 修改数据
     *
     * @param subjectMapping 实例对象
     * @return 实例对象
     */
    SubjectMapping update(SubjectMapping subjectMapping);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    boolean deleteById(Long id);

    /**
     * 通过categoryId 查找subjectMapping
     * @param
     */
    List<SubjectMapping> queryLabelId(String categoryId);


    /**
     * 批量插入题目映射
     * @param subjectMappingList
     * @return
     */
    boolean insetBath(List<SubjectMapping> subjectMappingList);

    /**
     * 查找subjectMapping
     * @param subjectMapping
     * @return
     */
    List<SubjectMapping> queryMappingLabelId(SubjectMapping subjectMapping);
}
