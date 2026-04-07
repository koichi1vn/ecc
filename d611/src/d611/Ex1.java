package d611;

/*
 ke2a14 ブイスアンフン
 2025/6/11
 問い1：文字列の名前を分割し、表示するプログラム
*/

public class Ex1 {

	public static void main(String[] args) {
		// カンマで区切られた名前の文字列
		String str = "田中,牧野,青山,フン,ナム,ミー";
		
		// 元の文字列を表示
		System.out.println("元の文字は：" + str);

		// splitメソッドで名前を配列に分割
		String[] name = str.split(",");

		// 最初の3つの名前を個別に表示
		System.out.println("No.1 " + name[0]);
		System.out.println("No.2 " + name[1]);
		System.out.println("No.3 " + name[2]);

		System.out.println("------------------");

		// 全ての名前をループで表示
		for (int i = 0; i < name.length; i++) {
			System.out.println("No." + (i + 1) + " " + name[i]);
		}
	}
}
