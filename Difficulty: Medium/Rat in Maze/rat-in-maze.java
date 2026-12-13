class Solution {
    public static void all_ways(int i, int j, int[][] maze, String way, ArrayList<String> f_l){
        
        if(i < 0 || j < 0 || i >= maze.length || j >= maze[0].length || maze[i][j] == 0) return;
        if(i == maze.length -1 && j == maze[0].length - 1){
            f_l.add(way);
            return;
        }
        
        maze[i][j] = 0;
        all_ways(i+1,j,maze,way+"D",f_l);
        all_ways(i,j-1,maze,way+"L",f_l);
        
        all_ways(i,j+1,maze,way+"R",f_l);
        all_ways(i-1,j,maze,way+"U",f_l);
        maze[i][j] = 1;
    }
    public ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        int n = maze.length;
        ArrayList<String> f_l = new ArrayList<>();
        if(maze[0][0] == 1){
            all_ways(0,0,maze,"",f_l);
        }
        return f_l;
        
    }
}