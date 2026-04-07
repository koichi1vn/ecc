package bk2;
/*
ke2a14 ブイスアンフン
2025/6/17
問い1：
//配列の例外をわざと書く
 
//配列を3つ作る
 
//4番目に数字を入れる(例外発生させる
*/
public class ex1 {

	static void dosomething(){
		//System.out.println("dosomething関数実行");
		String[]name=new String[3];
		name[3]="Hello";
	}
	public static void main(String[] args) {
		try{
			dosomething();
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("例外をキャッチしました");
		}
 
	}
 

}
