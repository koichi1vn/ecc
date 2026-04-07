package defaultpackage;

import java.util.Scanner;

/*
ke2a14 ブイスアンフン
2025/6/11
問い1：
*/
public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("絶対値 ｌ-5ｌ　＝"+Math.abs(-5));
		System.out.println("2の平方根＝"+Math.sqrt(2));
		System.out.println("半径２の面積＝"+2*2*Math.PI);
		System.out.println("円周率＝　"+Math.PI);
		System.out.println("sin60 =　"+Math.sin(60*Math.PI/180));
		System.out.println("3の4乗　＝　"+Math.pow(3.0, 4.0));
		
		//max
		int a,b;
		Scanner sc=new Scanner(System.in);
		System.out.println("a>>>");
		a=sc.nextInt();
		System.out.println("b>>>");
		b=sc.nextInt();
		System.out.println(Math.max(a, b)+" のほうが大きい");
		
	}

}
