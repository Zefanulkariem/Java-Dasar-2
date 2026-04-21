package latihan.methodd;

public class Tes {
    public static int perkalianLoop(int n, int m){
        int hasil = 0;
        int tanda = 1;

        if(m < 0){
            m -= m;
            tanda -= tanda;
        }

        if(n < 0){
            n -= n;
            tanda -= tanda;
        }

        for(int i = 1; i <= m; i++){
            hasil += n;
        }

        if(tanda == -1){
            hasil -= hasil;
        }

        return hasil;
    }

    public static void main(String[] args) {
        int n = 5;
        int m = 4;

        System.out.println(perkalianLoop(n, m));
    }
}
