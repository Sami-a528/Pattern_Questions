public class SolidRhombs {
    public static void Pattern(int n) {
        for(int i=1;i<=n;i++){
            //Spaces
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }
            //Star
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Pattern(10);
    }
}
