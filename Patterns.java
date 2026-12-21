public class Pattern {
    public static void main(String[] args) {
        int i,j,k;
        for(i=0;i<5;i++){
            for(j=0;j<5-i;j++){
                System.out.print(" ");
            }
            for(k=0;k<=i;k++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("\n\n");
     for(i=5;i>0;i--){
        for(j=0;j<=5-i;j++){
            System.out.print(" *");
        }
        System.out.println();
     }
     System.out.println("\n\n");
     for(i=0;i<=5;i++){
        for(j=5;j>=i;j--){
            System.out.print(" *");
        }
        System.out.println();
     }
}
}