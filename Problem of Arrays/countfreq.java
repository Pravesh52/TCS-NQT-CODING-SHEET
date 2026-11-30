
public class countfreq {
    public static void main(String[] args) {
        int arr[]={4,8,5,5,2,7,3,8};

        
        int freq[]=new int[arr.length];
        
        for(int i=0;i<arr.length;i++){
            if(freq[i]==-1){
                continue;
            }
            int count=1;

            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    freq[j]=-1;
                }
            }

            freq[i]=count;

            System.out.println(arr[i]+" "+count);

        }
    }
    
}
