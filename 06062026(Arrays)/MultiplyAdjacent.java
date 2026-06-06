import java.util.*;
package 06062026(Arrays);
class MultiplyAdjacent{
    public void updateArray(int[] arr) {
        // code here
        int N = arr.length;
        if(N==0 || N==1) return;
        int prev = arr[0];
        arr[0] = arr[0]*arr[1];
        for(int i=1; i<N-1; i++){
            int temp = arr[i];
            arr[i] = prev*arr[i]*arr[i+1];
            prev = temp;
        }
        arr[N-1]=arr[N-1]*prev;
    }
    public static void main(String[] args){
        int[] arr = new int[]{2,3,4,5,6,7};
        updateArray(arr);
    }
}