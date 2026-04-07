package date6_18;
/*
ke2a14 ブイスアンフン
2025/6/18
問い1：
*/

public class review {

	public static void main(String[] args) {
		// 変数num1を2で初期化
		int num1 = 2;

		// 変数num2を3で初期化
		int num2 = 3;

		// 結果を格納する変数resultを宣言
		int result;

		try {
			// num1をnum2で割って、結果をresultに代入
			result = num1 / num2;

			// 結果を表示
			System.out.print(result);

		} catch (ArithmeticException e) {
			// 割り算の例外をキャッチ（例えば、0で割った場合）
			System.out.println("わけではない");

		} finally {
			// 例外の有無に関わらず必ず実行される
			System.out.println("必ず実行される");
		}
	}
}
