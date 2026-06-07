import java.util.*;
package 07062026(ArraysMedium);
class MajorityElement2 {
    public ArrayList<Integer> findMajority(int[] arr) {
        // Code here
        int N = arr.length;
        ArrayList<Integer> result = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<N; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int freq = entry.getValue();
            if(freq>(N/3)) result.add(entry.getKey());
        }
        Collections.sort(result);
        return result;
    }
}