package date7_29;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/*
 * date 2025/7/29
 * FileReadExample - ファイルを読み込むプログラム
 */
public class FileReadExample {

	public static void main(String[] args) {
		try {
			// ファイルのパスを指定
			File file = new File("C:\\appDev_ke2a14\\date7_29\\test.txt");

			// ファイル読み取りのためのオブジェクト
			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);

			String s;
			while ((s = br.readLine()) != null) {
				System.out.println(s + " 読み込んだ");  // 読み込んだ行を表示
			}

			br.close(); // ファイルを閉じる
		} catch (IOException e) {
			System.out.println("エラー：" + e);
		}
	}
}
