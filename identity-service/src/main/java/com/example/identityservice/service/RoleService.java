package com.example.identityservice.service;


import com.example.identityservice.dto.request.RoleRequest;
import com.example.identityservice.dto.response.RoleResponse;

import java.util.List;


public interface RoleService {
    RoleResponse create(RoleRequest request);
    List<RoleResponse> getAllRoles();
    void delete(String roleId);
}
