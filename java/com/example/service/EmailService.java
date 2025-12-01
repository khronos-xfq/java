package com.example.service;



import com.example.dto.EmailDTO;

/**
 * 邮件发送服务接口
 */
public interface EmailService {

    /**
     * 发送简单文本邮件（支持发件人=收件人）
     * @param emailDTO 邮件参数
     */
    void sendSimpleEmail(EmailDTO emailDTO);
}