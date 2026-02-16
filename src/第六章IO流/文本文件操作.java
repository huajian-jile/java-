package 第六章IO流;

import java.io.*;

/**
 * 初学者 IO 流实战：文本文件读写
 * 
 * 📝 场景一：写小说（处理文字/文本）
 * 如果你只是想读写中文、英文这种纯文本（比如写个日记、配置文件），
 * 千万别用字节流，要用字符流。因为它能自动处理中文，不会乱码。
 * 
 * 核心类：FileWriter (写) 和 FileReader (读)
 * 路径说明：使用相对路径，文件将创建在本项目所在的目录下（即和 .java 文件同级或项目根目录）
 */
public class 文本文件操作 {
    public static void main(String[] args) {
        // 定义文件路径（相对路径）
        // 运行后，会在你项目的根目录下（比如 java-demo 目录下）生成这个 txt 文件
        String filePath = "小说章节.txt"; 

        // 1. 写入数据 (Output)
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("第一章：初识 Java\n");
            writer.write("主角看着屏幕上跳动的代码，终于明白了 IO 流的奥秘。\n");
            writer.write("本章完。");
            System.out.println(" 写入文件成功！请在项目目录下查看 [" + filePath + "]");

        } catch (IOException e) {
            System.out.println(" 写入文件失败：" + e.getMessage());
        }

        System.out.println("-".repeat(30)); // 分隔线

        // 2. 读取数据 (Input)
        try (FileReader reader = new FileReader(filePath)) {
            System.out.println("📖 开始读取文件内容：");

            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println("\n" + " 读取完毕！");

        } catch (IOException e) {
            System.out.println(" 读取文件失败，请确认文件是否存在：" + e.getMessage());
        }
    }
}