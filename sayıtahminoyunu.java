package hafta4;

import java.util.Scanner;
import java.util.Random;

public class sayıtahminoyunu {
    public static void main(String[] args) {
         Scanner giris= new Scanner(System.in);
          Random rnd=new Random();
          int tutulansayi,tahmin=-2;
          tutulansayi=rnd.nextInt(100);
          System.out.println("Tuttuğum sayıyı bil bakalım :)");
          while(tutulansayi!=tahmin)
          {
            System.out.println("tahmin:");
            tahmin=giris.nextInt();
            if(tutulansayi<tahmin)
            {
                System.out.println("tutulan sayı tahmin ettiğinden daha küçük :)");
            }
            else if(tutulansayi>tahmin)
            {
                System.out.println("tutulan sayı tahmin ettiğinden daha büyük :)");
            }
            else{
                System.out.println("TEBRİKLER SAYIYI DOĞRU TAHMİN ETTİNİZ :)");
                giris.close();
            }
          
          }
        
        }
    
}
