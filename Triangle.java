import java.util.Scanner;

public class Triangle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Row Number");
        int R = sc.nextInt();
        System.out.println("Enter Column Number");
        int C = sc.nextInt();
        for(int i=1;i<=R;i++){
            for(int j=1;j<=C;j++){
                if(j<=i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}