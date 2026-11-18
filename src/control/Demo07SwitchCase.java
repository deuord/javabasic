package control;

/**
 * 07 · switch 多重选择
 *
 * 对应：廖雪峰《switch 多重选择》
 * 运行：IDEA 里点 main 左边的绿色三角
 *
 * 本文演示：
 *   1. 传统 switch：case / break / default
 *   2. 多个 case 共享同一段逻辑（穿透的正确用法）
 *   3. 忘记写 break 会发生什么
 *   4. switch 支持 String 和 enum
 *   5. 新式箭头 switch（Java 14+）：不穿透、能直接当表达式用
 */
public class Demo07SwitchCase {

    // enum 是枚举，后面面向对象那章会细讲，这里先借来演示 switch
    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    public static void main(String[] args) {

        // ═══════════════ 1. 传统 switch ═══════════════
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("周一");
                break;                  // 必须 break，否则会继续往下执行
            case 2:
                System.out.println("周二");
                break;
            case 3:
                System.out.println("周三");
                break;
            default:                    // 以上都不匹配时执行
                System.out.println("其他");
                break;
        }

        // ═══════════════ 2. 多个 case 共享一段逻辑（正确利用"穿透"） ═══════════════
        int month = 4;
        switch (month) {
            case 3:
            case 4:
            case 5:
                System.out.println(month + " 月是春季");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(month + " 月是夏季");
                break;
            default:
                System.out.println(month + " 月是其他季节");
                break;
        }

        // ═══════════════ 3. 忘了 break 的后果 ═══════════════
        int n = 2;
        switch (n) {
            case 1:
                System.out.println("case 1");
            case 2:
                System.out.println("case 2");
            case 3:
                System.out.println("case 3");
            default:
                System.out.println("default");
        }
        // 实际输出：case 2 / case 3 / default —— 从命中的 case 一路往下掉

        // ═══════════════ 4. switch 支持 String ═══════════════
        String cmd = "start";
        switch (cmd) {
            case "start":
                System.out.println("启动服务");
                break;
            case "stop":
                System.out.println("停止服务");
                break;
            default:
                System.out.println("未知命令");
        }

        // ═══════════════ 5. switch 支持 enum（case 后面写常量名，不加 Day.） ═══════════════
        Day d = Day.WED;
        switch (d) {
            case MON, TUE, WED, THU, FRI:
                System.out.println(d + " 是工作日");
                break;
            case SAT, SUN:
                System.out.println(d + " 是周末");
                break;
        }

        // ═══════════════ 6. 新式箭头 switch（Java 14+，推荐） ═══════════════
        // 特点：不会穿透、不用写 break、可以直接赋值给变量
        int dayOfWeek = 6;
        String type = switch (dayOfWeek) {
            case 1, 2, 3, 4, 5 -> "工作日";
            case 6, 7 -> "周末";
            default -> "非法";
        };
        System.out.println("dayOfWeek = " + dayOfWeek + " → " + type);

        // 分支里要写多行语句时，用 { } 包起来，并用 yield 返回结果
        int score = 55;
        String grade = switch (score / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            default -> {
                if (score >= 0) {
                    yield "F";
                } else {
                    yield "分数非法";
                }
            }
        };
        System.out.println("score = " + score + " → " + grade);
    }
}
