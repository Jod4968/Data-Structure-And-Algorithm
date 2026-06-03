//To find the peak of the mountain , i.e largest value in array 
package Binary_Search;

public class Peak {
    public static void main(String[] args) {
       int arr[]={1,2,3,3,4,5,6,7,8,12,14,19,23,25,30,33,12,11,10,5,6};
       System.out.println(peak(arr));
    }

    public static int peak(int[] arr){
        int start =0;
        int end = arr.length -1;

        while(start<end){
            int mid = start+ (end-start)/2;
            if(arr[mid]>arr[mid+1]){
                // that means you are in descending part
                end = mid;
            }
            else{
                ///you are in ascending part
                start = mid+1;
            }
        }
        //In the end start == end,as they always tries to find max element
         return start;
    }
    
}
