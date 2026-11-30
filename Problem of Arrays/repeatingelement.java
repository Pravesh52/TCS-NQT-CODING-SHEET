public class repeatingelement {
    public static void main(String[] args) {
        int arr[]={1,2,5,1,5,9,7};

        
        for(int i=0;i<arr.length;i++){
            int count=1;
            boolean isfind=false;

            if(arr[i]==-1){
                continue;
            }

            for(int j=i+1;j<arr.length;j++){

                if(arr[i]==arr[j]){
                    isfind=true;
                    count++;
                    arr[j]=-1;
                }
            }
            // System.out.println(arr[i]+" "+count+" times");
            if(count==2){
    
                System.out.println(arr[i]+" "+count+" times");
            }
        }
    }
    
}
