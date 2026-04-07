package date7_29;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/*
 * 日付: 2025/7/29
 * 名前: ブイスアンフン
 * 説明: 入力された数値を2倍して出力するプログラム
 */

public class InputExample2 {
    public static void main(String[] args) {
        try {
            // 入力準備
            InputStreamReader inputStreamReader = new InputStreamReader(System.in);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

            // ユーザーに入力を促す
            System.out.print("数値を入力してください: ");

            // 入力を読み込む
            String lineString = bufferedReader.readLine();

            // 文字列を数値に変換
            double val = Double.parseDouble(lineString);

            // 値を2倍にする
            double val2 = 2 * val;

            // 結果を出力
            System.out.println("結果: " + val2);

        } catch (NumberFormatException e) {
            // 数字以外が入力された場合の処理
            System.out.println("エラー: 数字を入力してください。");
        } catch (Exception e) {
            // その他のエラー処理
            System.out.println("予期しないエラー: " + e.getMessage());
        }
    }
}
