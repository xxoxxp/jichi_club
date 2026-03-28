package com.jichi.subject.domain.handler.subjectHandler;

import com.jichi.subject.common.enums.SubjectType;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class SubjectTypeHandlerFactory implements InitializingBean {

    @Resource
    private List<SubjectTypeHandler> subjectTypeHandlerList;

    private Map<SubjectType,SubjectTypeHandler> subjectTypeSubjectTypeHandlerMap = new HashMap<>();

    public SubjectTypeHandler getHandler(int type){
        SubjectType subjectType = SubjectType.getByCode(type);
        SubjectTypeHandler subjectTypeHandler = subjectTypeSubjectTypeHandlerMap.get(subjectType);
        return subjectTypeHandler;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        for (SubjectTypeHandler subjectTypeHandler : subjectTypeHandlerList) {
            subjectTypeSubjectTypeHandlerMap.put(subjectTypeHandler.getHandlerType(),subjectTypeHandler);
        }
    }
}
