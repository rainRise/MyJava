public class SumPrime {
    public static void main(String[] args) {
        int sum = 0;
        for(int i = 2; i <= 23; i+=1){
            sum += i;
        }
        System.out.println("计算结果："+sum);
    }
}
