
//Row wise and column wise sorted

package Binary_Search;

import java.util.Arrays;

public class Matrix_Array{
        public static void main(String[] args) {
            int [][] arr= {{10,20,30,40},{15,25,35,45},{28,29,37,49},{33,34,38,50}};
            int target = 10;
            System.out.print(Arrays.toString(search(arr, target)));

        }
        static int[] search(int[][] arr , int target){
            int[] x = {1,-1};
            int r =0; int c=arr[1].length-1;
            while(r<arr.length && c>=0){
                if(arr[r][c]==target){
                    x[0]=r ; x[1]=c;
                    return x ;
                }
                else if(arr[r][c]<target){
                    r++;
                }
                else{c--;}
            }
            return x;
        }
    }
