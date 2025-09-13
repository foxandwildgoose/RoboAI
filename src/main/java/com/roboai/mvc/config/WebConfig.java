
package com.roboai.mvc.config;

import com.roboai.mvc.web.RequestLoggingInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.concurrent.TimeUnit;

/**
 * =====================
 * 웹 MVC 전역 설정 클래스
 * =====================
 * 1) 인터셉터 등록: 모든 요청에 대해 감사로그를 남깁니다.
 * 2) 정적 리소스 매핑: /assets/** URL을 classpath:/static/site/assets/로 매핑합니다.
 * 3) 라우팅 포워딩: 루트(/)와 /roboai 요청을 /site/index.html 로 포워딩합니다.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final RequestLoggingInterceptor interceptor;

    @Autowired
    public WebConfig(RequestLoggingInterceptor interceptor) {
        this.interceptor = interceptor;
    }

    /** 모든 요청에 대해 RequestLoggingInterceptor 를 적용 */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(interceptor).addPathPatterns("/**");
    }

    /** 정적 리소스(HTML/CSS/JS/이미지 등) 경로 매핑 */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/assets/**")
                .addResourceLocations("classpath:/static/site/assets/")
                // 브라우저 캐시 제어(60초): 개발 단계에서는 짧게, 운영에서는 길게 조정 가능
                .setCacheControl(CacheControl.maxAge(60, TimeUnit.SECONDS).cachePublic())
                .resourceChain(true);

        registry.addResourceHandler("/favicon.ico")
                .addResourceLocations("classpath:/static/site/favicon.ico");
    }

    /** 특정 URL을 템플릿/정적 파일로 곧장 포워딩 */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // http://localhost:8080/ 로 접속 시 static/site/index.html 로 포워딩
        registry.addViewController("/").setViewName("forward:/site/index.html");
        // http://localhost:8080/roboai 도 동일 포워딩
        registry.addViewController("/roboai").setViewName("forward:/site/index.html");
    }
}
