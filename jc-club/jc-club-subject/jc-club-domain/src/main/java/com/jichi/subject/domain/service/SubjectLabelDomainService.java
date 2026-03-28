package com.jichi.subject.domain.service;

import com.jichi.subject.domain.entity.SubjectCategoryBO;
import com.jichi.subject.domain.entity.SubjectLabelBO;
import com.jichi.subject.infra.basic.entity.SubjectLabel;

import java.util.List;

public interface SubjectLabelDomainService {

    Boolean insert(SubjectLabelBO subjectLabelBO);

    Boolean update(SubjectLabelBO subjectLabelBO);

    Boolean delete(SubjectLabelBO subjectLabelBO);

    List<SubjectLabelBO> queryLabelByCategoryId(SubjectLabelBO subjectLabelBO);
}
