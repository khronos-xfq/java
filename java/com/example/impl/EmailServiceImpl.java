package com.example.impl;


import com.example.dto.EmailDTO;
import com.example.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * 邮件发送服务实现类
 */
@Service
public class EmailServiceImpl implements EmailService {

    /**
     * Spring 提供的邮件发送工具类
     */
    @Autowired
    private JavaMailSender javaMailSender;

    /**
     * 配置文件中的发件人邮箱（必须与前端传递的from一致，防止邮件伪造）
     */
    @Value("${spring.mail.username}")
    private String defaultFrom;

    @Override
    public void sendSimpleEmail(EmailDTO emailDTO) {
        if (!defaultFrom.equals(emailDTO.getFrom())) {
            throw new RuntimeException("发件人邮箱与系统配置不一致");
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(defaultFrom);
        message.setTo(emailDTO.getTo().split(","));
        message.setSubject("无主题"); // 无主题时设为默认值
        message.setText(emailDTO.getContent());

        javaMailSender.send(message);
    }
}