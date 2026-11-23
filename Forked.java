import java.util.*;
public class Forked{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int xk=sc.nextInt();
            int yk=sc.nextInt();
            int xq=sc.nextInt();
            int yq=sc.nextInt();
            int moves[][]={
                {a, b},{a, -b},{-a, b},{-a, -b},{b, a},{-b, a}, {b, -a}, {-b, -a}
            };
            HashSet<String> set=new HashSet<>();
            for(int move[]: moves){
                int x=xk+move[0];
                int y=yk+move[1];
                set.add(x+","+y);
            }
            HashSet<String> queenSet=new HashSet<>();
            for(int move[]: moves){
                int x=xq+move[0];
                int y=yq+move[1];
                queenSet.add(x+","+y);
            }
            int count=0;
            for(String pos:queenSet){
                if(set.contains(pos)) count++;
            }
            System.out.println(count);
        }
        sc.close();
    }
}