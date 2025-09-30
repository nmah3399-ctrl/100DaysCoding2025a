import java.util.Scanner;

public class Day23 {

    public static void main(String[] args) {
   
     Scanner n = new Scanner(System.in);
     
        System.out.print("masukkan panjang: ");
        int panjang = n.nextInt();
        
        System.out.print("masukkan lebar: ");
        int lebar = n.nextInt();
        
        System.out.print("luasnya adalah: ");
        System.out.println(panjang*lebar);
        
    }
    
}
