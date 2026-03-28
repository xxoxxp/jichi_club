package com.jichi.subject.domain.entity;

import com.jichi.subject.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 题目信息表(SubjectInfo)DTO
 *
 * @author makejava
 * @since 2024-10-28 21:04:08
 */
@Data
public class SubjectInfoBO extends PageInfo implements Serializable {
    private static final long serialVersionUID = -81273276151811378L;
    /**
     * 主键
     */
    private Long id;
    /**
     * 题目名称
     */
    private String subjectName;
    /**
     * 题目难度
     */
    private Integer subjectDifficult;
    /**
     * 出题人名
     */
    private String settleName;
    /**
     * 题目类型 1单选 2多选 3判断 4简答
     */
    private Integer subjectType;
    /**
     * 题目分数
     */
    private Integer subjectScore;
    /**
     * 题目解析
     */
    private String subjectParse;

    /**
     * 题目答案
     */
    private String subjectAnswer;

    /**
     * 分类Id
     */
    private List<Integer> categoryIds;
    /**
     * 标签Id
     */
    private List<Integer> labelIds;

    private List<String> labelName;

    /**
     * 题目答案
     */
    private List<SubjectAnswerBO> optionList;

    private Long categoryId;
    private Long labelId;

    



}

