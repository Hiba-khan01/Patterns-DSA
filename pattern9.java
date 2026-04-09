public class pattern9 {
    public static void main(String [] a){
       for(int i=0;i<5;i++){
        //spaces
            for(int j=0;j<5-i-1;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<(2*i+1);j++){
                System.out.print("*");
            }
            //spaces
            for(int j=0;j<5-i-1;j++){
                System.out.print(" ");
            }
        System.out.println();
        } 
        for(int i=0;i<5;i++){
        //spaces
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<10-(2*i+1);j++){
                System.out.print("*");
            }
            //spaces
            for(int j=0;j<1;j++){
                System.out.print(" ");
            }
        System.out.println();
        } 
    }
}
