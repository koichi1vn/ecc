package date7_29;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * date 2025/7/29
 * InputExample
 */
public class InputExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("あなたの名前は?");//コンソールに入出
		//標準入力
		InputStreamReader in = new InputStreamReader(System.in);
		BufferedReader reader =new BufferedReader(in);
		try {
			String name= reader.readLine();
			System.out.println("あなたの名前は"+name);
		}catch(IOException e) {
			System.out.println(e);
	    }
	}

}
