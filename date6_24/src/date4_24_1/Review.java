package date4_24_1;

import java.util.Scanner;

public class Review {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		try {
		// TODO 自動生成されたメソッド・スタブ
        //ユーザーに文字列を入力してください
		System.out.println("整数が含れる文字列を入力してください");
		String inputString=scanner.nextLine();
		//文字列から整数を抜き出す
		int extractNumber=Integer.parseInt(inputString);
		//2で割り結果を表示する
		double ans=extractNumber/2.0;
		System.out.println("2で割った結果="+ans);
	}catch(ArithmeticException e) {
		System.out.println("Error="+e.getMessage());
	}
	catch(NumberFormatException e) {
		System.out.println(e);
		System.out.println("Error="+e.getMessage());
	}
	finally {//必ず実行される
	      scanner.close();
	      System.out.println("処理は終わりました");
	}
	}

}
