package Jv0505;
/* ブイスアンフン
 * 2025/07/09
  * p.107 の List⑤－５を参考に ArrayList ではなく HashSet を用いて作成した Jv0504 の改良プロジェ
クトとして，起動クラス名 Jv0505 の下記プロジェクトを作成しなさい。
・Jv0501 で使ったのと同じ String 型配列 mon を準備し，下記 12 個のデータで初期化する。
{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"}
・mon の要素を格納するため，HashSet<String>型オブジェクトを生成し，変数 months に割当ててお
く。
・Random 型オブジェクトを１つ生成して変数 rnd に割当てる。
・初期値 0 のカウンタ変数 i と String 型変数 str を準備する。
・以下の処理を，配列 mon の要素がすべて months の要素として格納されるまで繰り返す。
※変数 i の値が配列 mon の配列長未満である間，以下の処理を反復する。
・rnd が生成する乱数から 0 以上 11 以下の整数を作り，これを添字として配列 mon から文字列を１
つ取得し str に格納する。
・months の新しい要素として str を追加してみる。
・追加に成功したときは，カウンタ変数 i をインクリメントする。
・追加できなかったときは，「値"～"は既に格納済みです」という１行メッセージを出力する。
（「～」の位置には追加できなかった文字列を表示すること）
・配列 mon の要素がすべて months に格納されたら，「データがすべて格納されました」と標準出力し，
次の行で months も出力する
 */
import java.util.HashSet;
import java.util.Random;

public class Jv0505 {
    public static void main(String[] args) {
        // 【要件】String型配列 mon を用意し、12個の月を初期化する
    	System.out.println("Jv0505 です");
    	System.out.println("*********************");
        String[] mon = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
                        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        // 【要件】HashSet<String>型オブジェクトを作成し、変数 months に割り当てる
        HashSet<String> months = new HashSet<>();
        
        // 【要件】Random型オブジェクトを作成
        Random rnd = new Random();
     
        
        // 【要件】カウンタ変数を用意（追加成功の回数）
        int count = 0;

        // 【要件】monの要素がすべてmonthsに格納されるまで繰り返す
        while(months.size() < mon.length) {
            // 【要件】0以上11以下の乱数を生成
            int n = rnd.nextInt(12); // 0〜11
         // ★ ここで乱数を表示する
            System.out.println("生成した乱数 = " + n);
            // 【要件】monから文字列を取得し、変数 str に格納
            String str = mon[n];

            // 【要件】monthsに新しい要素として追加してみる
            if(months.add(str)) {
                // 【要件】追加成功したらカウントをインクリメント
                count++;
            } else {
                // 【要件】既に格納済みの場合、メッセージを出力
                System.out.println("値\"" + str + "\"は既に格納済みです");
            }
        }

        // 【要件】すべて格納されたらメッセージを出力
        System.out.println("*********************");
        System.out.println("データがすべて格納されました");

        // 【要件】monthsを出力
        System.out.println(months);
    }
}
