package io.shadow.auth.api;

import io.shadow.auth.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class ManagementController {

    @GetMapping("/dashboard")
    public ApiResponse accessAdminDashboard() {
        return new ApiResponse("success", "Admin access granted");
    }
}
