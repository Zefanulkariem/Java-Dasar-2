package latihan.methodd;

public class Test {
    public static String kirimPesanRahasia(String pesan){
        String hasil = "";
        if(pesan.length() < 13){
            return "";
        }

        hasil += pesan.charAt(0);
        hasil += pesan.charAt(4);
        hasil += pesan.charAt(8);
        hasil += pesan.charAt(12);

        return hasil;
    }

    public static void main(String[] args) {
        String pesan = "diatidakakanmenerimanya";

        System.out.println(kirimPesanRahasia(pesan));
    }
}
