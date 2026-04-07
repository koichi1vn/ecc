/*
 * ke2a14
 * ブイ　スアン　フン
 * 2025/9/9
 * 
 */
import java.io.*;
public class Jv0704 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Jv0703で作成した Jv0703.txt ファイルを読み込む
        try (BufferedReader br = new BufferedReader(
        		new FileReader(new File("C:/2025kkEcJv-ke2a14/Jv0703.txt")))) {
            String s;
            // ファイルの内容を1行ずつ読み込む
            while ((s = br.readLine()) != null) {
                System.out.println(s);
            }
        } catch (IOException e) {
            System.out.println(e);
        }

	}

}
