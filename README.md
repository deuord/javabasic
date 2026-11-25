# javabasic —— Java 学习练习

按廖雪峰 Java 教程的顺序整理，每个文件只讲一个知识点，都带 `main`，可以单独运行。

**文件名前面的两位数字就是学习顺序**（`Demo01` → `Demo40`），所以在 IDEA 的项目树里按文件名排序，看到的就是正确的学习顺序，不会乱。

## 目录结构

```
src/
├── basic/                     01–04  基本语法
│   ├── Demo01DataTypes.java        变量与数据类型：整数、浮点数、布尔
│   ├── Demo02Operators.java        整数运算、浮点数运算、布尔运算
│   ├── Demo03CharString.java       字符与字符串
│   └── Demo04ArrayBasics.java      数组类型（创建、访问、引用、默认值）
│
├── control/                   05–12  流程控制
│   ├── Demo05InputOutput.java      输入与输出（Scanner）
│   ├── Demo06IfElse.java           if 条件判断
│   ├── Demo07SwitchCase.java       switch 多重选择
│   ├── Demo08WhileLoop.java        while 循环
│   ├── Demo09DoWhileLoop.java      do-while 循环
│   ├── Demo10ForLoop.java          for 循环
│   ├── Demo11BreakContinue.java    break 和 continue（含带标签跳转）
│   └── Demo12LotteryExercise.java  综合练习：彩票案例
│
├── array/                     13–16  数组操作
│   ├── Demo13ArrayTraverse.java    遍历数组（求和、最大最小、反转）
│   ├── Demo14ArraySort.java        数组排序（Arrays.sort、冒泡、降序、二分）
│   ├── Demo15MultiDimArray.java    多维数组（二维、不规则）
│   ├── Demo16CommandLineArgs.java  命令行参数
│   └── ArraySearchDemo.java        查找数字（原 array/test/test.java）
│
├── oop/                       17–30  面向对象编程（所有 OOP 练习都在这里）
│   ├── Demo17MethodDemo.java       方法
│   ├── Demo18ConstructorDemo.java  构造方法
│   ├── Demo19OverloadDemo.java     方法重载
│   ├── Demo20InheritanceDemo.java  继承
│   ├── Demo21PolymorphismDemo.java 多态
│   ├── Demo22AbstractClassDemo.java 抽象类
│   ├── Demo23InterfaceDemo.java    接口
│   ├── Demo24StaticDemo.java       静态字段和静态方法
│   ├── Demo25PackageDemo.java      包
│   ├── Demo26ScopeDemo.java        作用域
│   ├── Demo27InnerClassDemo.java   内部类
│   ├── Demo28ClasspathJarDemo.java classpath 和 jar
│   ├── Demo29ClassVersionDemo.java class 版本
│   ├── Demo30ModuleDemo.java       模块
│   ├── ArrayUtil.java              数组工具类（static + private 构造）
│   ├── method/                     方法练习（非空数组、重载）
│   ├── encapsulation/              封装练习（Student + Test，原 privat/）
│   ├── member/                     this/super/就近原则
│   ├── inherit/                    继承树：智能设备 → 手机/电脑
│   ├── polymorphic/                多态：注册不同身份的用户
│   ├── staticdemo/                 static 字段演示
│   ├── override/                   方法重写：三代手机
│   ├── payment/                    支付打折（原 SmartDevice/）
│   ├── alloop/                     综合继承树
│   ├── interfaces/                 接口练习：动物游泳、常量接口（原 interfaction/）
│   ├── athlete/                    运动员与教练：继承+重写+接口能力+多态（原 test/）
│   ├── animal/                     猫狗动物：抽象类练习（从 mini/ 拆出）
│   │   ├── Animal/Cat/Dog.java         抽象类 + 两个子类
│   │   └── Test.java                   main（可运行）
│   └── shop/                       抽象类 + 接口实战：迷你收银系统（从 mini/ 拆出）
│       ├── PayChannel.java             接口（支付能力）
│       ├── WechatPay/AlipayPay/CardPay.java  三个实现
│       ├── Discount.java                抽象类（优惠骨架 + 模板方法）
│       ├── FullReduction/PercentOff/NoDiscount.java 三个子类
│       ├── Order.java                   面向接口编程的核心类
│       └── MiniShop.java                main（可运行）
│
├── core/                      31–40  Java 核心类
│   ├── Demo31StringEncodingDemo.java   字符串和编码
│   ├── Demo32StringBuilderDemo.java    StringBuilder
│   ├── Demo33StringJoinerDemo.java     StringJoiner
│   ├── Demo34WrapperTypeDemo.java      包装类型
│   ├── Demo35JavaBeanDemo.java         JavaBean
│   ├── Demo36EnumDemo.java             枚举类
│   ├── Demo37RecordDemo.java           记录类
│   ├── Demo38BigIntegerDemo.java       大整数
│   ├── Demo39BigDecimalDemo.java       大十进制
│   └── Demo40CommonToolsDemo.java      常用工具类
│
├── game/
│   └── SnakeGame.java           贪吃蛇（Swing，包名 game）
└── （src 根下仅剩 basic/control/array/oop/core/game 六个包）
```

