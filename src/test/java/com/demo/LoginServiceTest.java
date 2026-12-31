package com.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * V1.0 单元测试：4 个用例逐一对应 4 条验收标准。
 */
class LoginServiceTest {

    private final LoginService service = new LoginService();

    @Test
    @DisplayName("AC-1 正确账号密码返回非空 Token")
    void testValidLogin() {
        String token = service.login("admin", "password123");
        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-"));
    }

    @Test
    @DisplayName("AC-2 密码错误返回 null")
    void testWrongPassword() {
        assertNull(service.login("admin", "wrongpass"));
    }

    @Test
    @DisplayName("AC-3 用户名或密码为空返回 null")
    void testEmptyInputs() {
        assertNull(service.login("", "password123"));
        assertNull(service.login(null, null));
        assertNull(service.login("admin", null));
    }

    @Test
    @DisplayName("AC-4 用户不存在返回 null")
    void testUserNotFound() {
        assertNull(service.login("unknown_user", "password123"));
    }
}
