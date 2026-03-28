package com.jichi.subject.domain.service.impl;

import com.jichi.subject.common.enums.CategoryType;
import com.jichi.subject.common.enums.IsDeleted;
import com.jichi.subject.domain.convert.SubjectLabelConverter;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import com.jichi.subject.domain.service.SubjectLabelDomainService;
import com.jichi.subject.infra.basic.entity.SubjectCategory;
import com.jichi.subject.infra.basic.entity.SubjectLabel;
import com.jichi.subject.infra.basic.entity.SubjectMapping;
import com.jichi.subject.infra.basic.service.SubjectCategoryService;
import com.jichi.subject.infra.basic.service.SubjectLabelService;
import com.jichi.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j
public class SubjectLabelDomainServiceImpl implements SubjectLabelDomainService {

    @Resource
    private SubjectLabelService subjectLabelService;

    @Resource
    private SubjectMappingService subjectMappingService;

    @Resource
    private SubjectCategoryService subjectCategoryService;

    @Override
    public Boolean insert(SubjectLabelBO subjectLabelBO) {
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBO);
        int insert = subjectLabelService.insert(subjectLabel);
        return insert > 0;
    }

    @Override
    public Boolean update(SubjectLabelBO subjectLabelBO) {
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBO);
        if (log.isInfoEnabled()){
            log.info("SubjectLabelDomainServiceImpl.update.subjectLabel:{}",subjectLabel);
        }
        SubjectLabel subjectLabel1 = subjectLabelService.queryByLabelName(subjectLabel.getLabelName());
        if (subjectLabel1 != null && !(subjectLabel1.getId().equals(subjectLabel.getId()))){
            if (log.isInfoEnabled()){
                log.info("SubjectLabelDomainServiceImpl.update.subjectLabel:labelName已经存在");
            }
            return false;
        }
        int update = subjectLabelService.update(subjectLabel);
        return update > 0;
    }

    @Override
    public Boolean delete(SubjectLabelBO subjectLabelBO) {
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBO);
        subjectLabel.setIsDeleted(IsDeleted.DELETED.getCode());
        int update = subjectLabelService.update(subjectLabel);
        return update > 0;
    }

    @Override
    public List<SubjectLabelBO> queryLabelByCategoryId(SubjectLabelBO subjectLabelBO) {
        SubjectCategory subjectCategory = subjectCategoryService.queryById(Long.valueOf(subjectLabelBO.getCategoryId()));
        if (subjectCategory.getCategoryType() == CategoryType.PRIMARY.getCode()) {
            SubjectLabel subjectLabel = new SubjectLabel();
            subjectLabel.setCategoryId(subjectLabelBO.getCategoryId());
            List<SubjectLabel> subjectLabelList = subjectLabelService.queryByCondition(subjectLabel);
            List<SubjectLabelBO> subjectLabelBOList = SubjectLabelConverter.INSTANCE.convertToBOList(subjectLabelList);
            return subjectLabelBOList;
        }
        if (log.isInfoEnabled()){
            log.info("SubjectLabelDomainServiceImpl.queryLabelByCategoryId.subjectLabelBO:{}",subjectLabelBO);
        }
        List<SubjectMapping> subjectMappingList = subjectMappingService.queryLabelId(subjectLabelBO.getCategoryId());
        if (CollectionUtils.isEmpty(subjectMappingList)){   // 判断subjectMappingList是否为空
            return Collections.emptyList(); //返回空list
        }
        List<Long> labelList = subjectMappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        List<SubjectLabel> subjectLabelList = subjectLabelService.queryLabelByIds(labelList);
        List<SubjectLabelBO> subjectLabelBOList = SubjectLabelConverter.INSTANCE.convertToBOList(subjectLabelList);
        return subjectLabelBOList;
    }
}
