# 局部 StringBuilder 会被多个请求共享吗？

我曾经按服务是否多线程来选 `StringBuilder` 或 `StringBuffer`。这次追问让我先看对象在哪里创建，又被谁持有。

```java
String format(String item) {
    StringBuilder line = new StringBuilder();
    return line.append("item=").append(item).toString();
}
```

两个线程同时执行这个方法，各自创建一个对象。方法只返回拼好的字符串，其他线程拿不到这个构建器。这里可以使用 `StringBuilder`。

如果把构建器改成单例服务的实例字段，多个调用就可能修改同一个对象。即使换成 `StringBuffer`，多个方法调用之间仍可能交错，不能直接保证一整条输出属于同一个请求。

## 回到 String 的不可变性

`final` 修饰数组引用只能阻止重新赋值。要保护字符串内容，还要将存储封装在类内部，避免泄露可修改的内部数组，并限制子类改变行为。这样多个引用就能安全共享常量池中的同一份字符串。

**自测**　把共享字段赋给局部变量，是否就拥有了独立的对象？画出两个引用和它们指向的实例。

[回到目录](../README.md)
