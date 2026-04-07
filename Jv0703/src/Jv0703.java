/*
 * ke2a14
 * ブイ　スアン　フン
 * 2025/9/9
 * 
 */
import java.io.*;
public class Jv0703 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File file = new File("C:/2025kkEcJv-ke2a14/Jv0703.txt");//結果を保存される場所のファイル

        // try-with-resources で自動的に close される
        try (
        	//FileWriter fi = new FileWriter(file); //Jv0703.txt用
        	//BufferedWriter bw = new BufferedWriter(fi);//Jv0703.txt用
        	BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {//標準入力用
            for (int i = 0; i < 5; i++) {
                bw.write("[" + i + "]");
                bw.newLine();
            }
            //bw.close();
            System.out.println("保存された");
        } catch (IOException ioe) {
            System.out.println(ioe);
        }
	}

}
