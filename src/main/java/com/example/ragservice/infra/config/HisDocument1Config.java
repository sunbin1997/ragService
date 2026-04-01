package com.example.ragservice.infra.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "knowledgebase.his1")
public class HisDocument1Config {
    private String staticKey;
    private String tokenUrl;
    private String recallUrl;
    private String sceneCode;
    private String appId;
    private int topN;
    private String authType; // 认证方式：dynamic-token
    private String tokenRequestMethod; // 获取动态密钥的请求方法：GET/POST
    private String tokenHeaderName; // 静态密钥的请求头名称
    private String authHeaderName; // 动态密钥的请求头名称

    public String getStaticKey() {
        return staticKey;
    }

    public void setStaticKey(String staticKey) {
        this.staticKey = staticKey;
    }

    public String getTokenUrl() {
        return tokenUrl;
    }

    public void setTokenUrl(String tokenUrl) {
        this.tokenUrl = tokenUrl;
    }

    public String getRecallUrl() {
        return recallUrl;
    }

    public void setRecallUrl(String recallUrl) {
        this.recallUrl = recallUrl;
    }

    public String getSceneCode() {
        return sceneCode;
    }

    public void setSceneCode(String sceneCode) {
        this.sceneCode = sceneCode;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public int getTopN() {
        return topN;
    }

    public void setTopN(int topN) {
        this.topN = topN;
    }

    public String getAuthType() {
        return authType;
    }

    public void setAuthType(String authType) {
        this.authType = authType;
    }

    public String getTokenRequestMethod() {
        return tokenRequestMethod;
    }

    public void setTokenRequestMethod(String tokenRequestMethod) {
        this.tokenRequestMethod = tokenRequestMethod;
    }

    public String getTokenHeaderName() {
        return tokenHeaderName;
    }

    public void setTokenHeaderName(String tokenHeaderName) {
        this.tokenHeaderName = tokenHeaderName;
    }

    public String getAuthHeaderName() {
        return authHeaderName;
    }

    public void setAuthHeaderName(String authHeaderName) {
        this.authHeaderName = authHeaderName;
    }
}