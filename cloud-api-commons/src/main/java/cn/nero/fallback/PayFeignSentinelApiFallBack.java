package cn.nero.fallback;

import cn.nero.apis.PayFeignSentinelApi;
import cn.nero.global.GlobalResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/12
 */
@Component
public class PayFeignSentinelApiFallBack implements PayFeignSentinelApi {

    @Override
    public GlobalResponse getPayByOrderNo(@PathVariable("orderNo") String orderNo) {
        return GlobalResponse.failure(500, "服务异常，请稍后再试。");
    }

}
