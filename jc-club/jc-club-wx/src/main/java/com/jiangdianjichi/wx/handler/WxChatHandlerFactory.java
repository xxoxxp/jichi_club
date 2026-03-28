package com.jiangdianjichi.wx.handler;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Component
public class WxChatHandlerFactory implements InitializingBean {

    @Resource
    private List<WxChatHandler> wxChatHandlerList;

    private Map<WxChatMsgTypeEnum,WxChatHandler> handlerMap = new HashMap<>();

    public WxChatHandler getHandlerByMsgType(String msgType){
        WxChatMsgTypeEnum wxChatMsgTypeEnum = WxChatMsgTypeEnum.getEnum(msgType);
        return handlerMap.get(wxChatMsgTypeEnum);

    }

    @Override
    public void afterPropertiesSet() throws Exception {
        for (WxChatHandler wxChatHandler : wxChatHandlerList) {
            handlerMap.put(wxChatHandler.getMsgType(),wxChatHandler);
        }
    }
}
