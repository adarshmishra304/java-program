import java.util.*;
public class Linear_search {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int t=sc.nextInt();
        int i;
        for( i=0;i<n;i++){
            if(arr[i]==t){
                System.out.println("Found at position :"+(i+1));
                break;
            }
        }
        if(i==n){
            System.out.println("Not found");
        }
    }
}
