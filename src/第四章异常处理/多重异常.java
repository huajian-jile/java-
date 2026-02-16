package 第四章异常处理;

public class 多重异常 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};

        try {
            // 故意制造两个可能的错误：
            // 错误1：数组越界 (索引4不存在)
            // 错误2：除以0
            System.out.println(arr[4]); 
            int a = 10 / 0; 

        } catch (ArrayIndexOutOfBoundsException e) {
            // 专门抓数组越界
            System.out.println("数组索引错了！你访问了不存在的位置。");
        } 
        catch (ArithmeticException e) {
            // 专门抓数学运算错误
            System.out.println("数学算错了！比如除以0。");
        }
        // 注意：只会执行其中一个 catch，因为一旦出错，try 里的后续代码就不执行了
    }
}