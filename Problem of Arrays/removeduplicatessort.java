import java.util.Scanner;

public class removeduplicatessort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the size of array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
             arr[i]=sc.nextInt();
        }

        // int result[]=new int[n];
        int index=0;

        for(int i=1;i<arr.length;i++){
           if(arr[index]!=arr[i]){
            index++;
            arr[index]=arr[i];
           }
        }



        System.out.println("Print Array: ");
        for(int i=0;i<=index;i++){
            System.out.println(arr[i]);
        }




    }
}
