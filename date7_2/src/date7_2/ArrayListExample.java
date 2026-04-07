package date7_2;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        // ArrayList<String>型の変数monthを作成する
        ArrayList<String> month = new ArrayList<>();

        // 月を追加する
        month.add("January");   // 1月
        month.add("February");  // 2月
        month.add("March");     // 3月
        month.add("April");     // 4月

        // 最初の月のリストを出力する
        System.out.println("Các tháng từ January đến April:");
        for (String m : month) {
            System.out.println(m);
        }

        // インデックス1の要素を削除する (Februaryを削除)
        month.remove(1);

        // 削除後の月のリストを出力する
        System.out.println("\nCác tháng sau khi xoá phần tử thứ 2 (February):");
        for (String m : month) {
            System.out.println(m);
        }
    }
}
