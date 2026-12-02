import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
	
	static int N;
	static int M;
	
	static int[] dr = {-1, 1, 0, 0};
	static int[] dc = {0, 0, -1, 1};
	
	static int[][] board;
	static boolean[][][] visited;
	
	static Deque<int[]> deq;
	
	static int answer;
	
	public static void main(String[] args) throws IOException {
		/*
		 * BFS
		 * 이동 경로 상에 장애물 발견 시, 부수기 또는 안 부수기
		 */
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		
		board = new int[N][M];
		visited = new boolean[2][N][M];
		for (int i = 0; i < N; i++) {
			String str = br.readLine().trim();
			for (int j = 0; j < M; j++) {
				board[i][j] = str.charAt(j) -'0';
			}
		}
		
		answer = Integer.MAX_VALUE;
		visited[0][0][0] = true;
		deq = new ArrayDeque<>();
		deq.offerLast(new int[] {0, 0, 1, 0});
		bfs();
		if (answer == Integer.MAX_VALUE) answer = -1;
		System.out.println(answer);
		
		
	}

	static void bfs() {
		
		while (!deq.isEmpty()) {
			int[] idx = deq.pollFirst();
			int r = idx[0];
			int c = idx[1];
			int cnt = idx[2];
			int crashed = idx[3];
			if (r == (N-1) && c == (M-1)) {
				answer = Math.min(answer, cnt);
			}
			for (int i = 0; i < dr.length; i++) {
				int nr = r + dr[i];
				int nc = c + dc[i];
				if (!isInRange(nr, nc) || visited[crashed][nr][nc]) continue;
				if ((board[nr][nc] == 1 && crashed == 0)) {
					visited[crashed][nr][nc] = true;
					deq.offerLast(new int[] {nr, nc, cnt+1, 1});
					continue;
				}
				if (board[nr][nc] == 0) {
					visited[crashed][nr][nc] = true;
					deq.offerLast(new int[] {nr, nc, cnt + 1, crashed});
				}
				
			}
		}
	}
	
	static boolean isInRange(int r, int c) {
		return (r >= 0 && r < N && c >= 0 && c < M);
	}
}
