package ExceptionEnsyusrc;
/*
ke2a14 ブイスアンフン
2025/6/18
問い1：

file  data1
1234567
ASDFGHJ
!"#$%&'
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Ensyu1 {
    public static void main(String[] args) {
        // Scanner を準備（キーボード入力）
        Scanner sc = new Scanner(System.in);

        try {
            // ファイル名の入力
            System.out.print("ファイル名を入力してください：");
            String filename = sc.next();

            // ファイルを開く
            File file = new File(filename);
            Scanner fileScanner = new Scanner(file); // ファイル読み取り用

            // ファイルの中身を1行ずつ表示
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine(); // 1行読み込み
                System.out.println(line);             // 表示
            }

        } catch (FileNotFoundException e) {
            // ファイルが存在しない場合の処理
            System.out.println("ファイルが見つかりません");
            System.out.println(e.getMessage());

        } finally {
            // 絶対に実行される処理（closeなど）
            System.out.println("プログラムを終了します");
            sc.close(); // Scannerを必ず閉じる
        }
    }
}
