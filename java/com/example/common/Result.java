package com.example.common;

/**
 * 统一响应结果类（已新增无参数 error 方法）
 */
public class Result<T> {
    private String code;
    private String msg;
    private T data;

    // 成功方法（不变）
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setCode("0");
        result.setMsg("成功");
        return result;
    }

    public static <T> Result<T> result(String code, String msg, T data) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success(T data) {
        return result("0", "成功", data);
    }

    // 新增：无参数 error 方法（默认错误码 -1，错误信息 "操作失败"）
    public static <T> Result<T> error() {
        Result<T> result = new Result<>();
        result.setCode("-1");
        result.setMsg("操作失败");
        return result;
    }

    // 原有：单参数（错误信息）
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode("-1");
        result.setMsg(msg);
        return result;
    }

    // 原有：双参数（错误码+错误信息）
    public static <T> Result<T> error(String code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    // getter 和 setter（不变）
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}