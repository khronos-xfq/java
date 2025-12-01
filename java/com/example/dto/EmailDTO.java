package com.example.dto;

import javax.validation.constraints.NotBlank;

public class EmailDTO {
    @NotBlank(message = "发件人邮箱不能为空")
    private String from;

    @NotBlank(message = "收件人邮箱不能为空")
    private String to;

    @NotBlank(message = "邮件内容不能为空")
    private String content;

    // getter/setter（仅保留from、to、content）
    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}