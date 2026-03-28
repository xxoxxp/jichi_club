package com.jichi.subject.domain.entity;

import lombok.Data;

import java.util.List;


@Data
public class SubjectOptionBO {

    /**
     * 题目答案
     */
    private String subjectAnswer;


    /**
     * 选项答案
     */
    private List<SubjectAnswerBO> optionList;
}
