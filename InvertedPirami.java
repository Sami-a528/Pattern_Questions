public class InvertedPirami {
    public static void PrintPiramid(int ToRow, int ToCul) {
        for(int i=1;i<=ToRow;i++){
            for(int j=1;j<=ToCul;j++){
                if(j>=41-i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        PrintPiramid(40, 40);
    }
}
