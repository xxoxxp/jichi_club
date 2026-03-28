package com.jichi.subject.application.convert;

import com.jichi.subject.application.dto.SubjectCategoryDTO;
import com.jichi.subject.application.dto.SubjectLabelDTO;
import com.jichi.subject.domain.entity.SubjectCategoryBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-02T20:55:46+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_372 (Amazon.com Inc.)"
)
public class SubjectCategoryBOConvertorImpl implements SubjectCategoryBOConvertor {

    @Override
    public SubjectCategoryBO convertDTOTOBO(SubjectCategoryDTO subjectCategoryDTO) {
        if ( subjectCategoryDTO == null ) {
            return null;
        }

        SubjectCategoryBO subjectCategoryBO = new SubjectCategoryBO();

        subjectCategoryBO.setId( subjectCategoryDTO.getId() );
        subjectCategoryBO.setCategoryName( subjectCategoryDTO.getCategoryName() );
        subjectCategoryBO.setCategoryType( subjectCategoryDTO.getCategoryType() );
        subjectCategoryBO.setImageUrl( subjectCategoryDTO.getImageUrl() );
        subjectCategoryBO.setParentId( subjectCategoryDTO.getParentId() );
        subjectCategoryBO.setCount( subjectCategoryDTO.getCount() );
        subjectCategoryBO.setSubjectLabelList( subjectLabelDTOListToSubjectLabelBOList( subjectCategoryDTO.getSubjectLabelList() ) );

        return subjectCategoryBO;
    }

    @Override
    public List<SubjectCategoryDTO> convertListBOToListDTO(List<SubjectCategoryBO> boList) {
        if ( boList == null ) {
            return null;
        }

        List<SubjectCategoryDTO> list = new ArrayList<SubjectCategoryDTO>( boList.size() );
        for ( SubjectCategoryBO subjectCategoryBO : boList ) {
            list.add( convertBOtODTO( subjectCategoryBO ) );
        }

        return list;
    }

    @Override
    public SubjectCategoryDTO convertBOtODTO(SubjectCategoryBO subjectCategoryBO) {
        if ( subjectCategoryBO == null ) {
            return null;
        }

        SubjectCategoryDTO subjectCategoryDTO = new SubjectCategoryDTO();

        subjectCategoryDTO.setId( subjectCategoryBO.getId() );
        subjectCategoryDTO.setCategoryName( subjectCategoryBO.getCategoryName() );
        subjectCategoryDTO.setCategoryType( subjectCategoryBO.getCategoryType() );
        subjectCategoryDTO.setImageUrl( subjectCategoryBO.getImageUrl() );
        subjectCategoryDTO.setParentId( subjectCategoryBO.getParentId() );
        subjectCategoryDTO.setCount( subjectCategoryBO.getCount() );
        subjectCategoryDTO.setSubjectLabelList( subjectLabelBOListToSubjectLabelDTOList( subjectCategoryBO.getSubjectLabelList() ) );

        return subjectCategoryDTO;
    }

    protected SubjectLabelBO subjectLabelDTOToSubjectLabelBO(SubjectLabelDTO subjectLabelDTO) {
        if ( subjectLabelDTO == null ) {
            return null;
        }

        SubjectLabelBO subjectLabelBO = new SubjectLabelBO();

        subjectLabelBO.setId( subjectLabelDTO.getId() );
        subjectLabelBO.setLabelName( subjectLabelDTO.getLabelName() );
        subjectLabelBO.setSortNum( subjectLabelDTO.getSortNum() );
        subjectLabelBO.setCategoryId( subjectLabelDTO.getCategoryId() );

        return subjectLabelBO;
    }

    protected List<SubjectLabelBO> subjectLabelDTOListToSubjectLabelBOList(List<SubjectLabelDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<SubjectLabelBO> list1 = new ArrayList<SubjectLabelBO>( list.size() );
        for ( SubjectLabelDTO subjectLabelDTO : list ) {
            list1.add( subjectLabelDTOToSubjectLabelBO( subjectLabelDTO ) );
        }

        return list1;
    }

    protected SubjectLabelDTO subjectLabelBOToSubjectLabelDTO(SubjectLabelBO subjectLabelBO) {
        if ( subjectLabelBO == null ) {
            return null;
        }

        SubjectLabelDTO subjectLabelDTO = new SubjectLabelDTO();

        subjectLabelDTO.setId( subjectLabelBO.getId() );
        subjectLabelDTO.setLabelName( subjectLabelBO.getLabelName() );
        subjectLabelDTO.setSortNum( subjectLabelBO.getSortNum() );
        subjectLabelDTO.setCategoryId( subjectLabelBO.getCategoryId() );

        return subjectLabelDTO;
    }

    protected List<SubjectLabelDTO> subjectLabelBOListToSubjectLabelDTOList(List<SubjectLabelBO> list) {
        if ( list == null ) {
            return null;
        }

        List<SubjectLabelDTO> list1 = new ArrayList<SubjectLabelDTO>( list.size() );
        for ( SubjectLabelBO subjectLabelBO : list ) {
            list1.add( subjectLabelBOToSubjectLabelDTO( subjectLabelBO ) );
        }

        return list1;
    }
}
