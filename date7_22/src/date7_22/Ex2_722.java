package date7_22;

/*
 * 2025-7-22
 * ラムダ式の練習
 * p132
 */
	//インターフェース：あいさつを定義
	interface Greeting {
		void sayhello();
	public class Ex2 {

	public static void main(String[] args) {
		// 日本の挨拶（日本語）
		Greeting jpn = () -> System.out.println("こんばんは");
		jpn.sayhello();

		// ミャンマーの挨拶（ミャンマー語）
		Greeting myanma = () -> System.out.println("Mingalaba"); // Mingalaba
		myanma.sayhello();

		// ネパールの挨拶（ネパール語）
		Greeting nepal = () -> System.out.println("Namaste"); // Namaste
		nepal.sayhello();
	}
}


}
