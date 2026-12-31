package com.demo;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户登录验证：极简业务类。
 * 输入：用户名 + 密码；输出：成功返回 Token，失败返回 null。
 * 凭证用类内部静态常量模拟数据库。
 * V1.1 新增防暴力破解：同一用户名连续 5 次失败锁定 15 分钟（static Map）。
 */
public class LoginService {

    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "password123";
    static final int MAX_FAILED_ATTEMPTS = 5;
    static final long LOCK_MILLIS = 15L * 60 * 1000;

    private static final Map<String, Integer> FAIL_COUNTS = new HashMap<>();
    private static final Map<String, Long> LOCKED_UNTIL = new HashMap<>();

    public String login(String username, String password) {
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null;                                    // 对应 AC-3
        }
        long now = System.currentTimeMillis();
        if (isLocked(username, now)) {
            return null;                                    // 对应 AC-6
        }
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            FAIL_COUNTS.remove(username);                   // 对应 AC-7：成功清零
            LOCKED_UNTIL.remove(username);
            return "TOKEN-" + now;                          // 对应 AC-1
        }
        int count = FAIL_COUNTS.getOrDefault(username, 0) + 1;
        if (count >= MAX_FAILED_ATTEMPTS) {
            LOCKED_UNTIL.put(username, now + LOCK_MILLIS);  // 对应 AC-5：锁定 15 分钟
            FAIL_COUNTS.remove(username);
        } else {
            FAIL_COUNTS.put(username, count);
        }
        return null;                                        // 对应 AC-2 / AC-4
    }

    private boolean isLocked(String username, long now) {
        Long until = LOCKED_UNTIL.get(username);
        if (until == null) {
            return false;
        }
        if (now < until) {
            return true;
        }
        LOCKED_UNTIL.remove(username);
        FAIL_COUNTS.remove(username);
        return false;
    }

    /** 仅用于测试：清空静态状态。 */
    static void resetForTest() {
        FAIL_COUNTS.clear();
        LOCKED_UNTIL.clear();
    }
}
