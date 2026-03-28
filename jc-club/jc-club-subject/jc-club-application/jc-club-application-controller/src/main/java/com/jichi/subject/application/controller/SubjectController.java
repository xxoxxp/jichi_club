package com.jichi.subject.application.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.api.R;
import com.google.common.base.Preconditions;
import com.jichi.subject.application.convert.SubjectAnswerConvertor;
import com.jichi.subject.application.convert.SubjectInfoConvertor;
import com.jichi.subject.application.convert.SubjectLabelBOConvertor;
import com.jichi.subject.application.dto.SubjectInfoDTO;
import com.jichi.subject.application.dto.SubjectLabelDTO;
import com.jichi.subject.common.entity.PageResult;
import com.jichi.subject.common.entity.Result;
import com.jichi.subject.domain.entity.SubjectAnswerBO;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import com.jichi.subject.domain.service.SubjectInfoDomainService;
import com.jichi.subject.domain.service.SubjectLabelDomainService;
import com.jichi.subject.infra.basic.entity.SubjectInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/subject")
@Slf4j
public class SubjectController {

    @Resource
    private SubjectInfoDomainService subjectInfoDomainService;

    /**
     * 添加题
     * @param subjectInfoDTO
     * @return
     */
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectInfoDTO subjectInfoDTO){
        try{
            if(log.isInfoEnabled()){
                log.info("SubjectController.add.dto:{}", JSON.toJSONString(subjectInfoDTO));
            }
            Preconditions.checkArgument(!StringUtils.isBlank(subjectInfoDTO.getSubjectName()),"题目名字不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(subjectInfoDTO.getSubjectParse()),"答案解析不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectScore(),"分数不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectDifficult(),"题目难度不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectType(),"题目类型不能为空");
            Preconditions.checkNotNull(!StringUtils.isBlank(subjectInfoDTO.getSettleName()),"出题人不能为空");
            Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoDTO.getCategoryIds()),"分类ids不能为空");
            Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoDTO.getLabelIds()),"标签ids不能为空");
            SubjectInfoBO subjectInfoBO = SubjectInfoConvertor.INSTANCE.convertDTOTOBO(subjectInfoDTO);
            List<SubjectAnswerBO> subjectAnswerBOS = SubjectAnswerConvertor.INSTANCE.converToListBo(subjectInfoDTO.getOptionList());
            subjectInfoBO.setOptionList(subjectAnswerBOS);
            subjectInfoDomainService.insert(subjectInfoBO);
            return Result.ok();
        }catch (Exception e){
            log.error("SubjectLabelController.add.err:{}",e.getMessage());
            return Result.fail(e.getMessage());
        }
    }

    /**
     * 分页查询题目
     * @param subjectInfoDTO
     * @return
     */
    @PostMapping("/getSubjectPage")
    public Result<PageResult<SubjectInfoDTO>> getSubjectPage(@RequestBody SubjectInfoDTO subjectInfoDTO){
        try {
            if (log.isInfoEnabled()){
                log.info("SubjectController.getSubjectPage.dto:{}",JSON.toJSONString(subjectInfoDTO));
            }
            Preconditions.checkNotNull(subjectInfoDTO.getCategoryId(),"分类id不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getLabelId(),"标签id不能为空");
            SubjectInfoBO subjectInfoBO = SubjectInfoConvertor.INSTANCE.convertDTOTOBO(subjectInfoDTO);
            subjectInfoBO.setPageNo(subjectInfoDTO.getPageNo());
            subjectInfoBO.setPageSize(subjectInfoDTO.getPageSize());
            PageResult<SubjectInfoBO> infoBOPageResult = subjectInfoDomainService.getSubjectPage(subjectInfoBO);
            if (infoBOPageResult.getTotal() == null){
                infoBOPageResult.setTotal(0);
            }
            PageResult<SubjectInfoDTO> subjectInfoDTOPageResult = SubjectInfoConvertor.INSTANCE.convertPageBOTOPageDTO(infoBOPageResult);
            return Result.ok(subjectInfoDTOPageResult);
        }catch (Exception e){
            log.error("SubjectController.getSubjectPage.err:{}",e.getMessage(),e);
            return Result.fail("分页查询题目失败");
        }
    }

    /**
     * 查询题目的详细信息
     * @param subjectInfoDTO
     * @return
     */
    @PostMapping("/querySubjectInfo")
    public Result<SubjectInfoDTO> querySubjectInfo(@RequestBody SubjectInfoDTO subjectInfoDTO){
        try {
            if (log.isInfoEnabled()){
                log.info("SubjectController.querySubjectInfo.dto:{}",JSON.toJSONString(subjectInfoDTO));
            }
            Preconditions.checkNotNull(subjectInfoDTO.getId(),"题目id不能为空");
            SubjectInfoBO subjectInfoBO = SubjectInfoConvertor.INSTANCE.convertDTOTOBO(subjectInfoDTO);
            SubjectInfoBO result = subjectInfoDomainService.querySubjectInfo(subjectInfoBO);
            SubjectInfoDTO subjectInfoDTO1 = SubjectInfoConvertor.INSTANCE.convertBOToDTO(result);
            return Result.ok(subjectInfoDTO1);
        }catch (Exception e){
            log.error("SubjectController.querySubjectInfo.err:{}",e.getMessage(),e);
            return Result.fail("查看题目详情失败");
        }
    }

}
