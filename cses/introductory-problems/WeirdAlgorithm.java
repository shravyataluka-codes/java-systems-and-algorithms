import java.util.*;
class WeirdAlgorithm{
    public static void main(String[] args) {
        Scanner s  = new Scanner(System.in);
        long  n = s.nextInt();
        while(true){
            if(n==1){
                System.out.print(n);
                break;
            }
            System.out.print(n+" ");
            if(n%2==0){
                n=n/2;
            }else{
                n = n*3+1;
            }

        }
    }
}