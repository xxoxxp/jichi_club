package com.jichi.subject.application.convert;

import com.jichi.subject.application.dto.SubjectAnswerDTO;
import com.jichi.subject.application.dto.SubjectInfoDTO;
import com.jichi.subject.application.dto.SubjectLabelDTO;
import com.jichi.subject.domain.entity.SubjectAnswerBO;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper
public interface SubjectAnswerConvertor {

    SubjectAnswerConvertor INSTANCE = Mappers.getMapper(SubjectAnswerConvertor.class);

    SubjectAnswerBO convertDTOTOBO(SubjectAnswerDTO subjectAnswerDTO);

    List<SubjectAnswerBO> converToListBo(List<SubjectAnswerDTO> subjectAnswerDTOList);

}
