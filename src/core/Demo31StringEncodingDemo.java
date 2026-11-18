package core;

/**
 * 31 · 字符串和编码
 *
 * 对应：廖雪峰《Java核心类 → 字符串和编码》
 *
 * 本节要自己补的内容：
 *   1. String 是引用类型且不可变：所有"修改"其实都返回了新对象
 *   2. 字符串字面量在常量池里复用；new String("a") 一定造新对象
 *   3. == 比地址、equals 比内容（新手第一大坑，已在 Demo03CharString 见过）
 *   4. 常用方法：length / charAt / substring / indexOf / replace / toUpperCase
 *      / split / trim / strip / isBlank / repeat / formatted / toCharArray
 *   5. 编码：内存里是 UTF-16 的 char，传输/存储一般转 UTF-8
 *      byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
 *      String s2 = new String(bytes, StandardCharsets.UTF_8);
 *   6. 中文在 UTF-8 里占 3 字节，GBK 里占 2 字节；emoji 是 4 字节(2个char)
 *
 * 易错点：
 *   - "".length() 是 0，null 调 length() 抛 NullPointerException
 *   - 用 == 比较字符串，结果"有时候对"（常量池），所以千万别用
 */
public class Demo31StringEncodingDemo {

    public static void main(String[] args) {
        // TODO 在这里写你的练习
    }
}
