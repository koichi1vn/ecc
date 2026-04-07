package date7_15;
/*
 * date 2025-7-15
 * sort
 */

import java.util.Arrays;

// Pointクラス：座標(x, y)を表す
class Point implements Comparable<Point> {
    int x; // x座標
    int y; // y座標

    // コンストラクタ
    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // ソートのルールを定義するメソッド
    // xが小さい順にソート、xが同じ場合はyが小さい順
    @Override
    public int compareTo(Point other) {
        if(this.x != other.x) {
            return this.x - other.x; // x昇順
        } else {
            return this.y - other.y; // y昇順
        }
    }

    // toString()：表示用
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

// メインクラス
public class SortExample {

    public static void main(String[] args) {
        // Pointオブジェクトの配列を作成
        Point[] points = {
            new Point(2, 5),
            new Point(1, 3),
            new Point(2, 2),
            new Point(1, 1),
            new Point(3, 4)
        };

        // 配列をソート
        Arrays.sort(points);

        // ソート結果を出力
        System.out.println("ソート結果:");
        for(Point p : points) {
            System.out.print(p + " ");
        }
    }
}
