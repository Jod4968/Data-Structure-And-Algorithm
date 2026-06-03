package Recursion;
import java.util.Arrays;
public class SelectionSort {
    public static void main(String[] args) {
        int arr[] = {3,6,2,6,9,3};
        Selection(arr, arr.length-1, 0, 0);
        System.out.println(Arrays.toString(arr));}   
    static void Selection(int[] arr , int r , int c , int max){
        if(r==0){return ;}
        if(c<=r){if(arr[c]>arr[max]){max=c;}
                Selection(arr,r,c+1,max);  }      
        else{     int temp = arr[r];
                  arr[r] = arr[max];
                  arr[max] =temp;
                      Selection(arr, r-1, 0, 0);}
       }
}
