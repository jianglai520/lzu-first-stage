package com.xingyun.training.user.common.util;

/**
 * <p> @description 脱敏工具类。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
public final class MaskUtil {

    /** 手机号最小脱敏长度 */
    private static final int MIN_PHONE_LENGTH = 7;
    /** 保留前缀长度 */
    private static final int PREFIX_LENGTH = 3;
    /** 保留后缀长度 */
    private static final int SUFFIX_LENGTH = 4;
    /** 脱敏占位符 */
    private static final String MASK = "****";

    private MaskUtil() {
    }

    /**
     * 手机号脱敏：保留前 3 位和后 4 位。(字符串拼接的方式实现手机号脱敏)
     */
    public static String maskPhone(String phone) {
        // 前置校验
        if (phone == null || phone.length() < MIN_PHONE_LENGTH) {
            return phone;
        }
        // substring(0, PREFIX_LENGTH)前缀，MASK是掩码，substring(phone.length() - SUFFIX_LENGTH)是后缀
        return phone.substring(0, PREFIX_LENGTH) + MASK
                + phone.substring(phone.length() - SUFFIX_LENGTH);
    }
}
