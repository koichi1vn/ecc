package date7_22;

/*
 * 2025/7/22
 * ラムダ式の練習（関数型インタフェースの活用）
 */

interface SimpleInterface {
	// 1つの引数を取り、整数を返す関数型インタフェース
	public int doSomthing(int n);
}

public class Ex1 {

	// doSomthingの結果を出力するメソッド
	static void printout(SimpleInterface i) {
		System.out.print(i.doSomthing(2));
	}

	public static void main(String[] args) {
		// 通常の匿名クラスによる書き方（参考用）
		/*
		SimpleInterface si = new SimpleInterface() {
			@Override
			public int doSomthing(int n) {
				// 受け取った値を2乗して返す
				return n * n;
			}
		};
		*/

		// ラムダ式による書き方（簡潔）
		SimpleInterface si = (n) -> n * n;

		// 結果を出力（2の2乗=4）
		printout(si);
	}
}
