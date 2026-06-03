package Binary_Search;

public class BinarySearch{
    public static void main(String[] args) {
        int[] arr = {1,2,3,5,7,11,32,67,99,121};
        int target = 67;
        int start =0;
        int end = arr.length-1;
        while(start<=end){
            int middle = start+ (end-start)/2;
            if(arr[middle] > target){
               end=middle-1;
            }

            else if(arr[middle]<target){
                start = middle+1;
            }

            else{System.out.println("Element found at index " + middle);
                System.exit(0);
            }
       }
       System.out.println("Not found");
        System.exit(0);
    }
}