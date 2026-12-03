class Solution:
    def maxAreaOfIsland(self, grid: List[List[int]]) -> int:
        rows = len(grid)
        cols = len(grid[0])
        dirs = [[-1,0],[1,0],[0,-1],[0,1]]
        visited = set()
        area = 0
        for row in range(rows):
            for col in range(cols):
                
                if(grid[row][col]==1 and (row,col) not in visited):
                    visited.add((row,col))
                    count = 1
                    q = deque()
                    q.append((row,col))
                    while q:
                        r,c = q.popleft()
                        for dr,dc in dirs:
                            nr = r+dr
                            nc = c+dc
                            if(0<=nr<rows and 0<=nc<cols and grid[nr][nc]==1 and (nr,nc) not in visited):
                                count+=1;
                                visited.add((nr,nc))
                                q.append((nr,nc))
                    area = max(area,count)
        return area