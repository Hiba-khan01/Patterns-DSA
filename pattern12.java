import java.util.*;
public class pattern12 {
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        System.out.println("enter a no:");
        int n = scn.nextInt();

        int space = 2*(n-1);
        for(int i=1;i<=n;i++){
            //numbers
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            //spaces
            for(int j=1;j<=space;j++){
                System.out.print(" ");
            }
            //numbers
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();
            space -= 2;
        }   
    }
}
