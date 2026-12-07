import java.io.*;
import java.util.*;

public class Main {
	
	static int N;
	static int K;
	static int[][] jwelries;
	static TreeMap<Integer, Integer> tree;
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		/*
		 * 수용량이 작은 가방부터 greedy하게 채운다
		 * 보석을 value 순, 무게 순으로 정렬
		 * 가방을 수용량 기준으로 오름차순으로 pq에 담기
		 * 보석을 순회하며 pq에서 최소 수용 가능한 (보석 무게보다 크거나 같은) 가방을 찾기
		 * 찾으면 값어치 카운트하기
		 */
		
		N = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());
		
		jwelries = new int[N][2];
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			int w = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());
			jwelries[i][0] = w;
			jwelries[i][1] = v;
		}
		Arrays.sort(jwelries, 
				(o1, o2) -> 
		(o1[1] == o2[1] ? Integer.compare(o1[0], o2[0]) : -1 * Integer.compare(o1[1], o2[1])));
		
		tree = new TreeMap<>();
		for (int i = 0; i < K; i++) {
			int c = Integer.parseInt(br.readLine().trim());
			tree.merge(c, 1, Integer::sum);
		}
		
		long answer = greedy();
		System.out.println(answer);
	}
	
	static long greedy() {
		long cnt = 0;
		
		for (int i = 0; i < N; i++) {
			int w = jwelries[i][0];
			int v = jwelries[i][1];
			
			Integer c = tree.ceilingKey(w);
			if (c == null) continue;
			cnt += v;
			int rem = tree.get(c);
			if (rem == 1) tree.remove(c);
			else tree.put(c, rem - 1);
		}
		return cnt;
	}
}
