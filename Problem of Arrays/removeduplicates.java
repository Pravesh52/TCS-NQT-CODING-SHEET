public class removeduplicates {
    public static void main(String[] args) {
        int arr[]={1,5,8,7,6,5,1};

        
        // int result[]=new int[arr.length];
        int index=0;
        
        for(int i=0;i<arr.length;i++){
            boolean isfind =false;
            for(int j=0;j<index;j++){
                if(arr[i]==arr[j]){
                    isfind=true;
                    break;
                }
            }
            if(!isfind){
                arr[index]=arr[i];
                index++;
            }
            
        }

       

        

        for(int i=0;i<index;i++){
            System.out.println(arr[i]);
        }
    }
    
}
