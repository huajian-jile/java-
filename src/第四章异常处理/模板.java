package 第四章异常处理;

public class 模板 {
    public static void main(String[] args) {
        
        try {
            // 把你怕出错的代码放在这里
            // 比如：读文件、网络请求、除法运算
            riskyCode();
            
        } catch (Exception e) {
            // 如果出错了，就在这里处理
            // 告诉用户“出错了”，或者记录日志
            System.out.println("程序出错啦，但是我不崩溃！");
            
        } finally {
            // 这里放必须要收尾的代码（可选）
            // 比如：scanner.close();
        }
        
        System.out.println("程序正常结束");
    }

    static void riskyCode() {
        // 模拟一个风险操作
        throw new RuntimeException("模拟一个运行时错误");
    }
}