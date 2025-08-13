package com.vx.common.feign;

import com.vx.common.util.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户服务 Feign 接口
 */
@FeignClient(value = "vx-user")
public interface UserFeignClient {
    @GetMapping("/user/{id}")
    R<Object> getUserById(@PathVariable Long id);
}