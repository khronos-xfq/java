package com.example.controller;

import com.example.common.Result;
import com.example.dto.EmailDTO;
import com.example.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 邮件发送Controller
 */
@RestController
@RequestMapping("/email")
@Validated
public class EmailController {

    @Autowired
    private EmailService emailService;

    /**
     * 发送邮件接口
     * @param emailDTO 邮件参数
     * @return 响应结果
     */
    @PostMapping("/send")
    public Result<?> sendEmail(@Valid @RequestBody EmailDTO emailDTO) {
        try {
            emailService.sendSimpleEmail(emailDTO);
            return Result.success();
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("邮件发送失败：" + e.getMessage());
        }
    }
}