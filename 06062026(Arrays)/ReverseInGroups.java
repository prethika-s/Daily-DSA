import java.util.*;
package 06062026(Arrays);
class ReverseInGroups{
    public void reverseInGroups(int[] arr, int k) {
        // code here
        int N = arr.length;
        int left = 0;
        int right = k-1;
        if(right>N-1) right = N-1;
        while(right<N){
            reverse(arr, left, right);
            if(right==N-1) return;
            left = right+1;
            right = right+k;
            if(right>=N){
                right = N-1;
            }
        }
    }
    public void reverse(int[] arr, int left, int right){
        int l = left;
        int r = right;
        while(l<r){
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
}