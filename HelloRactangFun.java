public class HelloRactangFun {
    public static void PrintHolloRactangle(int totalRow, int totalCul) {
        for(int i=1;i<=totalRow;i++){
            for(int j=1;j<=totalCul;j++){
                if(i==1 || i==totalRow || j==1 || j==totalCul){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        PrintHolloRactangle(4, 6);
    }
}
