package com.art.steamaccountbook.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 分页结果封装类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    
    /**
     * 数据列表
     */
    private List<T> records;
    
    /**
     * 总记录数
     */
    private Long total;
    
    /**
     * 当前页码
     */
    private Integer current;
    
    /**
     * 每页大小
     */
    private Integer size;
    
    /**
     * 总页数
     */
    private Long pages;
    
    /**
     * 是否有下一页
     */
    private Boolean hasNext;
    
    /**
     * 是否有上一页
     */
    private Boolean hasPrevious;
    
    /**
     * 成功返回
     */
    public static <T> PageResult<T> success(List<T> records, Long total, Integer current, Integer size) {
        Long pages = (total + size - 1) / size;
        return PageResult.<T>builder()
            .records(records)
            .total(total)
            .current(current)
            .size(size)
            .pages(pages)
            .hasNext(current < pages)
            .hasPrevious(current > 1)
            .build();
    }
}