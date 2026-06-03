package com.tencent.wxcloudrun.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/***
 * @title: WxPushController
 * @description 微信消息验证
 * @author: zxf
 * @version 1.0.0
 * @create: 2026/06/03 10:01
 **/

@RestController
@RequestMapping("/wxpush")
public class WxPushController {

    // 必须接收GET+POST，微信校验是POST请求
    @RequestMapping(method = {RequestMethod.GET, RequestMethod.POST})
    public String receivePush(@RequestBody(required = false) Map<String,Object> body) {
        // 处理平台校验：{"action":"CheckContainerPath"}
        if (body != null && "CheckContainerPath".equals(body.get("action"))) {
            return "success"; // 固定返回success字符串，不能返回JSON
        }
        // 正常业务消息处理
        return "success";
    }
}
