package com.jichi.subject.domain.entity;


import lombok.Data;

@Data
public class SubjectAnswerBO {
    /**
     * 答案选项标识
     */
    private Integer optionType;

    /**
     * 答案内容
     */
    private String optionContent;

    /**
     * 答案是否正确
     */
    private Integer isCorrect;

}
