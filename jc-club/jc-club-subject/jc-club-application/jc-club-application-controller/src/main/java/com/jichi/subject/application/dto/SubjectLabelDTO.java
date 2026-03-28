package com.jichi.subject.application.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 题目标签表(SubjectLabel)DTO
 *
 * @author makejava
 * @since 2024-10-27 18:08:53
 */
@Data
public class SubjectLabelDTO implements Serializable {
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

