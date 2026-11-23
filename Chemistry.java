import java.util.*;
public class Chemistry{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            String s=sc.next();
            int freq[]=new int[26];
            for(int i=0;i<n;i++){
                freq[s.charAt(i)-'a']++;
            }
            int oddCnt=0;
            for(int i=0;i<26;i++){
                if(freq[i]%2!=0) oddCnt++;
            }
            if(oddCnt<=k+1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
        sc.close();
    }
}