package io.shadow.auth.api;

import io.shadow.auth.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public")
public class OpenEndpointController {
    
    @GetMapping("/hello")
    public ApiResponse publicHello() {
        return new ApiResponse("success", "This is a public endpoint");
    }
}
