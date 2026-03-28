package com.jichi.subject.domain.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 题目标签表(SubjectLabel)BO
 *
 * @author makejava
 * @since 2024-10-27 18:08:53
 */
@Data
public class SubjectLabelBO implements Serializable {
    private static final long serialVersionUID = 904810222879540608L;
    /**
     * 主键
     */
    private Long id;
    /**
     * 标签分类
     */
    private String labelName;
    /**
     * 排序
     */
    private Integer sortNum;

    private String categoryId;


}

