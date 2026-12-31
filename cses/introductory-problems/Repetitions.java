import java.util.*;
class Repetitions{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String str = s.next();
        int max = 1, ct =1;
        for(int i =0;i<str.length()-1;i++){
            if(str.charAt(i)==str.charAt(i+1)){
                ct++;
                max =  Math.max(max,ct);
            }
            else{
                ct = 1;
            }
        }
        System.out.println(max);

    }
}