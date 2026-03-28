package com.jichi.subject.application.convert;


import com.jichi.subject.application.dto.SubjectCategoryDTO;
import com.jichi.subject.domain.convert.SubjectCategoryConverter;
import com.jichi.subject.domain.entity.SubjectCategoryBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectCategoryBOConvertor {

    SubjectCategoryBOConvertor INSTANCE = Mappers.getMapper(SubjectCategoryBOConvertor.class);
    SubjectCategoryBO convertDTOTOBO(SubjectCategoryDTO subjectCategoryDTO);

    List<SubjectCategoryDTO> convertListBOToListDTO(List<SubjectCategoryBO> boList);

    SubjectCategoryDTO convertBOtODTO(SubjectCategoryBO subjectCategoryBO);
}
