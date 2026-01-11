package org.lunaspark_ij_java.infrastructure.config;

// Spring Boot 提供的註解，用來綁定 application.yml / application.properties 中的配置
import org.springframework.boot.context.properties.ConfigurationProperties;
// 標記為 Spring 的配置類
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// MongoDB 操作的核心工具類
import org.springframework.data.mongodb.core.MongoTemplate;
// MongoDB 的 Java 驅動
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

// Lombok 自動生成 getter 和 setter，避免手寫
import lombok.Getter;
import lombok.Setter;

/**
 * MongoDB 的配置類
 *
 * - 使用 @ConfigurationProperties(prefix = "datasource") 自動把
 *   application.yml / application.properties 中以 datasource 開頭的配置
 *   映射到這個類的欄位 (proto, host, user, password, database)。
 *
 * - 提供兩個 @Bean：
 *   1. mongoClient()：用配置拼接連線字串，創建 MongoClient。
 *   2. mongoTemplate()：使用上面創建的 MongoClient + database 名稱，生成 MongoTemplate，
 *      讓 Spring Data MongoDB 可以直接注入操作資料庫。
 */
@Configuration
@ConfigurationProperties(prefix = "datasource") // 綁定 datasource.* 屬性
@Getter
@Setter
public class MongoConfig {

    // application.yml 裡面的 datasource.proto
    private String proto;

    // application.yml 裡面的 datasource.host
    private String host;

    // application.yml 裡面的 datasource.user
    private String user;

    // application.yml 裡面的 datasource.password
    private String password;

    // application.yml 裡面的 datasource.database
    private String database;

    /**
     * 建立 MongoClient Bean
     * - 使用從配置檔讀取的 proto, user, password, host, database 拼接 MongoDB 連線字串
     * - MongoClients.create(uri) 建立連線
     */
    @Bean
    public MongoClient mongoClient() {
        String uri = String.format(
                "%s://%s:%s@%s/%s?retryWrites=true&w=majority",
                proto, user, password, host, database);
        return MongoClients.create(uri);
    }

    /**
     * 建立 MongoTemplate Bean
     * - 基於 MongoClient 與 database 建立 MongoTemplate
     * - 這是 Spring Data MongoDB 用來操作資料的核心類
     */
    @Bean
    public MongoTemplate mongoTemplate(MongoClient mongoClient) {
        return new MongoTemplate(mongoClient, database);
    }
}
