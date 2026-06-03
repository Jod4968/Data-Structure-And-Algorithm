public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {2,45,-34,-45,-1,454,34,67};
        for (int i = 0; i < arr.length-1; i++) {
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    int swap = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1]  = swap;
                }
                else{break;}
            }    
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
            
    
    }
}
}
