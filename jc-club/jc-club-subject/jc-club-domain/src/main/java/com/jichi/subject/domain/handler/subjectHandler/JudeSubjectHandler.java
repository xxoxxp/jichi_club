package com.jichi.subject.domain.handler.subjectHandler;

import com.jichi.subject.common.enums.IsDeleted;
import com.jichi.subject.common.enums.SubjectType;
import com.jichi.subject.domain.convert.JudgeSubjectConverter;
import com.jichi.subject.domain.entity.SubjectAnswerBO;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectOptionBO;
import com.jichi.subject.infra.basic.entity.SubjectJudge;
import com.jichi.subject.infra.basic.service.SubjectJudgeService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
public class JudeSubjectHandler implements SubjectTypeHandler{

    @Resource
    private SubjectJudgeService subjectJudgeService;

    @Override
    public SubjectType getHandlerType() {
        return SubjectType.JUDGE;
    }

    /**
     * 单选题目的插入
     * @param subjectInfoBO
     * @return
     */
    @Override
    public boolean add(SubjectInfoBO subjectInfoBO) {
        SubjectJudge subjectJudge = new SubjectJudge();
        SubjectAnswerBO subjectAnswerBO = subjectInfoBO.getOptionList().get(0);
        subjectJudge.setIsCorrect(subjectAnswerBO.getIsCorrect());
        subjectJudge.setSubjectId(subjectInfoBO.getId());
        subjectJudge.setIsDeleted(IsDeleted.UN_DELETED.getCode());
        return subjectJudgeService.insert(subjectJudge) > 0;
    }

    /**
     * 查询题目的答案
     * @param subjectId
     * @return
     */
    @Override
    public SubjectOptionBO queryDetail(Integer subjectId) {
        SubjectJudge subjectJudge = new SubjectJudge();
        subjectJudge.setSubjectId(Long.valueOf(subjectId));
        List<SubjectJudge> subjectJudgeList = subjectJudgeService.queryByCondition(subjectJudge);
        List<SubjectAnswerBO> list = JudgeSubjectConverter.INSTANCE.convertEntityListToBoList(subjectJudgeList);
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        subjectOptionBO.setOptionList(list);
        return subjectOptionBO;
    }
}
