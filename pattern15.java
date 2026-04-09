import java.util.Scanner;

public class pattern15 {
     public static void main(String[] args) {
         Scanner scn = new Scanner(System.in);
        System.out.println("enter a no:");
        int n = scn.nextInt();

        for(int i=n;i>=0;i--){
            for(char ch='A';ch<='A'+i;ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    
}

