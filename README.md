# javabasic —— Java 学习练习

按廖雪峰 Java 教程的顺序整理。每个文件只讲一个知识点，都带 `main`，可以单独运行。

## 目录结构

```
src/
├── basic/                     基本语法（01–04）
│   ├── DataTypes.java             01 变量与数据类型：整数、浮点数、布尔
│   ├── Operators.java             02 整数运算、浮点数运算、布尔运算
│   ├── CharString.java            03 字符与字符串
│   └── ArrayBasics.java           04 数组类型（创建、访问、引用、默认值）
│
├── control/                   流程控制（05–11、16）
│   ├── InputOutput.java           05 输入与输出（Scanner）
│   ├── IfElse.java                06 if 条件判断
│   ├── SwitchCase.java            07 switch 多重选择
│   ├── WhileLoop.java             08 while 循环
│   ├── DoWhileLoop.java           09 do-while 循环
│   ├── ForLoop.java               10 for 循环
│   ├── BreakContinue.java         11 break 和 continue（含带标签跳转）
│   └── LotteryExercise.java       16 综合练习：彩票案例
│
├── array/                     数组操作（12–15）
│   ├── ArrayTraverse.java         12 遍历数组（求和、最大最小、反转）
│   ├── ArraySort.java             13 数组排序（Arrays.sort、冒泡、降序、二分）
│   ├── MultiDimArray.java         14 多维数组（二维、不规则）
│   └── CommandLineArgs.java       15 命令行参数
│
├── oop/                       面向对象编程基础（17–30）
│   ├── MethodDemo.java            17 方法
│   ├── ConstructorDemo.java       18 构造方法
│   ├── OverloadDemo.java          19 方法重载
│   ├── InheritanceDemo.java       20 继承
│   ├── PolymorphismDemo.java      21 多态
│   ├── AbstractClassDemo.java     22 抽象类
│   ├── InterfaceDemo.java         23 接口
│   ├── StaticDemo.java            24 静态字段和静态方法
│   ├── PackageDemo.java           25 包
│   ├── ScopeDemo.java             26 作用域
│   ├── InnerClassDemo.java        27 内部类
│   ├── ClasspathJarDemo.java      28 classpath 和 jar
│   ├── ClassVersionDemo.java      29 class 版本
│   └── ModuleDemo.java            30 模块
│
├── core/                      Java 核心类（31–40）
│   ├── StringEncodingDemo.java    31 字符串和编码
│   ├── StringBuilderDemo.java     32 StringBuilder
│   ├── StringJoinerDemo.java      33 StringJoiner
│   ├── WrapperTypeDemo.java       34 包装类型
│   ├── JavaBeanDemo.java          35 JavaBean
│   ├── EnumDemo.java              36 枚举类
│   ├── RecordDemo.java            37 记录类
│   ├── BigIntegerDemo.java        38 大整数
│   ├── BigDecimalDemo.java        39 大十进制
│   └── CommonToolsDemo.java       40 常用工具类
│
└── game/                      小游戏
    └── SnakeGame.java             贪吃蛇（Swing）
```

## 01–16 是完整示例，17–40 是待填的骨架

`basic` / `control` / `array` 里的文件是**写好的完整例子**，直接运行就能看输出。

`oop` / `core` 里的文件是**骨架**：现在只有 `main` 和一个 `TODO`，但每个文件顶部的注释已经把这一节要补的知识点列成了清单。照着清单一条一条写，写完一条跑一次。

## 怎么运行

**IDEA 里**：打开任意文件，点 `main` 方法左边的绿色三角，选 Run。

**命令行**：

```bash
cd src
javac -d ../out basic/DataTypes.java        # 编译
java -cp ../out basic.DataTypes             # 运行（要写全包名）
```

带键盘输入的例子（InputOutput、LotteryExercise）在 IDEA 下方的 Run 窗口里直接敲字回车即可。
CommandLineArgs 需要传参：Run → Edit Configurations → Program arguments 里填 `10 20 30`。

## 学习建议

1. **先跑再看**：每个文件先运行一遍，对着输出看代码，比只看代码快。
2. **改着玩**：把数字改大、把条件反一下、把 `break` 删掉，看输出怎么变。改坏了就 Cmd + Z。
3. **顺序**：01 → 40 按编号来，正好是廖雪峰的章节顺序。
4. **别背 API**：`String`、`Arrays`、`Math` 的方法记不住很正常，知道"有这个东西"、用的时候查文档就行。
5. **17 之后慢下来**：面向对象是 Java 和 Go/Python 差别最大的部分，别急着赶进度，每个概念都动手写一遍。
