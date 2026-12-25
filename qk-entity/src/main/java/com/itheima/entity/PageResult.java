package com.itheima.entity;

import java.util.List;

/**
 * 分页查询的对象,代表一个页面的数据结果
 * @param <T>
 */
public class PageResult<T> {
    private long total;
    private List<T> rows;
}
