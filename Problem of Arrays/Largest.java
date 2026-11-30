// package Problem of Arrays;

public class Largest {
    public static void main(String[] args) {
        int arr[]={4,8,5,2,9,3,7};

        int largest=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
    
}
