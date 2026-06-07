import java.util.*;
package 07062026(ArraysMedium);
class SortedSubarrayswith3Elements {
    public ArrayList<Integer> find3Numbers(int[] arr) {
        int N = arr.length;
        if(N<3) return new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();
        result.add(Integer.MAX_VALUE);
        result.add(Integer.MAX_VALUE);
        int thirdValue = Integer.MAX_VALUE;
        boolean found = false;
        for(int i=0; i<N; i++){
            int curr = arr[i];
            if(result.get(0)>=curr){
                result.set(0,curr);
            }else if(result.get(1)>=curr){
                result.set(1,curr);
            }else{
                thirdValue = curr;
                found = true;
                break;
            }
        }
        if(found){
            int first = Integer.MAX_VALUE;
            ArrayList<Integer> strictOrderedResult = new ArrayList<>();
            for(int num : arr){
                if(num<=first){
                    first = num;
                }else if(num<thirdValue){
                    strictOrderedResult.add(first);
                    strictOrderedResult.add(num);
                    strictOrderedResult.add(thirdValue);
                    return strictOrderedResult;
                }
            }
        }
        return new ArrayList<>();
    }
}
