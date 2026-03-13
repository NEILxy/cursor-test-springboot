package com.neil.cursortestspringboot.config;

import com.neil.cursortestspringboot.filter.JwtFilter;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.Filter;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
public class ShiroConfig {

    @Bean
    public SecurityManager securityManager() {
        return new DefaultWebSecurityManager();
    }

    @Bean
    public ShiroFilterFactoryBean shiroFilter(SecurityManager securityManager) {
        ShiroFilterFactoryBean bean = new ShiroFilterFactoryBean();
        bean.setSecurityManager(securityManager);

        Map<String, Filter> filters = new LinkedHashMap<>();
        filters.put("jwt", new JwtFilter());
        bean.setFilters(filters);

        Map<String, String> filterRuleMap = new LinkedHashMap<>();
        filterRuleMap.put("/api/auth/login", "anon"); // 登录接口不拦截
        filterRuleMap.put("/**", "jwt");     // 其他接口都拦截

        bean.setFilterChainDefinitionMap(filterRuleMap);
        return bean;
    }
}
