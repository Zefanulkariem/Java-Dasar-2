package latihan.method;

public class MethodReturn {
    public static void main(String[] args) {
        System.out.println(sum(200,200));
    }

    static int sum(int value1, int value2){
        int total = value1 + value2;
        return total;
    }
}
