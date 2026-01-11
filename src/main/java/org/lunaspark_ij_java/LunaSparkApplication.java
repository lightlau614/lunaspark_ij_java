package org.lunaspark_ij_java;

// Spring Boot 啟動入口類別，負責啟動 Spring 應用程式
import org.springframework.boot.SpringApplication;

// 提供 Spring Boot 自動配置與組態掃描功能
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 用來啟用 @ConfigurationProperties 標註的類別，將 application.yml / properties 綁定到 Bean
import org.springframework.boot.context.properties.EnableConfigurationProperties;

// 標記方法為 Spring Bean，讓 Spring 容器管理並注入
import org.springframework.context.annotation.Bean;

// ModelMapper - 用於 DTO 與 Entity 之間的自動轉換，常用於簡化資料物件映射
import org.modelmapper.ModelMapper;

// 自訂配置類，處理 MongoDB 連線與 MongoTemplate Bean
import org.lunaspark_ij_java.infrastructure.config.MongoConfig;
//import org.lunaspark_ij_java.infrastructure.config.MySQLConfig;
// 自訂配置類，綁定 Stripe 的 secret 與 charge 收費相關設定
import org.lunaspark_ij_java.infrastructure.config.StripeProperties;

// 自訂配置類，綁定 Supabase 的 URL、API key、Service Role key、JWT secret 等設定
import org.lunaspark_ij_java.infrastructure.config.SupabaseProperties;


/**
 * LightApplication - Spring Boot 應用程式的主入口
 *
 * @SpringBootApplication
 *   = @Configuration + @EnableAutoConfiguration + @ComponentScan
 *
 * @EnableConfigurationProperties
 *   啟用指定的配置類，讓 application.yml 中的設定值自動綁定到對應的 Java Bean
 */
@SpringBootApplication
@EnableConfigurationProperties({
        SupabaseProperties.class, // Supabase Settings
        StripeProperties.class,   // Stripe Settings
        MongoConfig.class,        // MongoDB Settings
//        MySQLConfig.class         // MySQL Settings
})
public class LunaSparkApplication {

    /**
     * 主方法 - 啟動 Spring Boot 應用程式
     */
    public static void main(String[] args) {
        SpringApplication.run(LunaSparkApplication.class, args);
    }

    /**
     * 建立 ModelMapper Bean
     * 用於 DTO <-> Entity 之間的自動屬性映射，避免手動 set/get
     */
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
