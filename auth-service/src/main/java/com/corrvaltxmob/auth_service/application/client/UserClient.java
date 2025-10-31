package com.corrvaltxmob.auth_service.application.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.corrvaltxmob.auth_service.application.dto.UserCredentialsDTO;

@FeignClient(name = "user-service", url = "${app.user-service.base-url}")
public interface UserClient {
    // Requiere que user-service exponga GET /internal/users/credentials?email=...
    @GetMapping("/internal/users/credentials")
    UserCredentialsDTO findCredentialsByEmail(@RequestParam("email") String email);
}
