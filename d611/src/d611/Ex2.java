package d611;

/*
ke2a14 ブイスアンフン
2025/6/11
問い2: 文字列に特定の語句が含まれているかどうかを調べる
*/

public class Ex2 {

	public static void main(String[] args) {
		// 元の文章
		String moji1 = "あるところにおじいさんがいました";

		// 探したい語句
		String target = "おじいさん";

		// indexOfで検索し、結果をindexに格納
		int index = moji1.indexOf(target);

		// 結果を出力
		if (index != -1) {
			System.out.println("「" + target + "」は含まれています。位置：" + index);
		} else {
			System.out.println("「" + target + "」は含まれていません。");
		}
	}
}
