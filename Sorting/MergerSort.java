import java.util.Arrays;
public class MergerSort {
    public static void main(String[] args) {
        int[] arr ={2,5,1,5,8,4,6,4};
        arr = mergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static int[] mergeSort(int[] arr,int s,int e){
        if(s==e){
            return new int[]{arr[s]};
        }
        int m = s + (e-s)/2;
        int[] first = mergeSort(arr,s,m);
        int[] second = mergeSort(arr,m+1,e);
        return merge(first,second);
    }

    static int[] merge(int[] first,int[] second){

        int[] mix =
                new int[first.length+second.length];

        int i=0,j=0,k=0;

        while(i<first.length &&
              j<second.length){

            if(first[i]<second[j]){
                mix[k]=first[i];
                i++;
            }
            else{
                mix[k]=second[j];
                j++;
            }
            k++;
        }

        while(i<first.length){
            mix[k]=first[i];
            i++;
            k++;
        }

        while(j<second.length){
            mix[k]=second[j];
            j++;
            k++;
        }

        return mix;
    }
}