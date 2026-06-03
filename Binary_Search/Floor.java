package Binary_Search;

//Floor basically means - biggest number which is smaller or equal to targetted number

import java.util.Scanner;

public class Floor {
    public static int floor(int[] arr , int target){
        int start = 0;
        int end =arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
             if(target>arr[mid]){start = mid+1;}
             else if(target<arr[mid]){end = mid -1;}
             else{ return arr[mid];}
        } 
           return arr[end];
    }
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       int[] x = {1,2,4,55,66,77,88,99,121,343}; 
       System.out.print("Enter the targetted element : ");
       int target = scanner.nextInt();
       System.out.println("Your answer of floor is : "+ floor(x,target));
    }
}
