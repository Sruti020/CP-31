import java.util.*;
public class JellyfishAndUndertale{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long a=sc.nextInt();
            long b=sc.nextInt();
            int n=sc.nextInt();
            long x[]=new long[n];
            for(int i=0;i<n;i++){
                x[i]=sc.nextLong();
            }
            long sec=0;
            for(int i=0;i<n;i++){
                sec+=Math.min(x[i], a-1);
            }
            sec+=b;
            System.out.println(sec);
        }
        sc.close();
    }
}