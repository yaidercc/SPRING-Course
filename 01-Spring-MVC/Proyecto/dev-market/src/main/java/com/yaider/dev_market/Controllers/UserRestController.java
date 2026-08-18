package com.yaider.dev_market.Controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users/api")
public class UserRestController {

    @Value("${config.allowedFrontPorts}")
    private List<String> allowedPorts;

    @Value("#{${config.operation}}")
    private Long operation;

    @Autowired
    private Environment env;

    @GetMapping("requestInfo")
    public Map<String, String> requestInfo(HttpServletRequest http){
        System.out.println(http.getRequestURL());
        System.out.println(http.getMethod());

        HashMap<String, String> requestInfo = new HashMap<>();
        requestInfo.put("url", String.valueOf(http.getRequestURL()));
        requestInfo.put("metodo", String.valueOf(http.getMethod()));
        return requestInfo;
    }

    @GetMapping("envInfo")
    public Map<String, Object> environmentInfo(){

        HashMap<String, Object> requestInfo = new HashMap<>();
        requestInfo.put("allowedPorts", allowedPorts);
        requestInfo.put("operation", operation);
        requestInfo.put("message", env.getProperty("config.welcomeMessage"));
        return requestInfo;
    }
}
