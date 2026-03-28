package com.jiangdianjichi.wx.handler;

import java.util.Map;

public interface WxChatHandler {

    WxChatMsgTypeEnum getMsgType();

    String dealMsg(Map<String, String> messageMap);
}
