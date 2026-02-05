import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int A=sc.nextInt();
        int B=sc.nextInt();
        int N=sc.nextInt();
        int K=sc.nextInt();
        int min=Integer.MAX_VALUE;
        int bestseed=0;
        for(int i=A;i<=B;i++)
        {
            Random random=new Random(i);
            int curr=0;
            for(int j=0;j<N;j++)
            {
                int val=random.nextInt(K);
                if(val>curr)
                    curr=val;
            }
            if(curr < min)
            {
                min=curr;
                bestseed=i;
            }

        }
        System.out.println(bestseed);
        System.out.println(min);


    }
}