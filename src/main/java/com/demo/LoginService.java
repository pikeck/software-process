package com.demo;

/**
 * 用户登录验证：极简业务类。
 * 输入：用户名 + 密码；输出：成功返回 Token，失败返回 null。
 * 凭证用类内部静态常量模拟数据库。
 */
public class LoginService {

    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "password123";

    public String login(String username, String password) {
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null;                                    // 对应 AC-3
        }
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            return "TOKEN-" + System.currentTimeMillis();    // 对应 AC-1
        }
        return null;                                        // 对应 AC-2 / AC-4
    }
}
