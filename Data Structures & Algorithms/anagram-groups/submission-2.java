class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
        for(String S: strs){
            char[]arr=S.toCharArray();
             Arrays.sort(arr);
             String key=new String(arr);
             map.putIfAbsent(key,new ArrayList<>());
             map.get(key).add(S);
             
        }
        return new ArrayList<>(map.values());
    }
}
