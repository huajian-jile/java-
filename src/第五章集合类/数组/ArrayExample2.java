package 第五章集合类.数组;
/*
 * 🔍 实例 2：批量处理（遍历）
 *
 * */
public class ArrayExample2 {
    public static void main(String[] args) {
        int[] scores = {85, 90, 78, 95, 88};

        // 使用 for 循环，把所有分数打印出来
        // scores.length 就是数组的总个数 (这里是 5)
        for (int i = 0; i < scores.length; i++) {
            System.out.println("第 " + (i+1) + " 个分数：" + scores[i]);
        }

        // 或者用增强 for 循环 (只关心值，不关心索引时用)
        for (int score : scores) {
            System.out.println("分数：" + score);
        }
    }
}