import java.util.Scanner;

public class pattern18 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("enter a no:");
        int n = scn.nextInt();

        for(int i=0;i<=n;i++){
            for(char ch =(char)('E'-i);ch<='E';ch++){
                System.out.print(ch+" ");
            }
            System.out.println();
        }
    }
}
