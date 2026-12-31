# 同一个引用，为什么三次调用的结果不同？

第一次复习时，我能说清重载和重写，却把同名静态方法也当成了运行时多态。把三种调用放进[同一个小程序](Dispatch.java)，差别就容易看出来。

假设 `Child` 继承 `Parent`。两者各自声明静态方法 `label()`，子类还重写了实例方法 `name()`。另有两个重载方法分别接收父类和子类参数。

```java
Parent ref = new Child();
System.out.println(pick(ref));
System.out.println(ref.label());
System.out.println(ref.name());
```

<details>
<summary>先猜三个输出，再展开看 JDK 17 运行结果</summary>

| 调用 | 输出 | 为什么 |
| --- | --- | --- |
| `pick(ref)` | `pick(Parent)` | 编译器按表达式的声明类型选择重载 |
| `ref.label()` | `Parent.static` | 静态方法发生隐藏，编译时根据引用类型确定。实际代码宜写成 `Parent.label()` |
| `ref.name()` | `Child.instance` | 选定方法签名后，运行时按实际对象选择重写实现 |

</details>

**下一次闭卷复测**　只把第一行改成 `Child ref = new Child();`，哪两行输出会变？如果只改成 `Parent ref = new Parent();` 呢？

[回到目录](../README.md)
