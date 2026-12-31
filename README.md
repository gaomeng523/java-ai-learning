# Java 后端与 AI 应用开发学习笔记

从 2026 年 12 月 29 日开始，记录每次练习里最值得再问一遍的问题。这里保留初稿、反例和复习结果。能独立讲清的部分和跟着提示学过的部分分开记录。

**[学习日志](journal/2026-12.md)　·　[第一周复盘](reviews/week-01.md)　·　[运行第一个实验](java/dispatch.md)**

## 这周在解决什么问题？

| 方向 | 问题与笔记 | 当前证据 |
| --- | --- | --- |
| Java | [同一个引用，为什么三次调用的结果不同？](java/dispatch.md) | 重载与重写主干能独立复述，静态方法待复测 |
| Java | [谁执行抽象类的构造器？](java/abstraction.md) | 提示后复述 |
| Java | [局部 StringBuilder 会被多个请求共享吗？](java/strings.md) | 学习后独立推导出对象独占的情况 |
| 算法 | [两数之和，保留两次遍历初稿](algorithms/two-sum/README.md) | 独立初稿，4 组有解输入已在本地验证 |
| 后端 | [两次请求都查不到，怎样只保存一次？](backend/idempotency.md) | 分步纠偏后复述，待闭卷重画 |
| AI 应用 | [调用模型之前可以先做什么？](ai/before-inference.md) | 已开始学习，待复述 |

## 从代码开始

使用 JDK 17，在仓库根目录执行。先预测三个输出，再和程序运行结果比较。

```sh
javac -encoding UTF-8 -d out java/Dispatch.java algorithms/two-sum/MySolution.java algorithms/two-sum/Check.java
java -cp out Dispatch
java -cp out Check
```

[两数之和初稿](algorithms/two-sum/MySolution.java)来自本人练习。笔记由 AI 协助整理，演示与检查程序由 AI 辅助编写。项目笔记使用简化场景，学习日期见日志。
