public class Pascal{
    public static void main(String[] args) {
        int n=5;
        int space =n-1;
        // simple Pascal
        for (int i=0;i<n;i++){
            for(int j=0;j<space ;j++){
                System.out.print(" ");
            }
            space--;
            int val=1;
            for (int k=0;k<=i;k++){
                System.out.print(val+" ");
                val=val*(i-k)/(k+1);
            }
            System.out.println();


        }
        // reverse pascal
        for (int i=n-1;i>=0;i--){
            for(int j=0;j<n-i-1 ;j++){
                System.out.print(" ");
            }
            space--;
            int val=1;
            for (int k=0;k<=i;k++){
                System.out.print(val+" ");
                val=val*(i-k)/(k+1);
            }
            System.out.println();
        }
    }
}