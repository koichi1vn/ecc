package date7_29;
/*
 * date 2025/7/29
 * FileWriteExampe
 */
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriteExampe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
	        File file = new File("test.txt");
	        FileWriter fw = new FileWriter(file);
	        BufferedWriter bw = new BufferedWriter(fw);

	        for (int i = 0; i < 5; i++) {
	            bw.write("行" + i + "：1行書き込み\n");
	        }

	        bw.close();
	    } catch (IOException e) {
	        System.out.println(e);
	    }

	    // ディレクトリの取得
	    String currentDir = System.getProperty("user.dir");
	    System.out.println("カレントディレクトリは: " + currentDir);
	    System.out.println("終了");
	}
	}