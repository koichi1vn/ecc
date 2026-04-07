package ExceptionEx1bk;
/*
ke2a14 ブイスアンフン
2025/6/17
問い1：
*/
public class Ex1 {
	 
	public static void main(String[] args) {

		// TODO 自動生成されたメソッド・スタブ

		//(190で割ったときの例外

		int a=4;

		int b=2;//b=0

		int c=a/b;

		System.out.println("c="+c);

		System.out.println("処理が正常に終了しました");

		//配列の境界エラー

		int [] scores=new int[100];

		for(int i=0;i<100;i++) {//i<=100はNG

			scores[i]=0;//初期化

		}

		//例外処理を加える

		//try catch

		try {//エラーを捕まえる範囲

			a=4;

			b=0;

			c=a/b;

			System.out.println("処理が正常に終了しました");

		}catch(ArithmeticException e) {

			System.out.println("例外をキャッチしました");

			System.out.println(e);//例外の内容

		}

		//-------------------------------------

		//(2) 配列の境界値エラーをtry catch書く

		//-------------------------------------

		try {

			for(int i=0;i<=100;i++) {

				scores[i]=0;

			}

		}

		catch(ArrayIndexOutOfBoundsException e){

			System.out.println("例外をキャッチしました");

			System.out.println(e);

		}

		finally {

			System.out.println("例外が発生しなくても必ず実行される");

		}
 
	}
 
}

 