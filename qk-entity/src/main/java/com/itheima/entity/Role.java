package com.itheima.entity;
import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Role {
    private Integer id;
    private String name;
    // 权限标签
    private String label;
    // 备注
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

