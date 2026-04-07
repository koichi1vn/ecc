package Jv0602;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Consumer;

/*
 * 2025-7-23
 * ブイスアンフン
 * 
 * プロジェクト[Jv0602]
------------------------------------------------------------------------------------------------------------------------
Jv0601 ならびに p.138 の List⑥－６から p.140 までを参考にして，引数に Consumer<String>型の匿
名クラスオブジェクトを与えられた forEach メソッドで p.109 の List⑤－６と同じ処理を達成するプ
ロジェクトを作成しなさい。（抽象メソッド accept をオーバーライドすること）
【実行結果】

｜A
｜B
｜C
｜D
 */

public class Jv0602 {

	public static void main(String[] args) {
		System.out.println("プロジェクト[Jv0602]");

		// 順序を保つため LinkedHashSet を使用
		Set<String> set = new LinkedHashSet<String>();
		set.add("A");
		set.add("B");
		set.add("C");
		set.add("D");

		// ----------- 拡張for文で表示 -----------
		System.out.println("【拡張for文で出力】");
		for (String s : set) {
			System.out.println(s);
		}

		// ----------- 匿名クラスを使った forEach -----------
		System.out.println("【匿名クラスで出力（forEach）】");
		System.out.println("....................");
		set.forEach(new Consumer<String>() {
			@Override
			public void accept(String s) {
				System.out.println(s);
			}
		});
	}
}
