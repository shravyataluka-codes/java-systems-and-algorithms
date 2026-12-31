import java.util.*;
class MissingNumber{
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        int n = s.nextInt();
        int a[] = new int[n-1];
        for(int i = 0;i<n-1;i++){
            a[i]=s.nextInt();
        }

        long  ans =0;
        long sum = 0;
        for(int i =1;i<=n;i++){
            sum+=i;
        }

        for(int i = 0;i<a.length;i++){
            ans+=a[i];
        }
        System.out.println(sum-ans);
    }
}
