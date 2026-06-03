public class SelectionSort {
    public static void main(String[] args) {
        int arr[]={1,4,6,3,7,0,12,34,77};
        int length = arr.length;
        sort(arr,length);
         for(int i=0;i<length;i++){
      System.out.print(arr[i] + " "     );
    }
    }

    public static void sort(int arr[] , int length){
        int i,j,max;
        for( i=0; i<length;i++){ max = 0;
            for(j=0;j<length-i;j++){
                 if(arr[j]>arr[max]){max = j;}
            }
            int temp = arr[max];
             arr[max]= arr[length-i-1];
             arr[length-i-1] = temp;      
         }
    }
}