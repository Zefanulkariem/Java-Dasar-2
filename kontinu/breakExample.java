package latihan.kontinu;

public class breakExample {
    public static void main(String[] args) {
        
        var counter = 1;

        while(true){
            System.out.println("Perulangan: " + counter);
            counter++;

            if(counter > 10){
                break;
            }
        }
        System.out.println("Perulangan Berhenti");
    }
}
