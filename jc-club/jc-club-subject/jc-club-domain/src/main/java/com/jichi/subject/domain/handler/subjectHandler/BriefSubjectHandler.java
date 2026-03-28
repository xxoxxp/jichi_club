package com.jichi.subject.domain.handler.subjectHandler;

import com.jichi.subject.common.enums.IsDeleted;
import com.jichi.subject.common.enums.SubjectType;
import com.jichi.subject.domain.convert.BriefSubjectConverter;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectOptionBO;
import com.jichi.subject.infra.basic.entity.SubjectBrief;
import com.jichi.subject.infra.basic.entity.SubjectRadio;
import com.jichi.subject.infra.basic.service.SubjectBriefService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Slf4j
@Component
public class BriefSubjectHandler implements SubjectTypeHandler{

    @Resource
    private SubjectBriefService subjectBriefService;

    @Override
    public SubjectType getHandlerType() {
        return SubjectType.BRIEF;
    }

    /**
     * 单选题目的插入
     * @param subjectInfoBO
     * @return
     */
    @Override
    public boolean add(SubjectInfoBO subjectInfoBO) {
        SubjectBrief subjectBrief = BriefSubjectConverter.INSTANCE.convertBoToEntity(subjectInfoBO);
        subjectBrief.setSubjectId(subjectInfoBO.getId().intValue());
        subjectBrief.setIsDeleted(IsDeleted.UN_DELETED.getCode());
        return subjectBriefService.insert(subjectBrief)>0;
    }


    /**
     * 查询题目的答案
     * @param subjectId
     * @return
     */
    @Override
    public SubjectOptionBO queryDetail(Integer subjectId) {
        SubjectBrief subjectBrief = subjectBriefService.queryBySubjectId(Long.valueOf(subjectId));
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        subjectOptionBO.setSubjectAnswer(subjectBrief.getSubjectAnswer());
        return subjectOptionBO;
    }
}
