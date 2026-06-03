//To find the  first and last occurence element of the sorted array

package Binary_Search;

public class Position {
    public static void main(String[] args) {
        int[] arr={1,2,4,5,5,5,6,7,8,8,9};
        int target = 5;
        int x =find(arr,target,true);
        int y = find(arr,target,false);
        System.out.print(x+" "+y);
    }

    static int find(int[]arr , int target, boolean fromStart){
          int ans = -1;
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]>target){end = mid-1;}
            else if(arr[mid]<target){start = mid +1;}
            else { ans = mid;
                if(fromStart){end = mid-1;
                  
                }
                else{start =mid+1;}
                }
    }
     return ans;
    
}

}
