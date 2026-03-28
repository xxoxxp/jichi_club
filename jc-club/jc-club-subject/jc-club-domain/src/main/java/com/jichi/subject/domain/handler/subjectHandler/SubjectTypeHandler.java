package com.jichi.subject.domain.handler.subjectHandler;

import com.jichi.subject.common.enums.SubjectType;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectOptionBO;

public interface SubjectTypeHandler {

    SubjectType getHandlerType();

    boolean add(SubjectInfoBO subjectInfoBO);

    SubjectOptionBO queryDetail(Integer subjectId);
}
