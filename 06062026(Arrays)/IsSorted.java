import java.util.*;
package 06062026(Arrays);
class IsSorted{
    public boolean isSortedBrute(int[] arr) {
        // code here
        int[] sortedArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sortedArr);
        for(int i=0; i<arr.length; i++){
            int a=arr[i];
            int b = sortedArr[i];
            if(a!=b) return false;
        }
        return true;
    }
    public boolean isSortedOptimal(int[] arr){
        int N = arr.length;
        for(int i=0; i<N-1; i++){
            if(arr[i]>arr[i+1]) return false;
        }
        return true;
    }
    public static void main(String[] args){
        int[] arr = new int[]{2,3,4,5,6,7};
        boolean flag1 = isSortedBrute(arr);
        boolean flag2 = isSortedOptimal(arr);
    }
}