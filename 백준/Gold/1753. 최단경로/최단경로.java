import java.io.*;
import java.util.*;

public class Main {
	
	static int V;
	static int E;
	static int I;
	
	static class Vertex implements Comparable<Vertex>{
		int idx;
		int w;
		
		Vertex(int idx, int w){
			this.idx = idx;
			this.w = w;
		}
		
		@Override
		public int compareTo(Vertex o) {
			return Integer.compare(this.w, o.w);
		}
	}
	
	static PriorityQueue<Vertex> pq;
	static int[] dists;
	static boolean[] visited;
	static Map<Integer, Map<Integer, Integer>> adjs;
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		V = Integer.parseInt(st.nextToken());
		E = Integer.parseInt(st.nextToken());
		I = Integer.parseInt(new StringTokenizer(br.readLine()).nextToken());
		
		pq = new PriorityQueue<>();
		dists = new int[V + 1];
		Arrays.fill(dists, Integer.MAX_VALUE);
		visited = new boolean[V + 1];
		adjs = new HashMap<>();
		
		for (int i = 0; i < E; i++) {
			st = new StringTokenizer(br.readLine());
			int s = Integer.parseInt(st.nextToken());
			int d = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());
			
			if (adjs.get(s) == null) {
				adjs.put(s, new HashMap<>());
				adjs.get(s).put(d, w);
			} else {
				if (adjs.get(s).get(d) == null) {
					adjs.get(s).put(d, w);
				} else if (adjs.get(s).get(d) > w) {
					adjs.get(s).replace(d,w);
				}
			}
		}
		
		dists[I] = 0;
		pq.offer(new Vertex(I, dists[I]));
		
		djikstra();
		
		for(int i = 1; i <= V; i++) {
			if (i == V) {
				if (dists[i] == Integer.MAX_VALUE) System.out.print("INF");
				else System.out.print(dists[i]);
				
			}
			else {
				if (dists[i] == Integer.MAX_VALUE) System.out.println("INF");
				else System.out.println(dists[i]);
			}
		}
	}
	
	static void djikstra() {
		
		int cnt = 0;
		while(!pq.isEmpty()) {
			if (cnt == V) break;
			
			Vertex vtx = pq.poll();
            int idx = vtx.idx;
			int dist = vtx.w;
            if (visited[idx]) continue;
			visited[idx] = true;
			cnt+=1;
			
			if (adjs.get(idx) == null) continue;
			for (Map.Entry<Integer, Integer> entry: adjs.get(idx).entrySet()) {
				int d = entry.getKey();
				int w = entry.getValue();
				if (visited[d]) continue;
				if (dist + w < dists[d]) {
					dists[d] = dist + w;
					pq.offer(new Vertex(d, dists[d]));
				}
			}
		}
	}
}
