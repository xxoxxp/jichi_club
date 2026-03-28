package com.jichi.subject.common.entity;

import lombok.Data;

import java.util.Collections;
import java.util.List;


@Data
/**
 * 分页
 */
public class PageResult<T> {
    private Integer start = 1;

    private Integer end = 0;

    private Integer pageNO = 1;

    private Integer pageSize = 20;

    private Integer total;//总数

    private Integer totalPage;

    private List<T> result = Collections.EMPTY_LIST;

    public void setRecords(List<T> result){
        this.result = result;
        if (result != null && result.size() > 0){
            setTotal(result.size());
        }
    }
    public void setTotal(Integer total){
        this.total = total;
        if (this.pageSize > 0){
            this.totalPage = (total/this.pageSize)+(total % this.pageSize == 0 ? 0:1);
        }else{
            this.totalPage = 0;
        }
        this.start = (this.pageSize > 0 ? (this.pageNO - 1)* this.pageSize : 0)+1;
        this.end = (this.start -1 + this.pageSize * (this.pageNO >0 ? 1:0));
    }
}
