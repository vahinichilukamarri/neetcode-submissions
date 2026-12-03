class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        rows = len(grid)
        cols = len(grid[0])
        visited = set()
        count = 0
        dirs = [(-1,0),(1,0),(0,-1),(0,1)]
        for r in range(rows):
            for c in range(cols):
                if grid[r][c]=='1' and (r,c) not in visited:
                    count+=1
                    q = deque()
                    visited.add((r,c))
                    q.append((r,c))
                    while q:
                        row, col = q.popleft()
                        for dr, dc in dirs:
                            nr = row+dr
                            nc = col+dc
                            if(0<=nr<rows and 0<=nc<cols and grid[nr][nc]=="1"
                                and (nr,nc) not in visited):
                                visited.add((nr,nc))
                                q.append((nr,nc))
        return count

                            