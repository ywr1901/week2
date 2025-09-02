package com.example.project.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
  @TableId(type = IdType.AUTO)
  private Long id;
  private String username;
  private String password;
  private String email;  // 新增邮箱字段
    private LocalDateTime createTime;  // 新增创建时间
    private LocalDateTime updateTime;    // 新增更新时间
}
