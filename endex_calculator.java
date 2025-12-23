
import java.util.Scanner;

public class endex_calculator {
    public static void main(String[] args) {
        
        int boy;
        double kilo;

        Scanner tara = new Scanner(System.in);

        System.out.println("Vücut kitle endex programına hoşgeldiniz");

        System.out.println("Lütfen boyunuzu cm cinsinden giriniz:");
        boy=tara.nextInt();

        System.out.println("Lütfen kilonuzu kg cinsincen giriniz");
        kilo=tara.nextDouble();

        double endeks= 0;
        double cmToMetre= (double)boy / 100.0;
        double boyunKaresi = Math.pow(cmToMetre,2);

        endeks= kilo / boyunKaresi;

        System.out.println("endeks değeriniz:"+ endeks);

        if(endeks < 15){
            System.out.println("Çok ciddi derecede düşük kilolu");
        }else if(endeks > 15 && endeks <17){
             System.out.println(" düşük kilolu");
        }else if(endeks>17 && endeks< 25){
             System.out.println("Sağlıklı");
        }else if(endeks>25 && endeks <40){
             System.out.println("Kilolu");
        }else{
             System.out.println("Obez");
        }

    }
}
