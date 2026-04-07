package Jv0504;
/*
 *date 2025/7/8
 * ブイスアンフン
 * KE2A14
 * p.107 の List⑤－５を参考にして，ArrayList ではなく HashSet を使う Jv0504 を起動クラスとするプロジェクト
 */
import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;

public class Jv0504 {

    public static void main(String[] args) {
        // 月の英語名を配列で用意
        String[] mon = {
            "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        };

        // 配列の要素を表示
        for(int i=0; i<mon.length; i++) {
            System.out.print(mon[i] + " ");
        }
        System.out.println();

        // HashSetを生成してmonthsに割当
        HashSet<String> months = new HashSet<>();

        // Randomオブジェクトを生成
        Random rnd = new Random();

     // ランダムに1つ選んでHashSetに追加
        int randomNumber = rnd.nextInt(12); // 0～11
        months.add(mon[randomNumber]);
        
        System.out.println("生成する乱数:     " + randomNumber);
        System.out.println("乱数で選んだ月は　 "+mon[randomNumber]);
        System.out.println("HashSetの中は　  "+months);
        System.out.println("*********************");

        // ユーザに入力を促す
        System.out.println("月の英語名をどれか1つ，3文字で入力して下さい");

        // Scannerと入力用変数を準備
        Scanner sc = new Scanner(System.in);
        String str;

        // 無限ループ
        while (true) {
            // 入力を取得
            str = sc.nextLine();

            // 正解なら終了
            if (months.contains(str)) {
                System.out.println("あたり！");
                break;
            } else {
                System.out.println("はずれ！もう一回入力してください"); 
            }
        }
        sc.close();
    }
}
