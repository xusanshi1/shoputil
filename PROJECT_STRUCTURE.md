# ShopUtil 项目结构

## 项目概述
这是一个使用 Jetpack Compose 构建的 Android 购物工具应用。

## 项目结构
```
shoputil/
├── app/
│   ├── build.gradle.kts                  # 应用模块的构建配置
│   ├── proguard-rules.pro               # 代码混淆规则
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml      # 应用配置文件
│       │   ├── java/com/example/shoputil/
│       │   │   ├── MainActivity.kt      # 主Activity
│       │   │   ├── navigation/          # 导航相关文件
│       │   │   │   └── AppScreen.kt     # 应用屏幕枚举
│       │   │   ├── repository/          # 数据仓库
│       │   │   │   └── AuthRepository.kt # 认证仓库
│       │   │   ├── ui/                  # Compose UI组件
│       │   │   │   ├── LoginScreen.kt   # 登录页面
│       │   │   │   ├── HomeScreen.kt    # 主页
│       │   │   │   └── SplashScreen.kt  # 启动页面
│       │   │   ├── viewmodel/           # ViewModel
│       │   │   │   └── LoginViewModel.kt # 登录ViewModel
│       │   │   └── ui/theme/            # Compose主题相关文件
│       │   │       ├── Color.kt         # 颜色定义
│       │   │       ├── Theme.kt         # 主题定义
│       │   │       ├── Type.kt          # 形状定义
│       │   │       └── Typography.kt    # 字体排版定义
│       │   └── res/                     # 资源文件
│       │       ├── drawable/            # 图片资源
│       │       ├── mipmap-*/           # 启动图标
│       │       ├── values/             # 字符串、颜色、样式等资源
│       │       └── xml/                # 配置文件
│       ├── test/                       # 本地单元测试
│       └── androidTest/                # Android instrumentation测试
├── gradle/
│   └── wrapper/                        # Gradle包装器
├── build.gradle.kts                    # 顶级构建配置
├── gradle.properties                   # Gradle配置属性
├── gradlew                            # Gradle包装器脚本 (Unix)
├── gradlew.bat                        # Gradle包装器脚本 (Windows)
├── local.properties                   # 本地SDK路径配置
├── settings.gradle.kts               # 模块设置
└── README.md                         # 项目说明文档
```

## 主要组件说明

### 1. 构建配置文件
- [build.gradle.kts](file:///Users/jkl/shoputil/build.gradle.kts) - 顶级构建配置，定义所有模块通用的配置
- [app/build.gradle.kts](file:///Users/jkl/shoputil/app/build.gradle.kts) - 应用模块构建配置，包含依赖项和构建设置
- [settings.gradle.kts](file:///Users/jkl/shoputil/settings.gradle.kts) - 模块设置，定义项目包含的模块
- [gradle.properties](file:///Users/jkl/shoputil/gradle.properties) - Gradle构建属性配置

### 2. 应用配置
- [app/src/main/AndroidManifest.xml](file:///Users/jkl/shoputil/app/src/main/AndroidManifest.xml) - 应用清单文件，定义应用组件和权限

### 3. 资源文件
- [res/values/strings.xml](file:///Users/jkl/shoputil/app/src/main/res/values/strings.xml) - 字符串资源
- [res/values/themes.xml](file:///Users/jkl/shoputil/app/src/main/res/values/themes.xml) - 应用主题
- [res/drawable/](file:///Users/jkl/shoputil/app/src/main/res/drawable/) - 图片资源
- [res/mipmap-*/](file:///Users/jkl/shoputil/app/src/main/res/mipmap-anydpi-v26/) - 启动图标

### 4. 源代码
- [MainActivity.kt](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/MainActivity.kt) - 主Activity，应用入口点
- [navigation/AppScreen.kt](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/navigation/AppScreen.kt) - 应用屏幕枚举
- [repository/AuthRepository.kt](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/repository/AuthRepository.kt) - 认证仓库
- [ui/LoginScreen.kt](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/ui/LoginScreen.kt) - 登录页面
- [ui/HomeScreen.kt](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/ui/HomeScreen.kt) - 主页
- [ui/SplashScreen.kt](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/ui/SplashScreen.kt) - 启动页面
- [viewmodel/LoginViewModel.kt](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/viewmodel/LoginViewModel.kt) - 登录ViewModel
- [ui/theme/](file:///Users/jkl/shoputil/app/src/main/java/com/example/shoputil/ui/theme/) - Compose UI主题相关文件

### 5. 测试
- [ExampleUnitTest.kt](file:///Users/jkl/shoputil/app/src/test/java/com/example/shoputil/ExampleUnitTest.kt) - 本地单元测试示例
- [ExampleInstrumentedTest.kt](file:///Users/jkl/shoputil/app/src/androidTest/java/com/example/shoputil/ExampleInstrumentedTest.kt) - Android instrumentation测试示例

## 技术栈
- **语言**: Kotlin
- **UI框架**: Jetpack Compose
- **架构**: MVVM
- **构建工具**: Gradle (Kotlin DSL)
- **依赖管理**: Version Catalog

## 使用说明
1. 使用 Android Studio 打开项目
2. 等待 Gradle 同步完成
3. 构建并运行应用

## 依赖项
项目使用 Version Catalog 进行依赖管理，主要依赖包括：
- AndroidX Core
- Jetpack Compose (BOM)
- Material Design 3
- Lifecycle Runtime
- Activity Compose

## 注意事项
- 项目使用 Kotlin DSL 构建脚本
- Compose 主题系统已配置
- 支持 Material Design 3
- 支持深色模式
- 支持动态颜色 (Android 12+)