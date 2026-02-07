import java.util.*;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> hs1 = new HashSet<>();
        HashSet<Integer> hs2 = new HashSet<>();
        HashMap<Integer,Integer> hmi = new HashMap<>();
        for(int i=0;i<nums1.length;i++){
            hs1.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            hs2.add(nums2[i]);
        }
        for(Integer key1 : hs1){
            hmi.put(key1,hmi.getOrDefault(key1,0)+1);
        }
        for(Integer key2 : hs2){
            hmi.put(key2,hmi.getOrDefault(key2,0)+1);
        }
        
        ArrayList<Integer> arr = new ArrayList<>();
        int i=0;
        for(Integer key : hmi.keySet()){
            if(hmi.get(key)>1){
                
                arr.add(key);
                i++;
            }
        }
        int result[] = new int[i];
        for(int j=0;j<i;j++){
            result[j]=arr.get(j);
        }
        return result;
    }
}