package com.jichi.subject.application.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.google.common.base.Preconditions;
import com.jichi.subject.application.convert.SubjectCategoryBOConvertor;
import com.jichi.subject.application.convert.SubjectLabelBOConvertor;
import com.jichi.subject.application.dto.SubjectCategoryDTO;
import com.jichi.subject.application.dto.SubjectLabelDTO;
import com.jichi.subject.common.entity.Result;
import com.jichi.subject.domain.convert.SubjectCategoryConverter;
import com.jichi.subject.domain.convert.SubjectLabelConverter;
import com.jichi.subject.domain.entity.SubjectCategoryBO;
import com.jichi.subject.domain.service.SubjectCategoryDomainService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;

@RestController
@RequestMapping("/subject/category")
@Slf4j
public class SubjectCategoryController {

    @Resource
    private SubjectCategoryDomainService subjectCategoryDomainService;

    /**
     * 添加分类
     * @param subjectCategoryDTO
     * @return
     */
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectCategoryDTO subjectCategoryDTO){
        try{
            if(log.isInfoEnabled()){
                log.info("SubjectCategoryController.add.dto:{}", JSON.toJSONString(subjectCategoryDTO));
            }
            Preconditions.checkNotNull(subjectCategoryDTO.getCategoryType(),"分类类型不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(subjectCategoryDTO.getCategoryName()),"分类名称不能为空");
            Preconditions.checkNotNull(subjectCategoryDTO.getParentId(),"父级id不能为空");
            SubjectCategoryBO subjectCategoryBO = SubjectCategoryBOConvertor.INSTANCE.convertDTOTOBO(subjectCategoryDTO);
            subjectCategoryDomainService.insert(subjectCategoryBO);

            return Result.ok();
        }catch (Exception e){
            log.error("SubjectCategoryController.add.err:{}",e.getMessage());
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 查询大分类
     * @param subjectCategoryDTO
     * @return
     */
    @PostMapping ("/queryCategory")
    public Result<List<SubjectCategoryDTO>> queryCategory(@RequestBody SubjectCategoryDTO subjectCategoryDTO){
        try{
            SubjectCategoryBO subjectCategoryBO = SubjectCategoryBOConvertor.INSTANCE.convertDTOTOBO(subjectCategoryDTO);
            List<SubjectCategoryBO> boList =  subjectCategoryDomainService.queryCategory(subjectCategoryBO);
            List<SubjectCategoryDTO> subjectCategoryDTOS = SubjectCategoryBOConvertor.INSTANCE.convertListBOToListDTO(boList);
            if (log.isInfoEnabled()){
                log.info("SubjectCategoryController.queryCategory.boList:{}",JSON.toJSONString(boList));
            }
            return Result.ok(subjectCategoryDTOS);
        }catch (Exception e){
            log.error("SubjectCategoryController.queryCategory.err:{}",JSON.toJSONString(e.getMessage()),e);
            return Result.fail("查询失败");
        }
    }

    /**
     * 根据 id 查询二级分类
     * @param subjectCategoryDTO
     * @return
     */
    @PostMapping("/queryCategoryByPrimary")
    public Result<List<SubjectCategoryDTO>> queryCategoryByPrimary(@RequestBody SubjectCategoryDTO subjectCategoryDTO){
        try{
            if (log.isInfoEnabled()){
                log.info("SubjectCategoryController.queryCategoryByPrimary.dto:{}",JSON.toJSONString(subjectCategoryDTO));
            }
            Preconditions.checkNotNull(subjectCategoryDTO.getParentId(),"父级id不能为空");
            SubjectCategoryBO subjectCategoryBO = SubjectCategoryBOConvertor.INSTANCE.convertDTOTOBO(subjectCategoryDTO);
            List<SubjectCategoryBO> boList =  subjectCategoryDomainService.queryCategory(subjectCategoryBO);
            if (boList.isEmpty()){
                return Result.fail("查询失败");
            }
            List<SubjectCategoryDTO> subjectCategoryDTOS = SubjectCategoryBOConvertor.INSTANCE.convertListBOToListDTO(boList);

            if (log.isInfoEnabled()){
                log.info("SubjectCategoryController.queryCategory.boList:{}",boList);
            }
            return Result.ok(subjectCategoryDTOS);
        }catch (Exception e){
            log.error("SubjectCategoryController.queryCategoryByPrimary.err:{}",e.getMessage(),e);
            return Result.fail("查询失败");
        }
    }

    /**
     * 更新分类
     * @param subjectCategoryDTO
     * @return
     */
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody SubjectCategoryDTO subjectCategoryDTO){
        try{
            if (log.isInfoEnabled()){
                log.info("SubjectCategoryController.update.dto:{}",JSON.toJSONString(subjectCategoryDTO));
            }
            Preconditions.checkNotNull(subjectCategoryDTO.getId(),"id不能为空");
            SubjectCategoryBO subjectCategoryBO = SubjectCategoryBOConvertor.INSTANCE.convertDTOTOBO(subjectCategoryDTO);
            Boolean isTrue =  subjectCategoryDomainService.update(subjectCategoryBO);
            return Result.ok(isTrue);
        }catch (Exception e){
            log.error("SubjectCategoryController.update.err:{}",e.getMessage(),e);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除分类
     * @param subjectCategoryDTO
     * @return
     */
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestBody SubjectCategoryDTO subjectCategoryDTO){
        try{
            if (log.isInfoEnabled()){
                log.info("SubjectCategoryController.delete.dto:{}",JSON.toJSONString(subjectCategoryDTO));
            }
            Preconditions.checkNotNull(subjectCategoryDTO.getId(),"id不能为空");
            SubjectCategoryBO subjectCategoryBO = SubjectCategoryBOConvertor.INSTANCE.convertDTOTOBO(subjectCategoryDTO);
            Boolean isTrue =  subjectCategoryDomainService.delete(subjectCategoryBO);
            return Result.ok(isTrue);
        }catch (Exception e){
            log.error("SubjectCategoryController.update.err:{}",e.getMessage(),e);
            return Result.fail("删除失败");
        }
    }


    /**
     * 查询分类以及标签（一次性）
     * @param subjectCategoryDTO
     * @return
     */
    @PostMapping("/queryCategoryAndLabel")
    public Result<List<SubjectCategoryDTO>> queryCategoryAndLabel(@RequestBody SubjectCategoryDTO subjectCategoryDTO){
        try{
            if (log.isInfoEnabled()){
                log.info("SubjectCategoryController.queryCategoryAndLabel.dto:{}",JSON.toJSONString(subjectCategoryDTO));
            }
            Preconditions.checkNotNull(subjectCategoryDTO.getId(),"分类id不能为空");
            SubjectCategoryBO subjectCategoryBO = SubjectCategoryBOConvertor.INSTANCE.convertDTOTOBO(subjectCategoryDTO);
            List<SubjectCategoryBO> boList = subjectCategoryDomainService.queryCategoryAndLabel(subjectCategoryBO);
            if (boList.isEmpty()){
                return Result.fail("查询失败");
            }
            List<SubjectCategoryDTO> dtoList = new LinkedList<>();
            boList.forEach(bo ->{
                SubjectCategoryDTO dto = SubjectCategoryBOConvertor.INSTANCE.convertBOtODTO(bo);
                List<SubjectLabelDTO> subjectLabelDTOList = SubjectLabelBOConvertor.INSTANCE.
                        convertTOListDTO(bo.getSubjectLabelList());
                dto.setSubjectLabelList(subjectLabelDTOList);
                dtoList.add(dto);
            });
            return Result.ok(dtoList);
        }catch (Exception e){
            log.error("SubjectCategoryController.queryCategoryByPrimary.err:{}",e.getMessage(),e);
            return Result.fail("查询失败");
        }
    }


}
