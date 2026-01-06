# WishFoxAdSdk 🦊
一个基于 MVI 架构模式，使用 rxjava + Retrofit + OkHttp 构建的现代化 Android SDK 开发框架。

## 📖 简介
FoxSdk 提供了完整的网络请求、状态管理、UI基类和生命周期安全的功能封装，帮助开发者快速构建高质量的 Android 应用。

## 🏗️ 项目架构
### MVI 架构图
```test
View (Activity/Fragment) → Intent → ViewModel → Repository → Network
       ↑                      ↓
       ←── ViewState ←──←──←──┘
```

### 项目结构
```test
FoxAdSdk (入口类)
├── FoxAdManager (广告管理器接口)
├── FoxAdNative (广告请求接口)
├── 广告对象体系
│   ├── FoxBaseAd (基类)
│   ├── FoxFeedAd (信息流广告)
│   ├── FoxBannerAd (横幅广告)
│   ├── FoxInterstitialAd (插屏广告)
│   ├── FoxRewardVideoAd (激励视频广告)
│   ├── FoxSplashAd (开屏广告)
│   └── FoxNativeAd (原生广告)
├── 监听器体系
│   ├── AdLoadListener (加载监听)
│   ├── AdRenderListener (渲染监听)
│   ├── AdInteractionListener (交互监听)
│   ├── VideoAdListener (视频监听)
│   ├── DownloadListener (下载监听)
│   └── DislikeCallback (不喜欢回调)
└── 内部系统 (黑盒)
│   ├── InternalAdManager (内部广告管理)
│   ├── InternalNetworkManager (网络管理)
│   ├── InternalReportManager (上报管理)
│   └── InternalEventTracker (事件追踪)
├── TrackerManager (埋点管理器)
│   ├── DataCollector (数据采集器)
│   ├── EventTracker (事件追踪器)
│   ├── ReportManager (上报管理器)
│   └── StorageManager (存储管理器)
└── NetworkManager (网络管理器)
```

## 📋 命名规范
### 1. 文件命名规则
#### 公共基础类（前缀：FoxSdk）
- 网络框架类：`FoxSdkNetworkExecutor.kt`、`FoxSdkBaseRepository.kt`
- UI基类：`FoxSdkBaseMviActivity.kt`、`FoxSdkBaseMviFragment.kt`
- 核心工具类：`FoxSdkLogger.kt`、`FoxSdkExtensions.kt`

#### 业务相关类（前缀：FS）
- 数据模型：`FSUser.kt`、`FSUserProfile.kt`
- ViewModel：`FSUserListViewModel.kt`
- ViewState：`FSUserListViewState.kt`
- Intent：`FSUserListIntent.kt`
- Activity/Fragment：`FSUserListActivity.kt`、`FSUserProfileFragment.kt`
- Repository：`FSUserRepository.kt`

### 2. 资源文件命名规则
#### 布局文件（前缀：fs_）
    fs_activity_user_list.xml
    fs_fragment_user_profile.xml  
    fs_dialog_loading.xml
    fs_item_user.xml

#### 控件ID（前缀：fs_）
     <TextView
        android:id="@+id/fs_tv_user_name"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
        
    <ProgressBar
        android:id="@+id/fs_progress_bar"
         android:layout_width="wrap_content"
         android:layout_height="wrap_content" />

#### 图片资源（前缀：fs_）
    fs_icon_test_bg.webp

#### 颜色资源（前缀：fs_）
    <color name="fs_color_333333">#333333</color>
    <color name="fs_color_212121">#212121</color>

### 3. 代码中的命名规范
#### Repository 使用方法
```kotlin
class FSUserRepository : FoxSdkBaseRepository() {

    private val apiService: FoxSdkApiService by lazy {
        FoxSdkRetrofitManager.getApiService()
    }

    /**
     * 获取用户信息
     */
    suspend fun getUserProfile(): FoxSdkNetworkResult<FSUserProfile> {
        return executeCall {
            apiService.getUserProfile()
        }
    }

    /**
     * 获取用户信息（带缓存）
     */
    suspend fun getUserProfileWithCache(
        userId: String,
        forceRefresh: Boolean = false
    ): FoxSdkNetworkResult<FSUserProfile> {
        return executeCachedCall(
            cacheKey = "user_$userId",
            shouldRefresh = forceRefresh,
            cacheProvider = { key -> userCache[key] },
            networkCall = { apiService.getUserProfile() },
            cacheUpdater = { key, data -> userCache[key] = data }
        )
    }
}
```

### 限制
原则上，尽量不用第三方库，目前SDK中已集成常用库，若需要增加第三方库的使用，必须向组长申请。

### 混淆配置
项目已配置完整的混淆规则，确保以下内容不被混淆：
●所有 FoxSdk 和 FS 前缀的类
●MVI 架构相关类（ViewModel、ViewState、Intent）
●网络框架相关类
●数据模型类
●UI 基类和自定义 View

## 🛠️ 开发注意事项
### 1. 严格的目录结构
●所有文件必须按照项目结构放置在指定目录
●不允许在错误的目录中创建文件
●新增模块时需先创建对应的目录结构

### 2. 命名规范检查
在提交代码前检查：
```bash
# 检查是否有不符合命名规范的文件
find . -name "*.kt" | grep -v "FoxSdk\|FS" | grep -v "Test.kt"

# 检查资源文件命名
find . -name "*.xml" | grep -v "fs_"
```

### 3. 混淆规则维护
●新增公共类时必须在 `proguard-rules.pro` 中添加保护规则
●业务类会自动被保护，无需额外配置
●定期检查混淆后的 APK，确保功能正常

## 📄 许可证
```VHDL
MIT License

Copyright (c) 2026 Wish Fox Team

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.
```

## 🤝 贡献
欢迎提交 Issue 和 Pull Request！

## 📞 支持
如有问题，请联系：   
●Email: fanweiguang@vcglobal.com.cn   
●GitHub Issues: https://github.com/fanwg9403/adsdk#

------------------------------------------------------------------------------
版本: 1.0.0   
最后更新: 2026-01-06
兼容性: Android 5.0+ (API 21+)