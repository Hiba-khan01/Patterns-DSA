import java.util.Scanner;

public class pattern14 {
    public static void main(String[] args) {
         Scanner scn = new Scanner(System.in);
        System.out.println("enter a no:");
        int n = scn.nextInt();

        for(int i=0;i<n;i++){
            for(char ch='A';ch<='A'+i;ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    
}
