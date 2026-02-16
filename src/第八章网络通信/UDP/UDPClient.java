package 第八章网络通信.UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        // 1. 创建客户端 (不需要指定端口，系统自动分配)
        DatagramSocket clientSocket = new DatagramSocket();

        // 2. 要发送的数据
        String msg = "你好，UDP服务器！";
        byte[] data = msg.getBytes();

        // 3. 打包数据 (数据, 长度, 服务器IP, 服务器端口)
        InetAddress serverAddress = InetAddress.getByName("127.0.0.1");
        DatagramPacket packet = new DatagramPacket(data, data.length, serverAddress, 6666);

        // 4. 发送数据
        clientSocket.send(packet);
        System.out.println("数据已发送");

        // 5. 接收服务器的回复
        byte[] buffer = new byte[1024];
        DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
        clientSocket.receive(receivePacket);

        String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
        System.out.println("服务器回复: " + response);

        clientSocket.close();
    }
}