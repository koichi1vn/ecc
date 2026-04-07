package ExceptionEnsyusrc;

/*
ke2a14 ブイスアンフン
2025/6/18
問い1：

【要件】
・score[5] 配列を使う  
・a=4, bは0〜9の乱数  
・a/b の計算と score[b]=10 の代入  
・0除算と配列外アクセスの例外処理  
・最後に「プログラムを終了します」を表示
*/

public class Ensyu2 {

	public static void main(String[] args) {
		// score配列を5つの要素で初期化
		int[] score = new int[5];

		// aに4を代入
		int a = 4;

		// bに0〜9の乱数を代入
		int b = (int)(Math.random() * 10);

		// bの値を表示
		System.out.println("b=" + b);

		try {
			// aをbで割ってcに代入
			int c = a / b;

			// score配列のb番目に10を代入
			score[b] = 10;

		} catch (ArithmeticException e) {
			// 0で割ったときの処理
			System.out.println("0で割られました");
			System.out.println("msg=" + e.getMessage());

		} catch (ArrayIndexOutOfBoundsException e) {
			// 配列の範囲外にアクセスしたときの処理
			System.out.println("配列の境界値がオーバーしました");
			System.out.println("msg=" + e.getMessage());

		} finally {
			// 最後に必ず実行される処理
			System.out.println("プログラムを終了します");
		}
	}
}
