package 第六章IO流;

import java.io.*;

/**
 * 初学者 IO 流实战：二进制文件复制
 * 
 * 🖼️ 场景二：复制电影/图片（处理二进制）
 * 如果你想复制图片、视频、MP3、压缩包，就必须用字节流。
 * 记住：只要是非文本文件，统统用这个。
 * 
 * 核心类：FileInputStream (读) 和 FileOutputStream (写)
 * 路径说明：源文件和目标文件均使用相对路径，位于项目目录下
 */
public class 二进制文件复制 {
    public static void main(String[] args) {
        // 准备工作：请在你的项目根目录下，手动放一张图片，改名为 "源图片.jpg"
        // 或者直接在代码同级目录创建一个测试文件
        String sourceFile = "源图片.jpg";   // 源文件 (请确保这个文件存在)
        String targetFile = "复制的图片.jpg"; // 目标文件 (复制出来的新文件)

        try (
            FileInputStream in = new FileInputStream(sourceFile);
            FileOutputStream out = new FileOutputStream(targetFile)
        ) {
            int data;
            while ((data = in.read()) != -1) {
                out.write(data);
            }
            System.out.println("🎉 复制成功！请在项目目录下查看 [" + targetFile + "]");

        } catch (FileNotFoundException e) {
            System.out.println("❌ 找不到源文件 [" + sourceFile + "]，请在项目目录下放一个测试图片");
        } catch (IOException e) {
            System.out.println("❌ 读写过程中发生错误：" + e.getMessage());
        }
    }
}