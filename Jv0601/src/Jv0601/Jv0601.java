package Jv0601;

import java.util.HashSet;

/*
 * 2025-7-22
 * ブイスアンフン
 * 
 * プロジェクト[Jv0601]
 * HashSetとラムダ式のforEachを使って、List⑤-6と同じ処理を行う
 */

public class Jv0601 {

	public static void main(String[] args) {
		System.out.println("プロジェクト[Jv0601]");
		
		// 1. HashSetを使って 'A', 'B', 'C', 'D' を追加する
		HashSet<String> set = new HashSet<String>();
		set.add("A");
		set.add("B");
		set.add("C");
		set.add("D");

		// 2. 拡張for文で表示（順不同）
		System.out.println("【拡張for文】");
		System.out.println("--------------------------");
		for (String s : set) {
			System.out.println(s);
		}
	

		// 3. ラムダ式でforEach表示（順不同）
		System.out.println("【ラムダ式 forEach】");
		System.out.println("---------------------------");
		set.forEach(s -> System.out.println(s));
		
	}
}
