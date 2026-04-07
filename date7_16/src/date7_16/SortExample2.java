package date7_16;

import java.util.ArrayList;
import java.util.Collections;

/*
 * date 2025-7-16
 * Sort
 */

// クラス
class Point implements Comparable<Point> {
    int x;
    int y;

    // コンストラクタ
    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // 比較メソッド
    @Override
    public int compareTo(Point p) {
        // x+yの合計が小さい順に昇順ソート
        return (this.x + this.y) - (p.x + p.y);
        // または
        // return Integer.compare(this.x + this.y, p.x + p.y);
    }

    // 表示用
    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

public class SortExample {

    public static void main(String[] args) {
        // ArrayListを生成
        ArrayList<Point> pList = new ArrayList<Point>();

        // 要素を追加
        pList.add(new Point(5, 2)); // 合計7
        pList.add(new Point(3, 2)); // 合計5
        pList.add(new Point(4, 5)); // 合計9
        pList.add(new Point(0, 4)); // 合計4

        // ソート
        Collections.sort(pList);

        // 出力
        System.out.println("ソート結果（x+yの合計が小さい順）:");
        for (Point p : pList) {
            System.out.println(p);
        }
    }
}
