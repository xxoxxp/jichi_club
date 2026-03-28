package com.jichi.subject.domain.handler.subjectHandler;

import com.jichi.subject.common.enums.IsDeleted;
import com.jichi.subject.common.enums.SubjectType;
import com.jichi.subject.domain.convert.RadioSubjectConverter;
import com.jichi.subject.domain.entity.SubjectAnswerBO;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectOptionBO;
import com.jichi.subject.infra.basic.entity.SubjectRadio;
import com.jichi.subject.infra.basic.service.SubjectRadioService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;


@Component
public class RadioSubjectHandler implements SubjectTypeHandler{

    @Resource
    private SubjectRadioService subjectRadioService;



    @Override
    public SubjectType getHandlerType() {
        return SubjectType.RADIO;
    }

    /**
     * 单选题目的插入
     * @param subjectInfoBO
     * @return
     */
    @Override
    public boolean add(SubjectInfoBO subjectInfoBO) {
        List<SubjectAnswerBO> optionList = subjectInfoBO.getOptionList();
        List<SubjectRadio> subjectRadioList = new ArrayList<>();
        optionList.forEach(option ->{
            SubjectRadio subjectRadio = RadioSubjectConverter.INSTANCE.convertBoToEntity(option);
            subjectRadio.setSubjectId(subjectInfoBO.getId());
            subjectRadio.setIsDeleted(IsDeleted.UN_DELETED.getCode());
            subjectRadioList.add(subjectRadio);
        });
        return subjectRadioService.insertBatch(subjectRadioList);
    }

    /**
     * 查询题目的答案
     * @param subjectId
     * @return
     */
    @Override
    public SubjectOptionBO queryDetail(Integer subjectId) {
        SubjectRadio subjectRadio = new SubjectRadio();
        subjectRadio.setSubjectId(Long.valueOf(subjectId));
        List<SubjectRadio> subjectAnswerBOList = subjectRadioService.queryByCondition(subjectRadio);
        List<SubjectAnswerBO> subjectAnswerBOList1 = RadioSubjectConverter.INSTANCE.convertEntityListToBoList(subjectAnswerBOList);
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        subjectOptionBO.setOptionList(subjectAnswerBOList1);
        return subjectOptionBO;
    }
}
