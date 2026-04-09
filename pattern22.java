import java.util.*;
public class pattern22 {
   public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("enter a no:");
        int n = scn.nextInt();
        for(int i=0;i<2*n-1;i++){
            for(int j=0;j<2*n-1;j++){
                int top =i;
                int left = j;
                int right = (2*n-2)-j;
                int bottom = (2*n-2)-i;
                System.out.print(n-Math.min(Math.min(top,bottom),Math.min(left,right)));
            }
            System.out.println();
        }
    }
}
