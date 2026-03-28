package com.jichi.subject.application.convert;

import com.jichi.subject.application.dto.SubjectLabelDTO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper
public interface SubjectLabelBOConvertor {

    SubjectLabelBOConvertor INSTANCE = Mappers.getMapper(SubjectLabelBOConvertor.class);

    SubjectLabelBO convertDTOTOBO(SubjectLabelDTO subjectLabelDTO);

    SubjectLabelDTO convertToDTO(SubjectLabelBO subjectLabelBO);

    List<SubjectLabelDTO> convertTOListDTO(List<SubjectLabelBO> subjectLabelBOList);

}
