package com.jingdianjichi.auth.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 角色权限关联表(AuthRolePermission)DTO
 *
 * @author makejava
 * @since 2024-12-20 14:16:48
 */
@Data
public class AuthRolePermissionDTO implements Serializable {
    private static final long serialVersionUID = 979034773417334589L;
    
    private Long id;

    /**
     * 角色id
     */
    private Long roleId;


    /**
     * 权限id列表
     */
    private List<Long> permissionList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public List<Long> getPermissionList() {
        return permissionList;
    }

    public void setPermissionList(List<Long> permissionList) {
        this.permissionList = permissionList;
    }
}

