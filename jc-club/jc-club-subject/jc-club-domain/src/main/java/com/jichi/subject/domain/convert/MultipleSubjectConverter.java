package com.jichi.subject.domain.convert;


import com.jichi.subject.domain.entity.SubjectAnswerBO;
import com.jichi.subject.infra.basic.entity.SubjectJudge;
import com.jichi.subject.infra.basic.entity.SubjectMultiple;
import com.jichi.subject.infra.basic.entity.SubjectRadio;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper
public interface MultipleSubjectConverter {

    MultipleSubjectConverter INSTANCE = Mappers.getMapper(MultipleSubjectConverter.class);

    SubjectMultiple convertBoToEntity(SubjectAnswerBO subjectAnswerBO);

    SubjectAnswerBO convertEntityToBo(SubjectMultiple subjectMultiple);

    List<SubjectAnswerBO> convertEntityListToBoList(List<SubjectMultiple> subjectJudgeList);
}
