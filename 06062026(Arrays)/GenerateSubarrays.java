import java.util.*;
package 06062026(Arrays);
class GenerateSubarrays{
    public List<List<Integer>> getSubArrays(int[] arr) {
        // code here
        int N = arr.length;
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0; i<N; i++){
            List<Integer> temp = new ArrayList<>();
            for(int j=i; j<N; j++){
                temp.add(arr[j]);
                result.add(new ArrayList<>(temp));
            }
        }
        return result;
    }
    public static void main(String[] args){
        int[] arr = new int[]{2,3,4,5,6,7};
        List<List<Integer>> result = isSortedBrute(arr);
    }
}