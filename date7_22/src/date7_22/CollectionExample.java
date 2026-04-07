package date7_22;

import java.util.ArrayList;

/*
 * 2025/7/22
 * Collectionとラムダ式の練習
 */

// 座標を表すクラス
class Point {
	int x;
	int y;

	Point(int x, int y) {
		this.x = x;
		this.y = y;
	}

	// 座標情報を表示するメソッド
	void printInfo() {
		System.out.print("(" + this.x + "," + this.y + ") ");
	}
}

public class CollectionExample {

	public static void main(String[] args) {
		// 単体の点（確認用）
		Point point = new Point(3, 1);
		point.printInfo();

		// Pointのリストを作成
		ArrayList<Point> points = new ArrayList<Point>();
		points.add(new Point(0, 8));
		points.add(new Point(1, 2));
		points.add(new Point(3, 9));
		points.add(new Point(4, 7));

		// 通常のfor-eachでx, yを2倍にする（ただし値は変更されていない）
		for (Point p : points) {
			p.x = p.x * 2;
			p.y = p.y * 2;
		}

		System.out.println();
		System.out.println("************拡張フォ********************");

		// 情報を表示
		for (Point p : points) {
			p.printInfo();
		}

		System.out.println();
		System.out.println("*************ラムダ*******************");

		// ラムダ式でさらに2倍にする
		points.forEach(p -> {
			p.x *= 2;
			p.y *= 2;
		});

		// 結果表示
		for (Point p : points) {
			p.printInfo();
		}
	}
}
