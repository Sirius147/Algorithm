import java.io.*;
import java.util.*;

public class Main {
	
	static int N;
	static int M;
	static int[][] board;
	static int empties;
	static int maxEmpties;
	
	static List<int[]> emptySpaces;
	static Deque<int[]> deq;
	static boolean[][] visited;
	
	static int[] dr = {-1, 1, 0, 0};
	static int[] dc = {0, 0, -1, 1};
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		/*
		 * 벽을 세울 위치 3개 정하고 bfs
		 * 빈공간, 바이러스 공간 담을 자료구조
		 * 빈공간 개수 카운트
		 */
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		board = new int[N][M];
		deq = new ArrayDeque<>();
		emptySpaces = new ArrayList<>();
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for (int j = 0; j < M; j++) {
				board[i][j] = Integer.parseInt(st.nextToken());
				if (board[i][j] == 2) deq.offer(new int[] {i,j});
				else if (board[i][j] == 0) emptySpaces.add(new int[] {i,j}); 
			}
		}
		empties = emptySpaces.size() - 3;
		maxEmpties = 0;
		for (int i = 0; i < emptySpaces.size(); i++) {
			for (int j = i + 1; j < emptySpaces.size(); j++) {
				for (int k = j + 1; k < emptySpaces.size(); k++) {
					int[] empty1 = emptySpaces.get(i);
					int[] empty2 = emptySpaces.get(j);
					int[] empty3 = emptySpaces.get(k);
					board[empty1[0]][empty1[1]] = 1;
					board[empty2[0]][empty2[1]] = 1;
					board[empty3[0]][empty3[1]] = 1;
					Deque<int[]> temp = new ArrayDeque<>();
					temp.addAll(deq);
					bfs(temp);
					board[empty1[0]][empty1[1]] = 0;
					board[empty2[0]][empty2[1]] = 0;
					board[empty3[0]][empty3[1]] = 0;
				}
			}
		}
		
		System.out.println(maxEmpties);
	}
	
	static void bfs(Deque<int[]> deq) {
		visited = new boolean[N][M];
		for (int[] idx: deq) {
			visited[idx[0]][idx[1]] = true;
		}
		int cnt = empties;
		while (!deq.isEmpty()) {
			if (cnt <= maxEmpties) return;
			int[] idx = deq.pollFirst();
			int r = idx[0];
			int c = idx[1];
			
			for (int d = 0; d < dr.length; d++) {
				int nr = r + dr[d];
				int nc = c + dc[d];
				if (!isInRange(nr, nc) || board[nr][nc] == 1 || visited[nr][nc]) continue;
				visited[nr][nc] = true;
				cnt -= 1;
				deq.offerLast(new int[] {nr, nc});
			}
		}
		maxEmpties = cnt;
	}
	
	static boolean isInRange(int r, int c) {
		return (r >= 0 && r < board.length && c >= 0 && c < board[0].length);
	}
}
