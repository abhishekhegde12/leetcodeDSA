class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<2;j++){
                int n=edges[i][j];
                map.put(n,map.getOrDefault(n,0)+1);
            }
        }
        System.out.println(map);
        for(Map.Entry<Integer,Integer>i:map.entrySet()){
            if(edges.length==2 && i.getValue()==1)
                continue;
            if(i.getValue()==edges.length-1 || i.getValue()==edges.length)
                return i.getKey();
        }
        return 0;
    }
}