package com.jiangdianjichi.wx.handler;

import com.jiangdianjichi.wx.redis.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class TextMsgHandler implements WxChatHandler{

    private static final String KeyWord = "验证码";

    private static final String LOGIN_PREFIX = "loginCode";
    @Resource
    private RedisUtil redisUtil;


    @Override
    public WxChatMsgTypeEnum getMsgType() {
        return WxChatMsgTypeEnum.TEXT_MSG;
    }

    @Override
    public String dealMsg(Map<String, String> messageMap) {
        log.info("用户发送消息");
        String content = messageMap.get("Content");
        if (!KeyWord.equals(content)){
            return "";
        }
        String fromUserName = messageMap.get("FromUserName");
        String toUserName = messageMap.get("ToUserName");
        Random random = new Random();
        int num = random.nextInt(10000);
        String buildKey = redisUtil.buildKey(LOGIN_PREFIX,String.valueOf(num));
        redisUtil.setNx(buildKey,fromUserName,5L, TimeUnit.MINUTES);
        String numContext = "你好，你的验证码是："+num+"  五分钟内有效";
        String textContent = "<xml>\n" +
                "  <ToUserName><![CDATA["+fromUserName+"]]></ToUserName>\n" +
                "  <FromUserName><![CDATA["+toUserName+"]]></FromUserName>\n" +
                "  <CreateTime>12345678</CreateTime>\n" +
                "  <MsgType><![CDATA[text]]></MsgType>\n" +
                "  <Content><![CDATA["+numContext+"]]></Content>\n" +
                "</xml>";
        return textContent;
    }
}
