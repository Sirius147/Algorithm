import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		Map<Integer, Integer> map = new HashMap<>();
		List<Integer> arr = new ArrayList<>();
		
		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			int key = Integer.parseInt(st.nextToken());
			if (key != 0) arr.add(key);
			if (map.get(key) == null) map.put(key, 1);
			else {
				int v = map.get(key);
				map.replace(key, v + 1);
			}
		}
		
		int answer = 0;
		if (map.get(0) != null) {
			if (map.get(0) >= 3) {
				answer += map.get(0);
				map.replace(0, 0);
			}
			for (Map.Entry<Integer, Integer> entry: map.entrySet()) {
				if (entry.getKey() != 0 && entry.getValue() >= 2) {
					answer += entry.getValue();
					entry.setValue(0);
				}
			}
		}
		
		for (int i = 0; i < arr.size(); i++) {
			for (int j = i + 1; j < arr.size(); j++) {
				int add = arr.get(i) + arr.get(j);
				if (map.get(add) == null || map.get(add) == 0) continue;
				else {
					answer += map.get(add);
					map.replace(add, 0);
				}
			}
		}

		
		
		System.out.println(answer);
	}

}