import java.util.Scanner;

public class pattern20 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("enter a no:");
        int n = scn.nextInt();
        int spaces = 2*n-2; 
        for(int i=1;i<=2*n-1;i++){
            int stars = i;
            if(i>n)
                stars = 2*n-i; 
            //stars
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1;j<=spaces;j++){
                System.out.print(" ");           
            }
            //star
            for(int j=1;j<=stars;j++){
                System.out.print("*");
            }
            System.out.println();
            if(i<n)
                spaces -=2;
            else
                spaces +=2;
        }
    }
}