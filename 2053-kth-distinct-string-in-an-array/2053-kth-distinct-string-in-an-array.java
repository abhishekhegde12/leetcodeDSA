class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
        
        for(String s:arr)
            map.put(s,map.getOrDefault(s,0)+1);
        System.out.println(map);
        
        int count=0;
        for(Map.Entry<String,Integer> i:map.entrySet()){
            if(i.getValue()==1)count++;
            if(count==k)return i.getKey();
        }
        return "";
    }
}