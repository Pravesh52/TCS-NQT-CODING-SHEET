public class nonrepeating {
    public static void main(String[] args) {
        int arr[]={1,5,8,6,4,3,5};

        for(int i=0;i<arr.length;i++){
            int count=1;
            // boolean duplicats=false;

            if(arr[i]==-1){
                continue;
            }
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    arr[j]=-1;
                
                }
            }

            if(count==1){
                System.out.println(arr[i]+" "+count+" times");
            }
           

        }
    }
    
}
