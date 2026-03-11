package com.knowledge.back.entity;

import javax.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "knowledge_role")
public class Role {

    @Id
    @Column(nullable = false, length = 50)
    private String id;

    @Column(nullable = false, length = 50)
    private String rolename;

    @Column(nullable = false)
    private Boolean enable = true;

    @Column(nullable = false)
    private Boolean isdelete = false;

    @Column(name = "create_time", updatable = false)
    private LocalDateTime createTime;

    @Column(name = "update_time")
    private LocalDateTime updateTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}
