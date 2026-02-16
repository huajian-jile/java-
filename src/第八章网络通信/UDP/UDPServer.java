package 第八章网络通信.UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        // 1. 创建服务器，绑定端口 6666
        DatagramSocket serverSocket = new DatagramSocket(6666);
        System.out.println("UDP服务器已启动，等待数据...");

        // 2. 创建数据包，用于接收数据
        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

        // 3. 接收数据 (这行代码会阻塞，直到收到数据)
        serverSocket.receive(packet);

        // 4. 解析数据
        String msg = new String(packet.getData(), 0, packet.getLength());
        System.out.println("收到消息: " + msg);

        // 5. 回复客户端 (需要获取客户端的地址和端口)
        String response = "UDP服务器已收到";
        byte[] responseData = response.getBytes();
        DatagramPacket responsePacket = new DatagramPacket(
            responseData, 
            responseData.length, 
            packet.getAddress(), 
            packet.getPort()
        );
        serverSocket.send(responsePacket);

        serverSocket.close();
    }
}