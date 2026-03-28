package com.jichi.subject.common.util;

import com.jichi.subject.common.context.LoginContextHolder;

public class LoginUtil {

    public static String getLoginId(){
        return LoginContextHolder.getLoginId();
    }
}
