package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 单元测试：V1.0 的 4 个用例逐一对应 AC-1～AC-4；
 * V1.1 增加防暴力破解的 4 个用例（AC-5～AC-7）。
 */
class LoginServiceTest {

    private final LoginService service = new LoginService();

    @BeforeEach
    void resetFailureState() {
        LoginService.resetForTest();
    }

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

    @Test
    @DisplayName("AC-5 连续 4 次失败未达阈值，第 5 次输入正确密码仍可登录")
    void testFourFailuresDoNotLock() {
        for (int i = 0; i < 4; i++) {
            assertNull(service.login("admin", "wrongpass"));
        }
        assertNotNull(service.login("admin", "password123"));
    }

    @Test
    @DisplayName("AC-5 第 5 次失败后锁定，正确密码也返回 null")
    void testFifthFailureLocks() {
        for (int i = 0; i < 5; i++) {
            assertNull(service.login("admin", "wrongpass"));
        }
        assertNull(service.login("admin", "password123"));
    }

    @Test
    @DisplayName("AC-6 锁定期内即使密码正确仍返回 null")
    void testLockedRejectsCorrectPassword() {
        for (int i = 0; i < 5; i++) {
            service.login("admin", "wrongpass");
        }
        assertNull(service.login("admin", "password123"));
        assertNull(service.login("admin", "password123"));
    }

    @Test
    @DisplayName("AC-7 成功登录后失败次数清零")
    void testSuccessResetsFailureCount() {
        for (int i = 0; i < 4; i++) {
            assertNull(service.login("admin", "wrongpass"));
        }
        assertNotNull(service.login("admin", "password123"));
        for (int i = 0; i < 4; i++) {
            assertNull(service.login("admin", "wrongpass"));
        }
        assertNotNull(service.login("admin", "password123"));
    }
}
