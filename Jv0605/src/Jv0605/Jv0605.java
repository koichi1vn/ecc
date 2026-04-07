package Jv0605;

import java.util.ArrayList;

/*
 * 2025-7-23
 * ブイスアンフン
 * プロジェクト[Jv0605]
------------------------------------------------------------------------------------------------------------------------
p.141 を参考にして，Collections.sort メソッドではなく ArrayList クラスの sort メソッドにラムダ式
を与えることで p.119 の List⑤－10 と同じ処理を達成するプロジェクトを作成しなさい。
【実行結果】
(3,3)->6
(1,6)->7
(0,8)->8
(2,9)->11
 */

class Point {
	int x;
	int y;

	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	// 修正済み printInfo メソッド
	public void printInfo() {
		System.out.println("(" + this.x + "," + this.y + ")->" + (this.x + this.y));
	}
} // end of class

public class Jv0605 {

	public static void main(String[] args) {
		System.out.println("プロジェクト[Jv0605]");
		// arraylist 作成
		ArrayList<Point> points = new ArrayList<Point>();

		// add データを追加
		points.add(new Point(3, 3));
		points.add(new Point(1, 6));
		points.add(new Point(0, 8));
		points.add(new Point(2, 9));

		// sort - x+yの合計で昇順ソート
		points.sort((p1, p2) -> (p1.x + p1.y) - (p2.x + p2.y));

		// 表示
		for (Point p : points) {
			p.printInfo();
		}
	}
}
