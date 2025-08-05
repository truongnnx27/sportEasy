package com.example.identityservice.service;



import com.example.identityservice.dto.request.PermissionRequest;
import com.example.identityservice.dto.response.PermissionResponse;

import java.util.List;

public interface PermissionService {

    PermissionResponse create (PermissionRequest request);
    List<PermissionResponse> getAllPermissions();
    void deletePermission (String permission);
}
