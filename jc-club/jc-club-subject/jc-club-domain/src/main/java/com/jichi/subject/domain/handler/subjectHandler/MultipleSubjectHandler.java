package com.jichi.subject.domain.handler.subjectHandler;

import com.jichi.subject.common.enums.IsDeleted;
import com.jichi.subject.common.enums.SubjectType;
import com.jichi.subject.domain.convert.MultipleSubjectConverter;
import com.jichi.subject.domain.entity.SubjectAnswerBO;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectOptionBO;
import com.jichi.subject.infra.basic.entity.SubjectMultiple;
import com.jichi.subject.infra.basic.service.SubjectMultipleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
public class MultipleSubjectHandler implements SubjectTypeHandler{

    @Resource
    private SubjectMultipleService subjectMultipleService;

    @Override
    public SubjectType getHandlerType() {
        return SubjectType.MULTIPLE;
    }


    /**
     * 单选题目的插入
     * @param subjectInfoBO
     * @return
     */
    @Override
    public boolean add(SubjectInfoBO subjectInfoBO) {
        List<SubjectMultiple> subjectMultipleList = new ArrayList<>();
        List<SubjectAnswerBO> optionList = subjectInfoBO.getOptionList();
        optionList.forEach(option -> {
            SubjectMultiple subjectMultiple = MultipleSubjectConverter.INSTANCE.convertBoToEntity(option);
            subjectMultiple.setSubjectId(subjectInfoBO.getId());
            subjectMultiple.setIsDeleted(IsDeleted.UN_DELETED.getCode());
            subjectMultipleList.add(subjectMultiple);
        });
       return subjectMultipleService.insertBash(subjectMultipleList);
    }
    /**
     * 查询题目的答案
     * @param subjectId
     * @return
     */
    @Override
    public SubjectOptionBO queryDetail(Integer subjectId) {
        SubjectMultiple subjectMultiple = new SubjectMultiple();
        subjectMultiple.setSubjectId(Long.valueOf(subjectId));
        List<SubjectMultiple> subjectMultipleList = subjectMultipleService.queryByCondition(subjectMultiple);
        List<SubjectAnswerBO> subjectAnswerBOList = MultipleSubjectConverter.INSTANCE.convertEntityListToBoList(subjectMultipleList);
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        subjectOptionBO.setOptionList(subjectAnswerBOList);
        return subjectOptionBO;
    }
}
