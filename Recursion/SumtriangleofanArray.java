package Recursion;

import java.util.Arrays;

public class SumtriangleofanArray{
   public static void main(String[] args) {
    int[] arr={2,4,7,3,6,9};
    perform(arr);
   }

   static void perform( int[] nums){
       if(nums.length<2){return;}
       
       int[] temp=new int[ nums.length-1];
       for(int i=0;i<nums.length-1;i++){
            temp[i]=nums[i]+nums[i+1];};
       perform(temp);
       System.out.println(Arrays.toString(temp));}
   }
