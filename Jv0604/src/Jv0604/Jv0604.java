package Jv0604;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

/*2025-7-23
 * ブイスアンフン
 * プロジェクト[Jv0604]
------------------------------------------------------------------------------------------------------------------------
Jv0603 ならびに p.138 の List⑥－６から p.140 までを参考にして，引数に Consumer<String>型の匿
名クラスオブジェクトを与えられた forEach メソッドで p.111 の List⑤－７と同じ処理を達成するプ
ロジェクトを作成しなさい。（抽象メソッド accept をオーバーライドすること）
但し，forEach メソッドを使用できるようにするため，String 型配列 months の要素は何らかの適切な
コレクションオブジェクトの要素として格納しておくものとする。
【実行結果】
Feb
Apr
Jun
May
Jan
Mar
 */
public class Jv0604 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("プロジェクト[Jv0604]");

		// 1. String[] 配列を作成
		String[] months = {"Feb", "Apr", "Jun", "May", "Jan", "Mar"};

		// 2. HashSet に追加（順不同になる点に注意）
		HashSet<String> monthSet = new HashSet<>();
		for (String m : months) {
			monthSet.add(m);
		}

		// 3. Consumer<String> の匿名クラスを使って forEach で出力
		monthSet.forEach(new Consumer<String>() {
			@Override
			public void accept(String s) {
				System.out.println(s);
			}
		});
	}

}
