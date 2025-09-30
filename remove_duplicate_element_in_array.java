import java.util.*;
public class remove_duplicate_element_in_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int c=0;
        for(int i=0;i<n;i++){
            if(arr[i]>arr[c]){
                arr[c+1]=arr[i];
                c++;
            }
        }
        for(int i=0;i<=c;i++)
        System.out.println(arr[i]);
        sc.close();
    }
}
