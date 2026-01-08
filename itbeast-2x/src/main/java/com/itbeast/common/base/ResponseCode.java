package com.itbeast.common.base;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/15
 */
@AllArgsConstructor
@Getter
public enum ResponseCode {
    SUCCESS(200,"操作成功"),
    DATA_PARAM_ERROR(400,"参数格式异常"),
    AUTHENTICATION_ERROR(401,"认证失败请重新登录"),
    TOKEN_EXP(402,"令牌过期，请换取新的令牌"),
    FORBIDDEN(403,"无权限访问"),
    CAPTCHA_ERROR(40001,"验证码输入错误，请重新输入"),
    ACCOUNT_DOES_NOT_EXIST(40002,"账号不存在，请注册后再登录"),
    ACCOUNT_DOES_DISABLE(40003,"账号已禁用，请联系管理员解锁"),
    PHONE_EXISTS_REGISTER_ERROR(40004,"该手机已经注册账号，请更直接登录"),
    ACCOUNT_EXISTS_REGISTER_ERROR(40004,"该账号已经注册账号，请更直接登录"),
    EMAIL_EXISTS_REGISTER_ERROR(40005,"该邮箱已已经注册账号，请更直接登录"),
    EMAIL_OR_PHONE_REGISTER_ERROR(40006,"请输入正确的手机/邮箱格式"),
    MENU_TYPE_ERROR(40007,"类型为目录/菜单上级类型必须为目录"),
    MENU_TYPE_BTN_ERROR(40008,"类型为按钮上级类型必须为菜单"),
    PHONE_VALID_ERROR(40009,"手机号格式不正确，请更换手机号"),
    EMAIL_VALID_ERROR(40010,"邮箱格式不正确，请更换邮箱"),
    DEPT_HAS_USER_ERROR(40011,"该部门下有用户，不能删除"),
    POST_CODE_EXISTS_ERROR(40012,"该岗位编码已经存在，请重新输入"),
    HAS_USER_ASSOCIATION(40013, "存在用户关联，不允许删除"),
    USER_PHONE_EXIST(40014,"手机号已经存在,请修改后提交"),
    PHONE_OR_EMAIL_EXIST(40015,"手机号或邮箱不能为空"),
    DICT_CODE_EXISTS_ERROR(40016,"该字典类型编码已经存在，请重新修改后重新提交"),
    SOCIAL_USER_DISABLE(40017,"该三方账号已被紧张登录，请联系管理员解禁"),
    USER_NAME_EXIST(40018,"用户名已经存在,请修改后提交"),
    UPLOAD_TASK_EXP(40019,"上传认为不存在，请重新上传"),
    UPLOAD_IMAGE_FORMAT_ERROR(40020, "请上传正确的图片格式(jpg|jpeg|png)"),
    OLD_PASSWORD_ERROR(40021,"旧密码输入错误，请重新输入"),
    USER_EMAIL_EXIST(40022,"邮箱已经存在,请修改后提交"),
    ACCOUNT_OR_PASSWORD_ERROR(40023,"账号或密码错误，请重试"),
    PERF_PROJECT_EXIST(40024,"该部门岗位绩效项目已存在"),
    POST_HAS_USER_ERROR(40011,"该职位下有用户，不能删除"),
    SYSTEM_ERROR(500,"系统异常,请稍后再试试"),
    OPERATION_ERROR(50001,"操作失败，请稍后再试"),
    OPERATION_FILE_ERROR(50002, "操作文件异常"),
    OSS_DOWNLOAD_ERROR(50003, "OSS服务器文件下载异常"),

    ;
    private final int code;
    private final String message;
}
