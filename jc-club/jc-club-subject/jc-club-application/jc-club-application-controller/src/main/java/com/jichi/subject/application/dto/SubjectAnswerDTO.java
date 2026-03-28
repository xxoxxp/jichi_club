package com.jichi.subject.application.dto;


import lombok.Data;

@Data
public class SubjectAnswerDTO {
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
