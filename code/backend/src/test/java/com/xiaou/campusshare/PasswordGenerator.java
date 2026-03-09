package com.xiaou.campusshare;

import cn.hutool.crypto.digest.BCrypt;

/**
 * 密码生成工具
 * 用于生成BCrypt加密后的密码
 */
public class PasswordGenerator {
    public static void main(String[] args) {
        // 默认密码：123456
        String password = "123456";
        if (args.length > 0) {
            password = args[0];
        }
        
        String hashedPassword = BCrypt.hashpw(password);
        System.out.println("原密码: " + password);
        System.out.println("加密后的密码: " + hashedPassword);
        System.out.println("\nSQL更新语句:");
        System.out.println("UPDATE user SET password = '" + hashedPassword + "' WHERE username = 'admin';");
    }
}






