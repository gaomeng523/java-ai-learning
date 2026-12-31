public class Dispatch {
    static class Parent {
        static String label() { return "Parent.static"; }
        String name() { return "Parent.instance"; }
    }

    static class Child extends Parent {
        static String label() { return "Child.static"; }
        @Override String name() { return "Child.instance"; }
    }

    static String pick(Parent value) { return "pick(Parent)"; }
    static String pick(Child value) { return "pick(Child)"; }

    public static void main(String[] args) {
        Parent ref = new Child();
        System.out.println(pick(ref));
        // 刻意通过引用访问静态方法，观察方法隐藏。实际代码宜使用类名。
        System.out.println(ref.label());
        System.out.println(ref.name());
    }
}
