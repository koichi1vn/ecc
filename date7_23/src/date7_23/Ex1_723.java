package date7_23;

import java.util.ArrayList;
import java.util.function.Consumer;

/*
 * 2025-7-23
 * ブイスアンフン
 * 
 * Pointオブジェクトのリスト操作（拡張for文 + ラムダ式 + 匿名クラス + ソート）
 */

class Point {
	int x;
	int y;

	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	// 座標を表示する
	void printinfo() {
		System.out.println("(" + this.x + "," + this.y + ")");
	}
}

public class Ex1 {

	public static void main(String[] args) {

		// Pointのリストを作成
		ArrayList<Point> pArrayList = new ArrayList<Point>();
		pArrayList.add(new Point(2, 1));
		pArrayList.add(new Point(3, 3));
		pArrayList.add(new Point(4, 1));
		pArrayList.add(new Point(2, 5));
		pArrayList.add(new Point(2, 3));

		// 拡張for文でxとyを2倍にする
		for (Point p : pArrayList) {
			p.x *= 2;
			p.y *= 2;
		}

		System.out.println("【拡張for文で出力】");
		for (Point point : pArrayList) {
			point.printinfo();
		}

		// ラムダ式でさらに2倍
		pArrayList.forEach(p -> {
			p.x *= 2;
			p.y *= 2;
		});

		System.out.println("【ラムダ式で出力（2倍）】");
		pArrayList.forEach(p -> p.printinfo());

		// Consumer 匿名クラスでさらに2倍
		pArrayList.forEach(new Consumer<Point>() {
			@Override
			public void accept(Point p) {
				p.x *= 2;
				p.y *= 2;
			}
		});

		System.out.println("【匿名クラスで出力（さらに2倍）】");
		pArrayList.forEach(p -> p.printinfo());

		// x+yの合計で昇順ソート
		System.out.println("【x + y の昇順でソート後出力】");
		pArrayList.sort((p1, p2) -> (p1.x + p1.y) - (p2.x + p2.y));

		pArrayList.forEach(p -> p.printinfo());
	}
}
