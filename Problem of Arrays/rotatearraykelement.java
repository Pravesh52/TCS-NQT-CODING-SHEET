

public class rotatearraykelement {

    public void reverse(int left,int right,int arr[]){
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }

    }

    public static void main(String[] args) {
        rotatearraykelement r=new rotatearraykelement();
        int arr[]={1,2,3,4,5,6,7};
        int k=3;
        int n=arr.length;

        r.reverse(0, n-1, arr);

        r.reverse(0, k-1, arr);

        r.reverse(k, n-1, arr);
        
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

        

        
    }

    
}
