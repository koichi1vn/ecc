package Jv0508;

// プロジェクト名: Jv0508
// ファイル名: Jv0508.java
/*
 * date 2025-7-15
 * ブイスアンフン
 * Queue.offer()とStackを使用するバージョン
 */
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class Jv0508 {
    public static void main(String[] args) {
        System.out.println("Jv0508");
        
        // (1) 配列
        String[] strCaA = {"God", "blessed", "Abel", "but", "didn't", "Cain"};

        // (2) Queue: LinkedListを割り当て
        Queue<String> que = new LinkedList<>();

        // (3) Stack
        Stack<String> stk = new Stack<>();

        // 両方に順に追加
        for(String s : strCaA){
            que.offer(s);   // offerでキューに追加
            stk.push(s);    // pushでスタックに追加
        }

        // 出力
        System.out.println("*******************************************************");
        System.out.println("｜キューの出力＞");

        // キュー: 先頭から順に取り出し
        while(!que.isEmpty()){
            System.out.print(que.poll() + " ");
        }
        System.out.println();

        System.out.println("｜スタックの出力＞");

        // スタック: 先頭（上）から順に取り出し
        while(!stk.isEmpty()){
            System.out.print(stk.pop() + " ");
        }
        System.out.println();
    }
}
