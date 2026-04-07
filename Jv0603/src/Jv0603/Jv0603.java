package Jv0603;

import java.util.HashSet;

/*
 * 2025-7-22
 * ブイスアンフン
 * 
 * プロジェクト[Jv0603]
------------------------------------------------------------------------------------------------------------------------
Jv0507 ならびに p.138 の List⑥－６から p.140 までを参考にして，引数にラムダ式を与えられた
forEach メソッドで p.111 の List⑤－７と同じ処理を達成するプロジェクトを作成しなさい。
但し，forEach メソッドを使用できるようにするため，String 型配列 months の要素は何らかの適切な
コレクションオブジェクトの要素として格納しておくものとする。
【実行結果】
┌────────
｜Feb
｜Apr
｜Jun
｜May
｜Jan
｜Mar
 */

public class Jv0603 {

	public static void main(String[] args) {
		System.out.println("プロジェクト[Jv0603]");

		// 1. 配列を作成（順番はp.111に従う）
		String[] months = {"Feb", "Apr", "Jun", "May", "Jan", "Mar"};

		// 2. HashSet に追加（順不同になる）
		HashSet<String> set = new HashSet<String>();
		for (int i = 0; i < months.length; i++) {
			set.add(months[i]);
		}

		System.out.println("────────");

		// 3. ラムダ式で各要素を出力（順不同）
		set.forEach(mon -> System.out.println(mon));
	}
}
