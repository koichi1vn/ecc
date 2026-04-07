/*
 * ke2a14
 * ブイ　スアン　フン
 * 2025/9/8,9
 * 
 */
import java.io.*;

public class Jv0701 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("あなたのお名前は？");
		InputStreamReader isr=new InputStreamReader(System.in); //標準入力用
		BufferedReader br = new BufferedReader(isr);//標準入力用
		try(br){
			String name=br.readLine(); //入力されるユーザー名
			System.out.println("こんばんは。"+name+"さん");
			//br.close();
		}catch (IOException ioe) {
			// TODO: handle exception
		}
		}
		
	}
