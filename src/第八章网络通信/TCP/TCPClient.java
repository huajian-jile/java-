package 第八章网络通信.TCP;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class TCPClient {
    public static void main(String[] args) throws IOException {
        // 1. 创建客户端，连接服务器 (localhost 表示本机，8888是端口)
        Socket socket = new Socket("127.0.0.1", 8888);
        System.out.println("已连接到服务器");

        // 2. 获取输出流，向服务器发送消息
        OutputStream os = socket.getOutputStream();
        PrintWriter writer = new PrintWriter(os, true);

        // 3. 获取输入流，读取服务器回传的消息
        InputStream is = socket.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));

        // 4. 模拟用户输入并发送
        Scanner scanner = new Scanner(System.in);
        String input;
        while (true) {
            System.out.print("我说: ");
            input = scanner.nextLine();
            writer.println(input);

            // 读取服务器的回复
            String response = reader.readLine();
            System.out.println("服务器回复: " + response);

            if ("bye".equalsIgnoreCase(input)) {
                break;
            }
        }

        // 5. 关闭资源
        socket.close();
    }
}