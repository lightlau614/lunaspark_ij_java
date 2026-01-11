package org.lunaspark_ij_java.infrastructure.config;

// Spring Boot 提供的註解，用來綁定 application.yml / properties 的設定值到 Java Bean
import org.springframework.boot.context.properties.ConfigurationProperties;

// Spring 的標準註解，標記為組態類別，會被 Spring 容器管理
import org.springframework.context.annotation.Configuration;

// Lombok 自動產生 getter/setter，避免手動撰寫樣板程式碼
import lombok.Getter;
import lombok.Setter;

/**
 * StripeProperties - 用來綁定 application.yml / application.properties 裡的 stripe.* 配置
 *
 * 範例：
 * stripe:
 *   secret: sk_test_xxxxx
 *   charge:
 *     enable: true
 *     handlingRate: 0.05
 *     freeCurrency: USD
 *     free: 100
 */
@Configuration // 讓 Spring 掃描並建立 Bean
@ConfigurationProperties(prefix = "stripe") // 綁定配置前綴 stripe.*
@Getter
@Setter // Lombok 自動產生 getter/setter
public class StripeProperties {

    /** Stripe API 的 secret key */
    private String secret;

    /** Charge 設定 */
    private Charge charge = new Charge();

    /**
     * 內部靜態類別 - 處理收費相關配置
     */
    @Getter
    @Setter
    public static class Charge {
        /** 是否啟用收費功能 */
        private boolean enable;

        /** 處理費率，例如 0.05 表示 5% */
        private double handlingRate;

        /** 免費額度適用的貨幣 */
        private String freeCurrency;

        /** 免費額度金額 */
        private double free;
    }
}
