package Recursion;

public class LinearSearch {
    public static void main(String[] args) {
        int[]arr={2,4,7,3,5,9,6,7};
        int target =4;

        if(search(arr,target,arr.length-1)==-1){ System.out.println("Not");}
        else{System.out.println("Yeah");} }
    
    static int search(int[]arr , int target , int n){
       if(n<1){if(arr[n]==target){return n;}
                        else{return -1;}}
       if(target == arr[n]){return n;}
       else{return search(arr,target,n-1);}
        
    
    }
}