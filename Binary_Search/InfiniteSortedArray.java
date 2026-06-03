// Find position of an element in a sorted array of infinite number
     // only way to do by moving in chunkss
     //stating from 1 and afterr every steps we will be doubling the size to check target , its literally the reverse binary search 
     //in this way , it will take logN steps in total 
package Binary_Search;
public class InfiniteSortedArray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10,11,23,56,88,99,553,776,889};
        int target = 56;
        System.out.println(ans(arr,target));
    }



    static int ans(int[] arr, int target){
        int start = 0;
        int end = 1;
        while(target>arr[end]){
            int temp = end +1;
        //   doubling the box size now   = end = previous end + size of box*2
        end = end +(end - start+1)*2; 
        start = temp;  
        
        
         }

        return binarySearch(arr, target,start , end);
    }
    static int binarySearch(int[] arr, int target,int start , int end){
        while(start<=end){
            int mid = start +(end - start)/2;
             if(arr[mid]>target){end = mid-1;}
            else if(arr[mid]<target){start = mid +1;}
            else {
               return mid;
                }
        }
        return -1;
    }
}
