package cn.nero.controller;

import cn.hutool.core.util.IdUtil;
import cn.nero.domain.Pay;
import cn.nero.serivce.PayService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Enumeration;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/11
 */
@Slf4j
@RestController
public class PayGatewayController {

    @Resource
    private PayService payService;

    @GetMapping(value = "/pay/gateway/get/{id}")
    public Pay getById(@PathVariable("id") Integer id){
        return payService.getById(id);
    }

    @GetMapping(value = "/pay/gateway/info")
    public String getGatewayInfo()
    {
        return "gateway info test：" + IdUtil.simpleUUID();
    }

    @GetMapping("/gateway/filter/requestHeader")
    public void gatewayFilter (HttpServletRequest request) {
        Enumeration<String> headerNames = request.getHeaderNames();
        log.info("============ header names ===============");
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            log.info("{} : {}", headerName, request.getHeader(headerName));
        }
        log.info("============ header end ===============");

        log.info("============ param list ===============");

        Enumeration<String> parameterNames = request.getParameterNames();
        while (parameterNames.hasMoreElements()) {
            String paramName = parameterNames.nextElement();
            String parameter = request.getParameter(paramName);
            log.info("{} : {}", paramName, parameter);
        }

        log.info("============ param end ===============");

    }

}
