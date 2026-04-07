package Jv0507;
/*date 2025-7-15
 *ブイスアンフン
 *プロジェクト[Jv0507]
------------------------------------------------------------------------------------------------------------------------
p.109 の List⑤－６と p.111 の List⑤－７を参考にして，List⑤－７と同じ処理を「イテレータ」で達成
するプロジェクトを作成しなさい。
但し，イテレータを使用できるようにするため，String 型配列 months の要素は何らかの適切なコレク
ションオブジェクトの要素として格納しておくものとする。
【実行結果】
┌────────
｜Feb
｜Apr
｜Jun
｜May
｜Jan
｜Mar
 * 
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class Jv0507 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // String型配列
		System.out.println("Jv0507");
        String[] months = {"Feb", "Apr", "Jun", "May", "Jan", "Mar"};

        // 配列をコレクション(hashSet)に格納
        HashSet<String> monthList = new HashSet<String>();

        for(String m : months){
            monthList.add(m);
        }
        System.out.println("HashSet: "+monthList);

        // イテレータを生成
        Iterator<String> it = monthList.iterator();

        // 出力
        
        while(it.hasNext()){
            System.out.println(">" + it.next());
        }
	}

}
