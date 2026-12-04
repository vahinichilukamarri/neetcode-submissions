class Solution:
    def networkDelayTime(self, times: List[List[int]], n: int, k: int) -> int:
        dist = [float('inf')]*(n+1)
        dist[k] = 0
        heap = [(0,k)]
        graph = [[] for _ in range(n+1)]
        for u,v,w in times:
            graph[u].append((v,w))
        while heap: 
            curr_dist, node = heapq.heappop(heap)
            if(curr_dist>dist[node]):
                continue
            for n,w in graph[node]:
                new_dist = curr_dist+w
                if(new_dist<dist[n]):
                    dist[n] = new_dist
                    heapq.heappush(heap,(new_dist,n))
        ans = max(dist[1:])
        return ans if(ans!=float('inf')) else -1