## 01–16 是完整示例，17–40 是待填的骨架

`basic` / `control` / `array` 里的文件是**写好的完整例子**，直接运行就能看输出。

`oop` / `core` 里的文件是**骨架**：现在只有 `main` 和一个 `TODO`，但每个文件顶部的注释已经把这一节要补的知识点列成了清单。照着清单一条一条写，写完一条跑一次。

## 怎么运行

**IDEA 里**：打开任意文件，点 `main` 方法左边的绿色三角，选 Run（第一次运行后，右上角的下拉框里就会有这个类）。

**命令行**：

```bash
cd src
javac -d ../out basic/Demo01DataTypes.java    # 编译
java -cp ../out basic.Demo01DataTypes         # 运行（要写全包名）
```

- 带键盘输入的例子（`Demo05InputOutput`、`Demo12LotteryExercise`）在 IDEA 下方的 Run 窗口里直接敲字回车。
- `Demo16CommandLineArgs` 需要传参：Run → Edit Configurations → Program arguments 里填 `10 20 30`。
- `Demo28ClasspathJarDemo` 是命令行知识，命令写在注释里，不用点 main。

## 按视频学（面向对象）

黑马 2026 版第 8–11 章（B 站 P85–P124）正好覆盖 17–30：

| 视频 | 文件 |
|---|---|
| P85–P93 面向对象基础 | `Demo17` `Demo18` `Demo19` |
| P94–P96 对象内存、this 本质 | 补在 `Demo17` 的注释里 |
| P97–P100 static | `Demo24` |
| P101 final | `Demo24` |
| P102–P103 枚举 | `Demo36` |
| P104–P113 继承 + 权限修饰符 | `Demo20` |
| P114–P116 多态 | `Demo21` |
| P117 抽象类 | `Demo22` |
| P118–P120 接口 | `Demo23` |
| P121–P124 内部类 | `Demo27` |

视频没讲的（`Demo25` `Demo26` `Demo28` `Demo29` `Demo30` 以及 31–40），用廖雪峰文档补。

## 进度清单

```
☐ 01 Demo01DataTypes        变量与数据类型
☐ 02 Demo02Operators        整数/浮点/布尔运算
☐ 03 Demo03CharString       字符与字符串
☐ 04 Demo04ArrayBasics      数组类型
☐ 05 Demo05InputOutput      输入输出
☐ 06 Demo06IfElse           if 判断
☐ 07 Demo07SwitchCase       switch
☐ 08 Demo08WhileLoop        while
☐ 09 Demo09DoWhileLoop      do-while
☐ 10 Demo10ForLoop          for
☐ 11 Demo11BreakContinue    break/continue
☐ 12 Demo12LotteryExercise  彩票练习
☐ 13 Demo13ArrayTraverse    数组遍历
☐ 14 Demo14ArraySort        数组排序
☐ 15 Demo15MultiDimArray    多维数组
☐ 16 Demo16CommandLineArgs  命令行参数
☐ 17 Demo17MethodDemo       方法
☐ 18 Demo18ConstructorDemo  构造方法
☐ 19 Demo19OverloadDemo     重载
☐ 20 Demo20InheritanceDemo  继承
☐ 21 Demo21PolymorphismDemo 多态
☐ 22 Demo22AbstractClassDemo 抽象类
☐ 23 Demo23InterfaceDemo    接口
☐ 24 Demo24StaticDemo       static / final
☐ 25 Demo25PackageDemo      包
☐ 26 Demo26ScopeDemo        作用域
☐ 27 Demo27InnerClassDemo   内部类
☐ 28 Demo28ClasspathJarDemo classpath / jar
☐ 29 Demo29ClassVersionDemo class 版本
☐ 30 Demo30ModuleDemo       模块
☐ 31 Demo31StringEncodingDemo  字符串编码
☐ 32 Demo32StringBuilderDemo   StringBuilder
☐ 33 Demo33StringJoinerDemo    StringJoiner
☐ 34 Demo34WrapperTypeDemo     包装类型
☐ 35 Demo35JavaBeanDemo        JavaBean
☐ 36 Demo36EnumDemo            枚举
☐ 37 Demo37RecordDemo          Record
☐ 38 Demo38BigIntegerDemo      BigInteger
☐ 39 Demo39BigDecimalDemo      BigDecimal
☐ 40 Demo40CommonToolsDemo     常用工具类
```

## 学习建议

1. **先跑再看**：每个文件先运行一遍，对着输出看代码，比只看代码快。
2. **改着玩**：把数字改大、把条件反一下、把 `break` 删掉，看输出怎么变。改坏了就 Cmd + Z。
3. **顺序**：按 `Demo01` → `Demo40` 的编号来，正好是廖雪峰的章节顺序。
4. **别背 API**：`String`、`Arrays`、`Math` 的方法记不住很正常，知道"有这个东西"、用的时候查文档就行。
5. **17 之后慢下来**：面向对象是 Java 和 Go/Python 差别最大的部分，别急着赶进度，每个概念都动手写一遍。
