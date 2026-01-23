package com.auto;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@SpringBootApplication
@ServletComponentScan
@EnableTransactionManagement
@MapperScan("com.auto.mapper")
public class AutoibDLMServiceServerApplication {
    public static void main(String[] args) {
        clearLocalStorage();
        SpringApplication.run(AutoibDLMServiceServerApplication.class, args);
        log.info("项目启动成功");
    }

    private static void clearLocalStorage() {
        // 使用JavaScript代码来清除localStorage中的userInfo元素
        String script = "window.localStorage.removeItem('userInfo');";
        // 使用SpringBoot的WebClient来执行JavaScript代码
//        WebClient.create().mutate().baseUrl("http://localhost:8080").build()
//                .post().uri("/executeScript")
//                .contentType(MediaType.TEXT_PLAIN)
//                .body(BodyInserters.fromValue(script))
//                .retrieve()
//                .bodyToMono(String.class)
//                .subscribe();
    }
}
