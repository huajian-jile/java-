package 第五章集合类.数组;
/*
 * 📏 实例 3：求数组里的最大值
 *
 * */
public class ArrayExample3 {
    public static void main(String[] args) {
        int[] arr = {33, 55, 11, 88, 22};
        
        // 假设第 0 个就是最大的
        int max = arr[0];

        // 从第 1 个开始比较
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // 发现更大的，就换掉
            }
        }

        System.out.println("最大值是：" + max); // 输出 88
    }
}