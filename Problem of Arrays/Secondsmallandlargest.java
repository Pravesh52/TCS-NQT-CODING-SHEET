// package Problem of Arrays;

public class Secondsmallandlargest {
    public static void main(String[] args) {
        int arr[]={5,8,6,7,9,4,3};
        int largest=arr[0];
        int Secondlargest=arr[0];


        int smallest=arr[0];
        int SecondSmallest=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                Secondlargest=largest;
                largest=arr[i];
            }else if(arr[i]!=largest && arr[i]>Secondlargest){
                Secondlargest=arr[i];
            }
        }

        System.out.println("SecondLargest: "+Secondlargest);

        System.out.println();

        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                SecondSmallest=smallest;
                smallest=arr[i];
            }else if(arr[i]!=smallest && arr[i]<SecondSmallest){
                SecondSmallest=arr[i];
            }
        }
        System.out.println("Second Smallest: "+SecondSmallest);
    }
}
