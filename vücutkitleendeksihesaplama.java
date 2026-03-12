package hafta3;

import java.util.Scanner;

public class vucutkitleendeksihesaplama {
     public static void main(String[] args) {
         Scanner giris= new Scanner(System.in);
        double boy,kg,ideal,x;
        int yaş;
        String cinsiyet;
        System.out.println(" kisinin boyunu,kilosunu,yaşını giriniz.");
        boy=giris.nextDouble();
        kg=giris.nextDouble();
        yaş=giris.nextInt();
         System.out.println(" kisinin cinsiyetini giriniz kız için k,erkek için e giriniz.");
         cinsiyet=giris.next();
         if (cinsiyet.equals("k"))
         {
            ideal=(boy-100+yaş/10)*0.8;
         }
         else{
            ideal=(boy-100+yaş/10)*0.9;
         }
         if(ideal<kg)
         {
            x=kg-ideal;
            System.out.println("vermeniz gereken kilo"+x);
         }
         else if(ideal==kg)
          {
            System.out.println("tebrikler ideal kilodasınız");
          }  
          else{
            x=ideal-kg;
            System.out.println("almanız gereken kilo:"+x);
          }      




     }


    
}
