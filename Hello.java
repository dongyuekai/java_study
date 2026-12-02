
// import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// public class Hello {
//     public static void main(String[] args) {
//         BigDecimal a = new BigDecimal("0.1");
//         BigDecimal b = new BigDecimal("0.2");
//         System.out.println(a.add(b)); // 0.3
//     }
// }

// var name = "Tom";            // 推断为 String
// var list = new ArrayList<String>();

// 算术：+ - * / % ++ --

public class Hello {
    public static void main(String[] args) {
        // 算术：+ - * / % ++ --
        // int a = 7, b = 2;
        // System.out.println(a / b); // 3（整数除法，舍弃小数）
        // System.out.println(a % b); // 1
        // System.out.println(a / 2.0); // 3.5

        // 关系：== != > < >= <=
        // 逻辑：&& || ! （&& 和 || 有短路特性）
        // 位运算：& | ^ ~ << >> >>>
        // 赋值：= += -= *= /= ……
        // 三元运算符
        // String result = a > b ? "a 大" : "b 大";

        // String s1 = new String("hi");
        // String s2 = new String("hi");
        // System.out.println(s1 == s2); // false
        // System.out.println(s1.equals(s2)); // true

        // 字符串与数值互转
        // int n = Integer.parseInt("123");
        // double d = Double.parseDouble("3.14");
        // String s1 = String.valueOf(123);
        // String s2 = 123 + "";

        // 大量拼接用StringBuilder
        // StringBuilder sb = new StringBuilder();
        // for (int i = 0; i < 5; i++) {
        // sb.append(i).append(',');
        // }
        // String s = sb.toString();
        // System.out.println(s);

        // 常用方法
        // String s = " Hello, Java ";
        // s.length(); // 长度
        // s.trim(); // 去首尾空白（Java 11+ 推荐 strip()）
        // s.toUpperCase();
        // s.substring(2, 7); // 截取 [2,7)
        // s.indexOf("Java"); // 查找位置，找不到返回 -1
        // s.replace("Java", "World");
        // s.contains("Hello");
        // s.split(","); // 拆分成数组
        // String.join("-", "a", "b", "c"); // a-b-c
        // String.format("姓名：%s，年龄：%d", "Tom", 18);

        // 文本块
        // String json = """
        // {
        // "name": "Tom",
        // "age": 18
        // }
        // """;

        // 注释
        // 单行注释

        // switch表达式
        // int day = 12;
        // String type = switch(day) {
        // case 1, 7 -> "周末";
        // case 2, 3, 4, 5, 6 -> "工作日";
        // default -> "非法日期";
        // };
        // System.out.println(type);

        // 循环
        // int i = 0;
        // while (i < 3) {
        // System.out.println(i);
        // i++;
        // }
        // do {
        // System.out.println(i);
        // i++;
        // } while (i < 3);
        // for (int j = 0; j < 3; j++) {
        // System.out.println(j);
        // }
        // // for：循环次数明确时使用
        // for (int j = 0; j < 3; j++) {
        // System.out.println(j);
        // }

        // // 增强 for（for-each）：遍历数组或集合
        // int[] nums = { 1, 2, 3 };
        // for (int n : nums) {
        // System.out.println(n);
        // }

        // 跳转语句
        // outer:
        // for (int i = 0; i < 3; i++) {
        // for (int j = 0; j < 3; j++) {
        // System.out.println(i * j);
        // if (i * j == 4) {
        // break outer; // 直接跳出外层循环
        // }
        // }
        // }

        // 数组
        // 方式一：指定长度（动态初始化）,元素是默认值
        // int[] a = new int[3];
        // a[0] = 10;

        // // 方式二：直接给值（静态初始化）
        // // int[] b = { 1, 2, 3 };
        // // String[] names = {"Tom", "Jerry"};

        // // System.out.println(a.length);
        // // System.out.println("a[0] = " + a[0] + ", a[1] = " + a[1] + ", a[2] = " +
        // // a[2]);
        // // System.out.println(b.length);
        // // System.out.println(b[2]);
        // // System.out.println(b[3]); // 下表越界

        // // 多维数组
        // int[][] matrix = {
        // { 1, 2, 3 },
        // { 4, 5, 6 }
        // };
        // System.out.println(matrix[1][1]);

        // Array工具类

        // int[] arr = { 3, 1, 2 };
        // Arrays.sort(arr); // 排序 → [1, 2, 3]
        // System.out.println(Arrays.toString(arr)); // 直接打印数组是地址，要用 toString
        // int[] copy = Arrays.copyOf(arr, 5); // 复制并扩容 → [1, 2, 3, 0, 0]
        // System.out.println(Arrays.toString(copy));  // [1, 2, 3, 0, 0]

        // Person p = new Person("zhangsan", 333);
        // p.sayHello();

        // new Counter();
        // new Counter();
        // System.out.println(Counter.getTotal()); 

        // Dog d = new Dog("旺财");
        // d.eat();
        // d.bark();

        // Animal a = new Dog("旺财2"); // 多态 父类声明指向子类对象
        // a.eat();

        // 用声明式的方式处理集合：像流水线一样过滤、转换、汇总
        // List<String> names = List.of("Tom", "Jerry", "Alice", "Bob", "Tony");
        // List<String> result = names.stream()
        // .filter(n -> n.startsWith("T"))
        // .map(String::toUpperCase)
        // .sorted()
        // .collect(Collectors.toList());
        // System.out.println(result);

        // 用Optional处理空指针：优雅地处理 null 问题
        // Optional<String> opt = Optional.ofNullable(getName());
        // String name = opt.orElse("匿名");
        // opt.ifPresent(n -> System.out.println(n));
        // String upper = opt.map(String::toUpperCase).orElse("");
    }
   
}


