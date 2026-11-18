package array;

/**
 * 16 · 命令行参数
 *
 * 对应：廖雪峰《命令行参数》
 * 运行：
 *   方式一（IDEA）在 Run → Edit Configurations 的 "Program arguments" 里填 10 20 30
 *   方式二（终端）在 out 目录下执行：java array.Demo16CommandLineArgs 10 20 30
 *   直接点运行、不填参数时，args 是一个长度为 0 的空数组
 *
 * 本文演示：
 *   1. main(String[] args) 里的 args 到底是什么
 *   2. 把参数字符串转成整数
 *   3. 参数为空和非法值怎么处理
 */
public class Demo16CommandLineArgs {

    public static void main(String[] args) {

        // ═══════════════ 1. args 是启动程序时跟在后面的参数，按空格切开 ═══════════════
        System.out.println("参数个数 = " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "] = " + args[i]);
        }

        // ═══════════════ 2. 没有参数就先提示，然后结束 ═══════════════
        if (args.length == 0) {
            System.out.println("没有传参数，用法：java array.Demo16CommandLineArgs 10 20 30");
            return;         // main 里可以直接 return，表示程序结束
        }

        // ═══════════════ 3. 把字符串参数转成整数，求和 ═══════════════
        int sum = 0;
        for (String arg : args) {
            try {
                sum += Integer.parseInt(arg);
            } catch (NumberFormatException e) {
                System.out.println("跳过非法参数：" + arg);
            }
        }
        System.out.println("参数之和 = " + sum);
    }
}
