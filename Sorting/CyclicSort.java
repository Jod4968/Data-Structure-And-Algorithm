public class CyclicSort {
    public static void main(String[] args) {
        int[] arr={1,5,3,6,2,4};
       int i=0;
       while(i<arr.length){
        int correct = arr[i]-1;
        if(arr[i]!=arr[correct]){
            int temp =  arr[i];
            arr[i] = arr[correct];
            arr[correct] = temp;
        }
        else{i++;}
       }


       for(int k =0;k<arr.length;k++){
        System.out.print(arr[k]+ " ");

       }
        }
    }

