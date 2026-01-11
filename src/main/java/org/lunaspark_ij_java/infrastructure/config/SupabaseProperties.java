package org.lunaspark_ij_java.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
// ✅ 用來綁定 application.yml 或 application.properties 的屬性到 Java 物件

import org.springframework.context.annotation.Configuration;
// ✅ 標示為 Spring 的組態類別 (會被 Spring IoC 容器管理)

import org.springframework.beans.factory.annotation.Value;
// ✅ 直接從 application.yml / application.properties 讀取值注入 (field-level injection)

/**
 * ✅ Supabase 設定檔封裝類別
 *
 * 這個類別會從 application.yml (或 application.properties) 中讀取 supabase 的設定，
 * 並提供 getter/setter 讓其他 service 使用。
 */
@Configuration
@ConfigurationProperties(prefix = "supabase")
// prefix = "supabase" → 對應 application.yml 裡的 supabase.*
public class SupabaseProperties {

    @Value("${supabase.url}")
    private String url; // Supabase 專案的 URL (REST API endpoint)

    @Value("${supabase.key}")
    private String key; // Supabase anon key (用於 client 端)

    @Value("${supabase.service_role_key}")
    private String serviceRoleKey; // Supabase Service Role Key (具備 DB 管理權限，僅伺服器端使用)

    @Value("${supabase.jwt_secret}")
    private String jwtSecret; // JWT 簽署密鑰 (用來驗證 token)

    // --- Getter & Setter ---
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getServiceRoleKey() {
        return serviceRoleKey;
    }

    public void setServiceRoleKey(String serviceRoleKey) {
        this.serviceRoleKey = serviceRoleKey;
    }

    public String getJwtSecret() {
        return jwtSecret;
    }

    public void setJwtSecret(String jwtSecret) {
        this.jwtSecret = jwtSecret;
    }
}
