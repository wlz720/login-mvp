package com.demo;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户登录验证服务（极简业务载体）。
 *
 * 流程：非空校验 → 匹配预置合法凭证 → 成功返回模拟 Token，失败返回 null。
 * 凭证存放于类内部静态 Map（模拟数据库），便于后续以“变更凭证”方式走新 Story 流程。
 *
 * 对应验收标准：
 *   AC-1 正确用户名 + 正确密码 → 返回非空 Token 字符串
 *   AC-2 正确用户名 + 错误密码 → 返回 null
 *   AC-3 用户名或密码为空（null 或 ""）→ 返回 null
 *   AC-4 用户名不存在 → 返回 null
 */
public class LoginService {

    /** 模拟数据库：用户名 → 密码（static Map，变更凭证时在此维护） */
    private static final Map<String, String> CREDENTIALS = new HashMap<>();

    static {
        CREDENTIALS.put("admin", "password123");
    }

    /**
     * 登录验证。
     *
     * @param username 用户名
     * @param password 密码
     * @return 成功返回 "TOKEN-" 开头的模拟 Token；失败返回 null
     */
    public String login(String username, String password) {
        // AC-3：用户名或密码为空（null 或 ""）→ null
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }

        // AC-4：用户名不存在 → null
        String storedPass = CREDENTIALS.get(username);
        if (storedPass == null) {
            return null;
        }

        // 修复 #BUG-89：严格校验密码，错误密码不得颁发 Token；AC-1 凭证匹配 → Token，AC-2 密码错误 → null
        if (storedPass.equals(password)) {
            return "TOKEN-" + System.currentTimeMillis();
        }
        return null;
    }
}
