package ひらがな;
import java.util.Random;
public class ひらがな1 {
	    public static void main(String[] args) {
	        // Hiraganaの文字列
	        String hiragana = "あいうえおかきくけこ";
	        
	        // Randomクラスを使う
	        Random rand = new Random();
	        
	        // 0から文字列の長さ-1までのランダムなインデックスを取得
	        int index = rand.nextInt(hiragana.length());
	        
	        // 文字を取得
	        char randomChar = hiragana.charAt(index);
	        
	        // 結果を表示
	        System.out.println("ランダムなひらがな: " + randomChar);
	    }
	}
	