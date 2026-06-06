import java.util.*;
package 06062026(Arrays);
class Rotate {
    static void rotateArr(int arr[], int d) {
        // code here
        int N = arr.length;
        d %= N;
        reverse(arr,0,d-1);
        reverse(arr,d,N-1);
        reverse(arr,0,N-1);
    }
    public static void reverse(int arr[], int left, int right){
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
     public static void main(String[] args){
        int[] arr = new int[]{2,3,4,5,6,7};
        rotateArr(arr);
    }
}