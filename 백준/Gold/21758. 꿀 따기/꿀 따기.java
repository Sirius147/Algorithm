import java.io.*;
import java.util.*;

public class Main {
	
	static int N;
	static int[] line;
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		
		line = new int[N];
		long left = 0, right = 0, mid = 0;
		long midMax = 0;
		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			line[i] = Integer.parseInt(st.nextToken());
			if (i == 0) left += line[i];
			else if (i == N - 1) right += line[i];
			else {
				left += line[i];
				right += line[i];
				mid += line[i];
				midMax = Math.max(midMax, line[i]);
			}
		}
		
		long maximum = 0;
		long cnt = 0;
		for (int i = 1; i < N-1; i++) {
			cnt += line[i];
			maximum = Math.max(maximum, right * 2 - line[i] - cnt);
		}
		cnt = 0;
		for (int i = N - 2; i > 0; i--) {
			cnt += line[i];
			maximum = Math.max(maximum, left * 2 - line[i] - cnt);
		}
		maximum = Math.max(maximum, mid + midMax);
		System.out.println(maximum);
	}
}
