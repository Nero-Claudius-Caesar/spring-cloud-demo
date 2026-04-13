package cn.nero.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/12
 */
@Slf4j
@RestController
public class RateLimitController {

    @GetMapping("/rateLimit/byUrl")
    public String byUrl()
    {
        return "按rest地址限流测试OK";
    }

    @GetMapping("/rateLimit/byResource")
    @SentinelResource(value = "byResource", blockHandler = "blockHandler")
    public String byResource () {
        return "按资源限流";
    }

    public String blockHandler (BlockException blockException) {
        return "您的访问频率过快，请稍后再试";
    }

    @GetMapping("/rateLimit/doAction/{p1}")
    @SentinelResource(value = "doAction", blockHandler = "doActionBlockHandler", fallback = "doActionFallback")
    public String doAction (@PathVariable("p1") Integer p1) {
        if (p1 == 0) {
            throw new RuntimeException("p1不能为0");
        }
        return "doAction";
    }

    public String doActionBlockHandler (@PathVariable("p1") Integer p1, BlockException blockException) {
        log.error("被限流了: {}", blockException);
        return "Sentinel 限流";
    }

    public String doActionFallback (@PathVariable("p1") Integer p1, Throwable e) {
        log.error("程序出错: {}", e);
        return "程序逻辑异常:" + e.getMessage();
    }

    @GetMapping("/testHotKey")
    @SentinelResource(value = "testHotKey", blockHandler = "testHostKeyBlockHandler")
    public String testHotKey (@RequestParam(value = "p1", required = false) String p1, @RequestParam(value = "p2", required = false) String p2) {
        return "------testHotKey";
    }

    public String testHostKeyBlockHandler(String p1, String p2, BlockException blockException) {
        return "------testHostKeyBlockHandler";
    }



}

