package com.jichi.subject.common.enums;

import lombok.Getter;

@Getter
public enum ResultCode {
    SUCESS(200,"成功"),
    FAIL(300,"失败");


    private Integer code;
    private String desc;

    ResultCode(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    public static ResultCode getByCode(Integer codeValue){
        for (ResultCode item:ResultCode.values()){
            if (item.code == codeValue){
                return item;
            }
        }
        return null;
    }
}
