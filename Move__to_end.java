import java.util.*;
public class Move__to_end {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();

        }
        int j=0;
        for(int i=0;i<n;i++){
            if(arr[i]==0&& j==0){
                j=i;
            }
            else if(arr[i]!=0 && j!=0){
                int t=arr[i];
                arr[i]=arr[j];
                arr[j]=t;
                j++;
            }

        }
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
    
}