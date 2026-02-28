package bilibiliToHeiMa.Fangfa;

public class MethodDemo5 {
    public static void main(String[] args) {
        //目标:掌握带参数方法定义的格式和调用的格式
        getSum(10, 20);
    }

    public static void getSum(int num1, int num2) {
        int result = num1 + num2;
        System.out.println(result);
    }
}

/**
 * 形参: 全称形式参数,是指方法定义中的参数
 * <p>
 * 实参: 全称实际参数,方法调用中的参数
 */
