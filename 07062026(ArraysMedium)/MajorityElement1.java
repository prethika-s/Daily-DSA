import java.util.*;
package 07062026(ArraysMedium);
class MajorityElement1
{
    int majorityElement(int arr[]) {
        // code here
        int N = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<N; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int freq = entry.getValue();
            if(freq>(N/2)) return entry.getKey();
        }
        return-1;
    }
}