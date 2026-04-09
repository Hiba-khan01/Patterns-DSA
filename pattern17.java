import java.util.Scanner;

public class pattern17 {
     public static void main(String[] args) {
         Scanner scn = new Scanner(System.in);
        System.out.println("enter a no:");
        int n = scn.nextInt();
         for(int i=0;i<n;i++){
        //spaces
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            //characters
            char ch ='A';
            int breakpoint = (2*i+1)/2;
            for(int j=1;j<=2*i+1;j++){
                System.out.print(ch);
                if(j<=breakpoint)
                    ch++;
                else 
                    ch--;
            }
            //spaces
            for(int j=0;j<5-i-1;j++){
                System.out.print(" ");
            }
        System.out.println();
        } 
    }
    
}

