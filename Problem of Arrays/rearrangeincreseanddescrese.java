

public class rearrangeincreseanddescrese {
    public static void main(String[] args) {
        int arr[]={2,8,3,4,1};

        // int increaseorder[]=new int[arr.length];

        int descreseorder[]=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[i]){
                    int temp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
                }
            }
        }
        
        for(int i=0;i<arr.length;i++){
            descreseorder[i]=arr[arr.length-1-i];
        }

        System.out.println("Increase order: ");

        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        System.out.println("Descrease order: ");
        for(int i=0;i<descreseorder.length;i++){
            System.out.println(descreseorder[i]);
        }


    }
}
