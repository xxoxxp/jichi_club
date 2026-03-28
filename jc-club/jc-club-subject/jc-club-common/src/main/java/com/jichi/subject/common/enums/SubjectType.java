package com.jichi.subject.common.enums;

import lombok.Getter;

@Getter
public enum SubjectType {
    RADIO(1,"单选择题"),
    MULTIPLE(2,"多选择题"),
    JUDGE(3,"判断题"),
    BRIEF(4,"简答题");



    private Integer code;
    private String desc;

    SubjectType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    public static SubjectType getByCode(Integer codeValue){
        for (SubjectType item: SubjectType.values()){
            if (item.code == codeValue){
                return item;
            }
        }
        return null;
    }
}
