import java.util.*;
class Selection_sort{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<n-1;i++){
            int f=arr[i];
            int c=i;
           for(int j=i;j<n;j++){
            if(f>arr[j])
            {
                f=arr[j];
                c=j;
            }

           }
           int temp = arr[i];
           arr[i]=f;
           arr[c]=temp;
        }
        System.out.println(Arrays.toString(arr));
        sc.close();
        }
    }
