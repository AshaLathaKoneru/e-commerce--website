package com.example.demo.services;

import com.example.demo.models.permissions;

import java.util.List;

public interface permissionsservice {

    permissions createPermission(permissions permission);

    List<permissions> getAllPermissions();

    permissions getPermissionById(Integer id);

    permissions getPermissionByName(String permissionName);

    void deletePermission(Integer id);
}
