class Solution {
    public List<List<Integer>> farmland = new ArrayList<>();
    public int[][] findFarmland(int[][] land) {
        for(int i = 0;i<land.length;i++){
            for(int j = 0;j<land[i].length;j++){
                if(land[i][j]==1){
                    List<Integer> lst = new ArrayList<>();
                    lst.add(i);
                    lst.add(j);
                    dfs(land,i,j,lst);
                }
            }
        }
        return convertListOfListsToArray(farmland);
    }

    public void dfs(int[][] land, int row, int col,List<Integer> lst) {
        if(row >= land.length || col >= land[0].length){
            return;
        }
        if(land[row][col]==1){
            land[row][col] = 2;
            if(row +1 >= land.length && col +1 >= land[0].length){
                lst.add(row);
                lst.add(col);
                farmland.add(lst);
                return;
            }

            if((row+1 >= land.length && land[row][col+1] == 0)){
                lst.add(row);
                lst.add(col);
                farmland.add(lst);
                return;
            }

            if((col+1 >= land[0].length && land[row+1][col] == 0)){
                lst.add(row);
                lst.add(col);
                farmland.add(lst);
                return;
            }

            if((row+1 < land.length && col+1<land[0].length)  && (land[row+1][col]==0 && land[row][col+1] == 0)){
                lst.add(row);
                lst.add(col);
                farmland.add(lst);
                return;
            }
        }else{
            return;
        }
        dfs(land, row+1, col,lst);
        dfs(land, row, col+1,lst);
    }

    public int[][] convertListOfListsToArray(List<List<Integer>> listOfLists) {
        int numRows = listOfLists.size();
        int[][] array = new int[numRows][];

        for (int i = 0; i < numRows; i++) {
            List<Integer> rowList = listOfLists.get(i);
            int numCols = rowList.size();
            array[i] = new int[numCols];

            for (int j = 0; j < numCols; j++) {
                array[i][j] = rowList.get(j);
            }
        }

        return array;
    }
}