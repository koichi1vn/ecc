/*
 * ke2a14
 * ブイ　スアン　フン
 * 2025/9/9
 * 
 */
import java.io.*;

public class Jv0702 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("数値を入力してください");
		//try-with-resources
		InputStreamReader in = new InputStreamReader(System.in); //標準入力用
        BufferedReader reader = new BufferedReader(in); //標準入力用
        
        try {
            //　標準入力から受け取った文字列をdouble型の数値に変換します
            String line = reader.readLine();
            double val = Double.parseDouble(line);
            System.out.println(line+"の平方根は " + Math.sqrt(val));//平方根の関数
            //reader.close();
        } catch (IOException ioe) {
            System.out.println(ioe);
        }
	}

}
