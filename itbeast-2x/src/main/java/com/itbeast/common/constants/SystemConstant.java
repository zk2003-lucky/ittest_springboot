package com.itbeast.common.constants;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/16
 */
public class SystemConstant {
    /**
     * 令牌前缀
     */
    public static final String TOKEN_PREFIX = "Bearer ";


    /**
     * token 权鉴key
     */
    public static final String ACCESS_TOKEN="Authorization";

    /**
     * 图文验证码过期时间
     */
    public static final Long CAPTCHA_EXP=5L;

    /**
     * 默认操作人
     */
    public static final String NOT_LOGIN_USERNAME="访客";

    //OTP验证码过期时间
    public static final Long OTP_EXP=5L;

    /**
     * 数据字典缓存过期时间
     */
    public static final Long DICT_TYPE_ALL_EXP=12L;


    /**
     * 默认顶级目录name
     */
    public static final String DEFAULT_NAME="默认顶级目录";
    /**
     * 默认顶级目录 id
     */
    public static final Long DEFAULT_ID=0L;


    /**
     * 默认密码
     */
    public static final String DEFAULT_PASSWORD="a123456";



    /**
     * 数据权限当-没有指定菜单的时候默认使用这个id
     */
    public static final String DATA_SCOPE_ALL_MENU_ID="data-scope-all-menu-id";

    /**
     * 当前菜单Id
     */
    public static final String CURRENT_MENU_ID="MenuId";


    /**
     * 文件预览路径
     */
    public static final String PREVIEW_URL="/msl-api/oss/file/preview";

    /**
     * 分批写入的阈值
     */
    public static final int PAGE_CURRENT = 50000;

    /**
     * jwt 唯一标识
     */
    public static final String JWT_UID="jwt_uid";
}
