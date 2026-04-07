package Jv0506;

import java.util.HashSet;
import java.util.Set;

/*
 * Jv0506
 * date 2025/7/9
 * ブイスアンフン
 * 
 * 問
 * プロジェクト[Jv0506]
------------------------------------------------------------------------------------------------------------------------
p.109 の List⑤－６と p.111 の List⑤－７を参考にして，List⑤－６と同じ処理を「拡張 for 文」で達成
するプロジェクトを作成しなさい。
【実行結果】
┌────────
｜A
｜B
｜C
｜D
 */
public class Jv0506 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// HashSetを作成
		HashSet<String> mojiHashSet = new HashSet<>();

        // データを追加
        mojiHashSet.add("A");
        mojiHashSet.add("B");
        mojiHashSet.add("C");
        mojiHashSet.add("D");

        // 出力開始
        System.out.println("Jv0506　です");
        System.out.println("HashSetの中のデータは");

        // 拡張for文で表示
        for (String m : mojiHashSet) {
            System.out.println(m);
        }
	}

}
