# ProGuard 混淆规则
# 本地模拟数据与实体类保持不被混淆
-keep class com.example.foodorder.data.model.** { *; }
-keep class com.example.foodorder.data.api.** { *; }
-keep class com.example.foodorder.data.manager.** { *; }
