package com.jichi.subject.domain.entity;

import com.jichi.subject.infra.basic.entity.SubjectLabel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 题目分类(SubjectCategory)实体类
 *
 * @author makejava
 * @since 2024-10-21 21:48:22
 */
@Data
public class SubjectCategoryBO implements Serializable {
    private static final long serialVersionUID = 596115077878497716L;
    /**
     * 主键
     */
    private Long id;
    /**
     * 分类名称
     */
    private String categoryName;
    /**
     * 分类类型
     */
    private Integer categoryType;
    /**
     * 图标连接
     */
    private String imageUrl;
    /**
     * 父级id
     */
    private Long parentId;

    /**
     * subject数量
     */
    private Integer count;

    /**
     * 对应的标签
     */
    private List<SubjectLabelBO> subjectLabelList;



}

