package com.jichi.subject.application.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.google.common.base.Preconditions;
import com.jichi.subject.application.convert.SubjectCategoryBOConvertor;
import com.jichi.subject.application.convert.SubjectLabelBOConvertor;
import com.jichi.subject.application.dto.SubjectCategoryDTO;
import com.jichi.subject.application.dto.SubjectLabelDTO;
import com.jichi.subject.common.entity.Result;
import com.jichi.subject.domain.convert.SubjectLabelConverter;
import com.jichi.subject.domain.entity.SubjectCategoryBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import com.jichi.subject.domain.service.SubjectLabelDomainService;
import com.jichi.subject.infra.basic.entity.SubjectLabel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/subject/label")
@Slf4j
public class SubjectLabelController {

    @Resource
    private SubjectLabelDomainService subjectLabelDomainService;

    /**
     * 添加标签
     * @param subjectLabelDTO
     * @return
     */
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectLabelDTO subjectLabelDTO){
        try{
            if(log.isInfoEnabled()){
                log.info("SubjectLabelController.add.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkNotNull(subjectLabelDTO.getLabelName(),"标签名字不能为空");
            SubjectLabelBO subjectLabelBO = SubjectLabelBOConvertor.INSTANCE.convertDTOTOBO(subjectLabelDTO);
            subjectLabelDomainService.insert(subjectLabelBO);
            return Result.ok();
        }catch (Exception e){
            log.error("SubjectLabelController.add.err:{}",e.getMessage());
            return Result.fail(e.getMessage());
        }
    }


    /**
     * 更新分类
     * @param subjectLabelDTO
     * @return
     */
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody SubjectLabelDTO subjectLabelDTO){
        try{
            if (log.isInfoEnabled()){
                log.info("SubjectLabelController.update.dto:{}",JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkNotNull(subjectLabelDTO.getId(),"id不能为空");
            SubjectLabelBO subjectLabelBO = SubjectLabelBOConvertor.INSTANCE.convertDTOTOBO(subjectLabelDTO);
            Boolean isTrue =  subjectLabelDomainService.update(subjectLabelBO);
            if (isTrue){
                return Result.ok(isTrue);
            }
            return Result.fail(isTrue);
        }catch (Exception e){
            log.error("SubjectLabelController.update.err:{}",e.getMessage(),e);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除分类
     * @param subjectLabelDTO
     * @return
     */
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestBody SubjectLabelDTO subjectLabelDTO){
        try{
            if (log.isInfoEnabled()){
                log.info("SubjectLabelController.delete.dto:{}",JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkNotNull(subjectLabelDTO.getId(),"id不能为空");
            SubjectLabelBO subjectLabelBO = SubjectLabelBOConvertor.INSTANCE.convertDTOTOBO(subjectLabelDTO);
            Boolean isTrue =  subjectLabelDomainService.delete(subjectLabelBO);
            if (isTrue){
                return Result.ok(isTrue);
            }
            return Result.fail(isTrue);
        }catch (Exception e){
            log.error("SubjectLabelController.update.err:{}",e.getMessage(),e);
            return Result.fail("删除失败");
        }
    }

    /**
     * 通过分类查找标签
     * @param subjectLabelDTO
     * @return
     */
    @PostMapping("/queryLabelByCategoryId")
    public Result<List<SubjectLabelDTO>> queryLabelByCategoryId(@RequestBody SubjectLabelDTO subjectLabelDTO){
        try{
            if (log.isInfoEnabled()){
                log.info("SubjectLabelController.queryLabelByCategoryId.dto:{}",JSON.toJSONString(subjectLabelDTO));
            }
            Preconditions.checkNotNull(subjectLabelDTO.getCategoryId(),"分类id不能为空");
            SubjectLabelBO subjectLabelBO = SubjectLabelBOConvertor.INSTANCE.convertDTOTOBO(subjectLabelDTO);
            List<SubjectLabelBO> subjectLabelBOList =subjectLabelDomainService.queryLabelByCategoryId(subjectLabelBO);
            List<SubjectLabelDTO> subjectLabelDTOList = SubjectLabelBOConvertor.INSTANCE.convertTOListDTO(subjectLabelBOList);
            if (CollectionUtils.isEmpty(subjectLabelDTOList)){
                return Result.fail("查询失败");
            }
            return Result.ok(subjectLabelDTOList);
        }catch (Exception e){
            log.error("SubjectLabelController.queryLabelByCategoryId.err:{}",e.getMessage(),e);
            return Result.fail("查询失败");
        }
    }


}
