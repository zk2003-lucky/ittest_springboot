/**
 * 菜单打开类型
 * inner:内部导航打开
 * outside:外部链接打开
 */
enum OpenWithEnum {
    INNER = "INNER",
    OUTSIDE = "OUTSIDE"
}
enum DictCodeEnum {
    SYS_ORDER_STATUS = "sys_order_status",
    SYS_BOOK_STATUS = "sys_book_status",
    SYS_GENERAL_STATUS = "sys_general_status",
    SYS_GENDER_TYPE = "sys_gender_type",
    SYS_DICT_TYPE = "sys_dict_type",
    SYS_RESULT_STATUS = "sys_result_status",
    SYS_LOG_BIZ = "sys_log_biz",
    SYS_MENU_STATUS = "sys_menu_status",
    SYS_OAUTH_CHANNEL = "sys_oauth_channel",
    SYS_SCOPE_TYPE = "sys_scope_type",
    SYS_UPLOAD_TASK_TYPE = "sys_upload_task_type",
    SYS_OSS_CHANNEL = "sys_oss_channel",
    SYS_NOTICE_PRIORITY = "sys_notice_priority",
    SYS_NOTICE_USER_SCOPE = "sys_notice_user_scope",
    SYS_NOTICE_TYPE = "sys_notice_type",
    SYS_NOTICE_STATUS = "sys_notice_status",
    SYS_EVALUATION_GARDE = "sys:evaluation:garde",

}

/**
 * 菜单类型
 * DIR：目录
 * MNU：菜单
 * BTN：按钮
 */
enum MenuTypeEnum {
    directory = 'DIR',
    menu = 'MNU',
    btn = 'BTN'
}
/**
 * 数据状态
 */
enum GeneralStatusEnum {
    ENABLE = 'ENABLE',
    DISABLE = 'DISABLE'
}
/**
 * 逻辑数据类型
 */
enum LogicalTypeEnum{
    y='Y',
    n='N'
}
enum ResultStatusEnum{
    SUCCESS='SUCCESS',
    FAIL='FAIL'
}
enum OrderStatusEnum{
    BORROWED='BORROWED',
    BORROWED_PENDING='BORROWED_PENDING',
    RETURN_PENDING='RETURN_PENDING',
    RETURN_CONFIRMED='RETURN_CONFIRMED'
}

export default {
    OpenWithEnum,
    DictCodeEnum,
    MenuTypeEnum,
    GeneralStatusEnum,
    LogicalTypeEnum,
    ResultStatusEnum,
    OrderStatusEnum
}