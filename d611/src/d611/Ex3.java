package d611;
/*
ke2a14 ブイスアンフン
2025/6/11
問い3：学生は学校にいくべきですが、春休み中は学校に行かなくても大丈夫です。
「学」は何個ありますか？
charAtを使う
*/

public class Ex3 {

	public static void main(String[] args) {
		// 対象の文章
		String moji = "学生は学校にいくべきですが、春休み中は学校に行かなくても大丈夫です。";
		
		// 「学」の数を数えるための変数
		int count = 0;

		// 1文字ずつ調べる
		for (int i = 0; i < moji.length(); i++) {
			if (moji.charAt(i) == '学') {
				count++;
			}
		}

		// 結果を出力
		System.out.println("「学」は" + count + "個あります。");
	}
}
