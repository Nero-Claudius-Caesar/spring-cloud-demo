package cn.nero.apis;

import cn.nero.global.GlobalResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/13
 */
@FeignClient(value = "seata-storage-service")
public interface StorageFeignApi {

    @PostMapping("/storage/decrease")
    GlobalResponse decrease(@RequestParam("productId") Long productId, @RequestParam("count") Integer count);

}
