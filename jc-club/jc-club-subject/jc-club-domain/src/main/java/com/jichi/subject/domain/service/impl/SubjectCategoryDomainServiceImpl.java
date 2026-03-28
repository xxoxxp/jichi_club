package com.jichi.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.jichi.subject.common.enums.IsDeleted;
import com.jichi.subject.domain.convert.SubjectCategoryConverter;
import com.jichi.subject.domain.convert.SubjectLabelConverter;
import com.jichi.subject.domain.entity.SubjectCategoryBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import com.jichi.subject.domain.service.SubjectCategoryDomainService;
import com.jichi.subject.infra.basic.entity.SubjectCategory;
import com.jichi.subject.infra.basic.entity.SubjectLabel;
import com.jichi.subject.infra.basic.entity.SubjectMapping;
import com.jichi.subject.infra.basic.service.SubjectCategoryService;
import com.jichi.subject.infra.basic.service.SubjectLabelService;
import com.jichi.subject.infra.basic.service.SubjectMappingService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SubjectCategoryDomainServiceImpl implements SubjectCategoryDomainService {

    @Resource
    private SubjectCategoryService subjectCategoryService;

    @Resource
    private SubjectMappingService subjectMappingService;

    @Resource
    private SubjectLabelService subjectLabelService;

    @Resource
    private ThreadPoolExecutor labelThreadPool;


    @Override
    public void insert(SubjectCategoryBO subjectCategoryBO) {
        if (log.isInfoEnabled()){
            log.info("SubjectCategoryDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectCategoryBO));
        }
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        subjectCategoryService.insert(subjectCategory);
    }

    @Override
    public List<SubjectCategoryBO> queryCategory(SubjectCategoryBO subjectCategoryBO) {
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        List<SubjectCategory> subjectCategoryList = subjectCategoryService.queryCategory(subjectCategory);
        List<SubjectCategoryBO> boList = SubjectCategoryConverter.INSTANCE.convertToBOList(subjectCategoryList);
        if (log.isInfoEnabled()){
            log.info("SubjectCategoryDomainServiceImpl.queryCategory.boList:{}",JSON.toJSONString(boList));
        }
        boList.forEach(bo ->{
            Integer count = subjectCategoryService.getSubjectCount(bo.getId());
            bo.setCount(count);
        });
        return boList;
    }

    @Override
    public Boolean update(SubjectCategoryBO subjectCategoryBO) {
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        int update = subjectCategoryService.update(subjectCategory);
        return update>0;
    }

    @Override
    public Boolean delete(SubjectCategoryBO subjectCategoryBO) {
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        int update = subjectCategoryService.update(subjectCategory);
        return update>0;
    }

    @SneakyThrows
    @Override
    public List<SubjectCategoryBO> queryCategoryAndLabel(SubjectCategoryBO subjectCategoryBO) {
        SubjectCategory subjectCategory = new SubjectCategory();
        subjectCategory.setId(subjectCategoryBO.getId());
        subjectCategory.setParentId(subjectCategoryBO.getParentId());
        subjectCategory.setIsDeleted(IsDeleted.UN_DELETED.getCode());
        List<SubjectCategory> subjectCategoryList = subjectCategoryService.queryCategory(subjectCategory);
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryController.queryCategoryAndLabel.subjectCategoryList:{}",
                    JSON.toJSONString(subjectCategoryList));
        }
        List<SubjectCategoryBO> categoryBoList = SubjectCategoryConverter.INSTANCE.convertToBOList(subjectCategoryList);
        Map<Long,List<SubjectLabelBO>> map = new HashMap<>();
        List<CompletableFuture<Map<Long, List<SubjectLabelBO>>>> completableFutureList = categoryBoList.stream().map(
                        category -> CompletableFuture.supplyAsync(() -> getSubjectLabelBOList(category), labelThreadPool))
                .collect(Collectors.toList());
        for (CompletableFuture<Map<Long, List<SubjectLabelBO>>> mapCompletableFuture : completableFutureList) {
            Map<Long, List<SubjectLabelBO>> resultMap = mapCompletableFuture.get();
            if (CollectionUtils.isEmpty(resultMap)){
                continue;
            }
            map.putAll(resultMap);
        }
       /* List<FutureTask<Map<Long,List<SubjectLabelBO>>>> futureTaskList = new LinkedList<>();
        Map<Long,List<SubjectLabelBO>> map = new HashMap<>();
        categoryBoList.forEach(category->{
           FutureTask<Map<Long,List<SubjectLabelBO>>> futureTask = new FutureTask<>(()->getSubjectLabelBOList(category));
           futureTaskList.add(futureTask);
           labelThreadPool.submit(futureTask);
        });
        for (FutureTask<Map<Long, List<SubjectLabelBO>>> futureTask : futureTaskList) {
            Map<Long, List<SubjectLabelBO>> resultMap = futureTask.get();
            if(CollectionUtils.isEmpty(resultMap)){
                continue;
            }
            map.putAll(resultMap);
        }*/
        categoryBoList.forEach(categoryBO -> {
            categoryBO.setSubjectLabelList(map.get(categoryBO.getId()));
        } );
        return categoryBoList;
    }

    private Map<Long,List<SubjectLabelBO>> getSubjectLabelBOList(SubjectCategoryBO subjectCategoryBO){
        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setCategoryId(subjectCategoryBO.getId());
        subjectMapping.setIsDeleted(IsDeleted.UN_DELETED.getCode());
        List<SubjectMapping> subjectMappingList = subjectMappingService.queryMappingLabelId(subjectMapping);
        if (CollectionUtils.isEmpty(subjectMappingList)){
            return null;
        }
        List<Long> labelIdList = subjectMappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        List<SubjectLabel> subjectLabelList = subjectLabelService.queryLabelByIds(labelIdList);
        List<SubjectLabelBO> subjectLabelBOList = SubjectLabelConverter.INSTANCE.convertToBOList(subjectLabelList);
        Map<Long,List<SubjectLabelBO>> labelMap = new HashMap<>();
        labelMap.put(subjectCategoryBO.getId(),subjectLabelBOList);
        return labelMap;
    }
}
