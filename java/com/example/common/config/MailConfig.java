package com.example.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

/**
 * 邮件配置类（手动创建JavaMailSender Bean，解决自动配置失败问题）
 */
@Configuration
public class MailConfig {

    // 从配置文件读取邮件配置
    @Value("${spring.mail.host}")
    private String host;

    @Value("${spring.mail.username}")
    private String username;

    @Value("${spring.mail.password}")
    private String password;

    @Value("${spring.mail.port}")
    private Integer port;

    @Value("${spring.mail.default-encoding}")
    private String defaultEncoding;

    @Bean
    public JavaMailSender javaMailSender() {
        // 创建JavaMailSender实例（Spring邮件发送核心类）
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        // 基础配置
        mailSender.setHost(host);
        mailSender.setUsername(username);
        mailSender.setPassword(password);
        mailSender.setPort(port);
        mailSender.setDefaultEncoding(defaultEncoding);

        // 额外属性配置（适配QQ邮箱）
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", "true"); // 开启认证
        props.put("mail.smtp.starttls.enable", "true"); // 开启TLS加密
        props.put("mail.transport.protocol", "smtp"); // 邮件协议（固定smtp）
        props.put("mail.debug", "false"); // 关闭调试

        return mailSender;
    }
}