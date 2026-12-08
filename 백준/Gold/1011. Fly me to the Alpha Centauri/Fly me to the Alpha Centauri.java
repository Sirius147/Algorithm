import java.io.*;
import java.util.*;

public class Main {
	
	static int X;
	static int Y;
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int T = Integer.parseInt(st.nextToken());
		StringBuilder sb = new StringBuilder();
		
		for (int tc = 0; tc < T; tc++) {
			st = new StringTokenizer(br.readLine());
			X = Integer.parseInt(st.nextToken());
			Y = Integer.parseInt(st.nextToken());
			
			int gap = Y - X;
			/*
			 * top number를 1에서부터 늘리며 top num * 2를 gap에서 빼주기 뺄 때마다 최단경로 값 + 2
			 * gap이 현재 top number * 2 보다 작다면 top number로 나눠보기
			 * 몫이 1이고 나머지가 있으면 최단경로 + 2 나머지가 없으면 + 1
			 * 몫이 0이면 top number를 1씩 줄여가며 나누어서 확인하기, 몫이 0 나머지도 0이면 종료
			 */
			int answer = 0;
			int k = 1;
			while (gap - (k * 2) >= 0) {
				gap -= (k++ * 2);
				answer += 2;
			}
			while (k > 0 && gap > 0) {
				int r = gap / k;
				int b = gap % k;
				if (r == 1) {
					answer++;
					if (b > 0) {
						answer++;
					} break;
				}
				else k--;
			}
			
			if (tc != (T-1)) sb.append(answer).append("\n");
			else sb.append(answer);
		}
		System.out.println(sb);
	}
}
