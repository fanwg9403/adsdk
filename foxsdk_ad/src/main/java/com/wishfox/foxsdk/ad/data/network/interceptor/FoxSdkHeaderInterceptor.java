package com.wishfox.foxsdk.ad.data.network.interceptor;

import com.wishfox.foxsdk.ad.core.FoxSdkConfig;

import java.util.Locale;

/**
 * 主要功能:
 *
 * @Description:
 * @author: 范为广
 * @date: 2025年12月26日 15:55
 */
public class FoxSdkHeaderInterceptor implements okhttp3.Interceptor {

    private final FoxSdkConfig config;

    public FoxSdkHeaderInterceptor(FoxSdkConfig config) {
        this.config = config;
    }

    @Override
    public okhttp3.Response intercept(Chain chain) throws java.io.IOException {
        okhttp3.Request original = chain.request();

        // 使用配置信息
        okhttp3.Request.Builder requestBuilder = original.newBuilder()
                .header("Lang", Locale.getDefault().getLanguage() == "zh" ? "zh_CN" : "en_US")
                .header("Content-Type", "multipart/form-data")
                .header("Platform", "android")
                .header("SysSource", "wishfoxSdk")
                .header("Platform-Type", "USER")
                .header("AppId", config.getAppId())
                .header("ChannelId", config.getChannelId())
                .header("Version", "1.5.5");

        return chain.proceed(requestBuilder.method(original.method(), original.body()).build());
    }
}
