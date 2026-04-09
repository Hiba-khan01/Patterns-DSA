import java.util.Scanner;

public class pattern19 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("enter a no:");
        int n = scn.nextInt(); 
        int iniS = 0;
        for(int i=0;i<n;i++){
            //stars
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=0;j<iniS;j++){
                System.out.print(" ");
            }
            //stars
             for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            iniS +=2;
            System.out.println();
        }
        iniS = 2*n-2;
        for(int i=1;i<=n;i++){
             //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=0;j<iniS;j++){
                System.out.print(" ");
            }
            //stars
             for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            iniS -=2;
            System.out.println();
        }
    }
}
