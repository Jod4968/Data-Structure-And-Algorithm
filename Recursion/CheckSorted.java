package Recursion;
//To check if array is sorted or not
public class CheckSorted {
    public static void main(String[] args) {
        int[] arr={1,2,3,3,4,5,6,8,9};
        if(isSorted(arr, arr.length-1)){System.out.println("Ttue");}
        else{System.out.println("False");}
    }

    static boolean isSorted(int[] arr , int n){
        if(n<1){return true;}

       if(arr[n]>=arr[n-1]&& isSorted(arr,n-1)){return true;}
       else{return false;}
    }
} 
