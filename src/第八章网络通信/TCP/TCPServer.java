package 第八章网络通信.TCP;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) throws IOException {
        // 1. 创建服务器，绑定端口 8888
        ServerSocket serverSocket = new ServerSocket(8888);
        System.out.println("服务器已启动，等待连接...");

        // 2. 接受客户端的连接 (这行代码会阻塞，直到有客户端连接)
        Socket socket = serverSocket.accept();
        System.out.println("客户端已连接，IP: " + socket.getInetAddress());

        // 3. 获取输入流，读取客户端发来的消息
        InputStream is = socket.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        
        // 4. 获取输出流，向客户端发送消息
        OutputStream os = socket.getOutputStream();
        PrintWriter writer = new PrintWriter(os, true); // true表示自动刷新

        // 5. 通信循环
        String msg;
        while ((msg = reader.readLine()) != null) {
            System.out.println("客户端说: " + msg);
            
            // 如果客户端说bye，就结束
            if ("bye".equalsIgnoreCase(msg)) {
                break;
            }
            
            // 服务器回复
            writer.println("服务器已收到: " + msg);
        }

        // 6. 关闭资源
        socket.close();
        serverSocket.close();
    }
}