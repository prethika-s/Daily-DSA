import java.util.*;
package 07062026(ArraysMedium);
class CountStrictlyIncreasing {
    public int countIncreasing(int[] arr) {
        // code here
        int N = arr.length;
        int left = 0;
        int count = 0;
        for(int right = 0; right<N; right++){
            if(right>0 && arr[right]<=arr[right-1]){
                left = right;
            }
            int windowSize = right - left+1;
            count += windowSize-1;
        }
        return count;
    }
}
