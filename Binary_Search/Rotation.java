// Two approach to do soo  1. find pivot(largest number) - from where your next numbers are in ascending order
                          //after getting pivot wewill get two sorted array and then we can easily apply binary search there
                          // To find pivot - we have to find when mid > mid+1 
                          //  OR
                          //  start> middle element - in this case , all elem from mid will  be smaller then start .. Hence , we can ignore em since we are looking for peak.
                                 //so end = mid -1
                          // OR
                          //  start<middle element - in this case , Hence, we can ignore start here
                                // so start = mid +1
                  //This shii is not works for duplicate numbers in an array               

                  
  public class Rotation{
 static  int Rotated(int arr[]){
      int start = 0;
      int end=arr.length-1;
      while(start<=end){
       int mid = start + (end-start)/2;
       if(mid<end&&arr[mid]>arr[mid+1]){
              return mid; 
       }
       if(mid > start && arr[mid]<arr[mid-1]){
              return mid-1;
       
       }

       if(arr[mid]<=arr[start]){end=mid-1;}
       else{start= mid+1;}

       //if elem at mid start and end are equal , skipping duplicate
       //firstly we hv to check whether start and end is pivot
       if(arr[mid] == arr[start] && arr[mid] == arr[end]){
              // checking whetehr start is pivot
             if(arr[start]>arr[start+1]){return start;}
              start++;
              //checking whether end is pivot
              if(arr[end]<arr[end-1]){
              return end -1;
              }
              end--;} 
       

       //left side is sorted , so pivot should be in right
       else if(arr[start]<arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])){
          start = mid+1;
      }
      else{end = mid -1;}}
      return -1;

 }

 //By this we will get pivot then we can easily apply binary search from 0 to pivot(ascending) and then pivot to  end-1 (Decending)


 //if pivot = target , return pivot
 //if pivot>target , end = pivot -1
 // if pivot<target , start = pivot +1


}                