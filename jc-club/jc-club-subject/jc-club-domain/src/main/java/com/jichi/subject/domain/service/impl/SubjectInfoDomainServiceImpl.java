package com.jichi.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.jichi.subject.common.entity.PageResult;
import com.jichi.subject.common.enums.IsDeleted;
import com.jichi.subject.domain.convert.SubjectInfoConverter;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectOptionBO;
import com.jichi.subject.domain.handler.subjectHandler.SubjectTypeHandler;
import com.jichi.subject.domain.handler.subjectHandler.SubjectTypeHandlerFactory;
import com.jichi.subject.domain.service.SubjectInfoDomainService;
import com.jichi.subject.infra.basic.entity.SubjectInfo;
import com.jichi.subject.infra.basic.entity.SubjectLabel;
import com.jichi.subject.infra.basic.entity.SubjectMapping;
import com.jichi.subject.infra.basic.service.SubjectInfoService;
import com.jichi.subject.infra.basic.service.SubjectLabelService;
import com.jichi.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j
public class SubjectInfoDomainServiceImpl implements SubjectInfoDomainService {

    @Resource
    private SubjectInfoService subjectInfoService;

    @Resource
    private SubjectTypeHandlerFactory subjectTypeHandlerFactory;

    @Resource
    private SubjectMappingService subjectMappingService;

    @Resource
    private SubjectLabelService subjectLabelService;

    /**
     * 添加题目
     * @param subjectInfoBO
     * @return
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public Boolean insert(SubjectInfoBO subjectInfoBO) {
        if (log.isInfoEnabled()){
            log.info("SubjectInfoDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectInfoBO));
        }
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBO);
        subjectInfo.setIsDeleted(IsDeleted.UN_DELETED.getCode());
        SubjectInfo insert = subjectInfoService.insert(subjectInfo);
        Integer subjectType = subjectInfo.getSubjectType();
        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectType);
        subjectInfoBO.setId(subjectInfo.getId());
        handler.add(subjectInfoBO);
        List<Integer> categoryIds = subjectInfoBO.getCategoryIds();
        List<Integer> labelIds = subjectInfoBO.getLabelIds();
        List<SubjectMapping> subjectMappingList = new ArrayList<>();
        categoryIds.forEach(categoryId ->{
            labelIds.forEach(labelId ->{
                SubjectMapping subjectMapping = new SubjectMapping();
                subjectMapping.setSubjectId(subjectInfoBO.getId());
                subjectMapping.setCategoryId(Long.valueOf(categoryId));
                subjectMapping.setLabelId(Long.valueOf(labelId));
                subjectMapping.setIsDeleted(IsDeleted.UN_DELETED.getCode());
                subjectMappingList.add(subjectMapping);
            });
        });
       return subjectMappingService.insetBath(subjectMappingList);
    }

    @Override
    public Boolean update(SubjectInfoBO subjectInfoBO) {
        return null;
    }

    @Override
    public Boolean delete(SubjectInfoBO subjectInfoBO) {
        return null;
    }


    /**
     * 按照条件进行分页
     * @param subjectInfoBO
     * @return
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO) {
        PageResult<SubjectInfoBO> infoBOPageResult = new PageResult<>();
        int start = (subjectInfoBO.getPageNo()-1)* subjectInfoBO.getPageSize();
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBO);
        int count = subjectInfoService.countByCondition(subjectInfo,subjectInfoBO.getCategoryId(),subjectInfoBO.getLabelId());
        if (count == 0){
            return infoBOPageResult;
        }
        infoBOPageResult.setPageNO(subjectInfoBO.getPageNo());
        infoBOPageResult.setPageSize(subjectInfoBO.getPageSize());
        List<SubjectInfo> subjectInfoList = subjectInfoService.queryPage(subjectInfo,subjectInfoBO.getCategoryId(),subjectInfoBO.getLabelId(),start,subjectInfoBO.getPageSize());
        List<SubjectInfoBO> subjectInfoBOS = SubjectInfoConverter.INSTANCE.convertInfoListToBoList(subjectInfoList);
        subjectInfoBOS.forEach(item ->{
            SubjectMapping subjectMapping = new SubjectMapping();
            subjectMapping.setSubjectId(item.getId());
            List<SubjectMapping> mappingList = subjectMappingService.queryMappingLabelId(subjectMapping);
            List<Long> labelList = mappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
            List<SubjectLabel> subjectLabelList = subjectLabelService.queryLabelByIds(labelList);
            List<String> labelNameList = subjectLabelList.stream().map(SubjectLabel::getLabelName).collect(Collectors.toList());
            item.setLabelName(labelNameList);
        });
        infoBOPageResult.setRecords(subjectInfoBOS);
        infoBOPageResult.setTotal(count);
        return infoBOPageResult;
    }


    /**
     * 查询题目
     * @param subjectInfoBO
     * @return
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO) {
        SubjectInfo subjectInfo = subjectInfoService.queryById(subjectInfoBO.getId());
        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectInfo.getSubjectType());
        SubjectOptionBO subjectOptionBO = handler.queryDetail(subjectInfo.getId().intValue());
        SubjectInfoBO infoBO = SubjectInfoConverter.INSTANCE.convertInfoAndOptionTOBO(subjectInfo, subjectOptionBO);
        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setSubjectId(subjectInfo.getId());
        List<SubjectMapping> mappingList = subjectMappingService.queryMappingLabelId(subjectMapping);
        List<Long> labelList = mappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        List<SubjectLabel> subjectLabelList = subjectLabelService.queryLabelByIds(labelList);
        List<String> labelNameList = subjectLabelList.stream().map(SubjectLabel::getLabelName).collect(Collectors.toList());
        infoBO.setLabelName(labelNameList);
        return infoBO;
    }

}
