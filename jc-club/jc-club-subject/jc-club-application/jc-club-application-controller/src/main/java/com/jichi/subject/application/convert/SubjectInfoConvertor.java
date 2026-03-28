package com.jichi.subject.application.convert;

import com.jichi.subject.application.dto.SubjectInfoDTO;
import com.jichi.subject.application.dto.SubjectLabelDTO;
import com.jichi.subject.common.entity.PageResult;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import com.jichi.subject.infra.basic.entity.SubjectInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


@Mapper
public interface SubjectInfoConvertor {

    SubjectInfoConvertor INSTANCE = Mappers.getMapper(SubjectInfoConvertor.class);

    SubjectInfoBO convertDTOTOBO(SubjectInfoDTO subjectInfoDTO);
    
    SubjectInfoDTO convertBOToDTO(SubjectInfoBO subjectInfoBO);

    PageResult<SubjectInfoDTO> convertPageBOTOPageDTO(PageResult<SubjectInfoBO> subjectInfoBOPageResult);



}
