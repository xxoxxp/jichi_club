package com.jichi.subject.domain.service;

import com.jichi.subject.common.entity.PageResult;
import com.jichi.subject.domain.entity.SubjectInfoBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import com.jichi.subject.infra.basic.entity.SubjectInfo;

import java.util.List;

public interface SubjectInfoDomainService {

    Boolean insert(SubjectInfoBO subjectInfoBO);

    Boolean update(SubjectInfoBO subjectInfoBO);

    Boolean delete(SubjectInfoBO subjectInfoBO);

    PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO);

    SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO);
}
