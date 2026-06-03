package Binary_Search;

//Ceiling - To find smallest number that is greater or equal to the targeted number
public class Ceiling {
    public static void main(String[] args) {
      int[] arr = {1,2,4,6,7,12,16,23,56,89,99};  //Sorted Array - binary search | Thats it
        int target =4;
        System.out.print(ceil(arr,target));
    }

   public static int ceil(int[] arr, int target){ 
     int start = 0;
     int end = arr.length-1;

     while(start<=end){
       int mid = start+(end-start)/2;
       if(arr[mid]>target){
        end=mid-1;
       }
       else if(arr[mid]<target){
        start = mid +1;
       }

       else{return arr[mid];}
     }

     return arr[start];

    }


}
