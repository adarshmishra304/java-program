import java.util.*;
public class Left_Rotate_arrey_by_n {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int a=sc.nextInt();
        a=a%n;
        // for(int i=0;i<a;i++){
        //     arr1[i]=arr[i];
        // }
        // for(int i=a;i<n;i++){
        //     arr[i-a]=arr[i];
        // }
        // for(int i=0;i<a;i++){
        //     arr[n-a+i]=arr1[i];
        // }
        rev(arr,0,a-1);
        rev(arr,a,n-1);
        rev(arr,0,n-1);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
    static void rev(int arr[],int a,int b){
        while(a<b){
            int t=arr[a];
            arr[a]=arr[b];
            arr[b]=t;
            a++;
            b--;
        }
    }
}
