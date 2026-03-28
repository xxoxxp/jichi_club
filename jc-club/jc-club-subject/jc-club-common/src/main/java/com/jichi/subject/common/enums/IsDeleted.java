package com.jichi.subject.common.enums;

import lombok.Getter;

@Getter
public enum IsDeleted {
    DELETED(1,"已删除"),
    UN_DELETED(0,"未删除");


    private Integer code;
    private String desc;

    IsDeleted(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    public static IsDeleted getByCode(Integer codeValue){
        for (IsDeleted item: IsDeleted.values()){
            if (item.code == codeValue){
                return item;
            }
        }
        return null;
    }
}
