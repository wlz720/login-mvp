package com.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * LoginService 单元测试。
 *
 * 覆盖范围：AC-1 ~ AC-4 全部验收标准 + V1.1 缺陷修复后的防破坏回归断言。
 * 断言格式：assertEquals(预期, 实际)；空值断言使用 assertNotNull / assertNull。
 */
class LoginServiceTest {

    private final LoginService service = new LoginService();

    @Test
    @DisplayName("AC-1：正确用户名 + 正确密码 → 返回非空 Token")
    void testValidLogin() {
        String token = service.login("admin", "password123");
        assertNotNull(token, "合法凭证应返回 Token");
        assertTrue(token.startsWith("TOKEN-"), "Token 应以 TOKEN- 前缀开头");
    }

    @Test
    @DisplayName("AC-2：正确用户名 + 错误密码 → 返回 null")
    void testWrongPassword() {
        assertNull(service.login("admin", "wrongpass"), "密码错误应返回 null");
    }

    @Test
    @DisplayName("AC-3：用户名或密码为空（null 或 \"\"）→ 返回 null")
    void testEmptyInputs() {
        assertNull(service.login("", "password123"), "用户名为空串应返回 null");
        assertNull(service.login("admin", ""), "密码为空串应返回 null");
        assertNull(service.login(null, null), "均为 null 应返回 null");
    }

    @Test
    @DisplayName("AC-4：用户名不存在 → 返回 null")
    void testUserNotFound() {
        assertNull(service.login("unknown_user", "password123"), "不存在用户应返回 null");
    }

    @Test
    @DisplayName("V1.1 防破坏回归：错误凭证一律不得颁发 Token，且大小写敏感")
    void testRegressionGuards() {
        // 用户名大小写不同视为不同用户，不得绕过
        assertNull(service.login("Admin", "password123"), "大小写敏感，应返回 null");
        // 密码错误即使用户名正确也不得返回 Token
        String token = service.login("admin", "password123456");
        assertNull(token, "错误密码不得返回 Token");
        // 失败场景不得出现 TOKEN- 前缀的返回值
        assertNull(service.login("ghost", "123456"), "不存在用户应返回 null");
    }
}
