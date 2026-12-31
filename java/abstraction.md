# 谁执行抽象类的构造器？

我第一次回答时把构造器的触发时机说成了“调用方法的时候”。用一个带状态的例子检查这个说法。

```java
interface Exportable {
    String export();
}

abstract class Report {
    protected final String title;
    Report(String title) { this.title = title; }
}

class DailyReport extends Report implements Exportable {
    DailyReport() { super("Daily"); }
    public String export() { return title; }
}
```

执行 `new DailyReport()` 时，子类构造器通过 `super("Daily")` 调用父类构造器。即使一次也没调用 `export()`，构造结束后标题已经初始化。

这里使用接口表达“可导出”这一能力。一个类可以实现多个接口。抽象类则承载共同的实例状态和初始化逻辑，一个类只能直接继承一个类。

**留给复习的问题**　如果删掉显式的 `super("Daily")`，编译器尝试调用哪个构造器？上面的代码还能编译吗？

[回到目录](../README.md)
