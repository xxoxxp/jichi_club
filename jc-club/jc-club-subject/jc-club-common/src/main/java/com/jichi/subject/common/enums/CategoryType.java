package com.jichi.subject.common.enums;

import lombok.Getter;

@Getter
public enum CategoryType {
    PRIMARY(1,"一级分类"),
    SECOND(2,"二级分类");


    private Integer code;
    private String desc;

    CategoryType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    public static CategoryType getByCode(Integer codeValue){
        for (CategoryType item: CategoryType.values()){
            if (item.code == codeValue){
                return item;
            }
        }
        return null;
    }
}
