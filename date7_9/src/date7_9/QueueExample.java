package date7_9;

import java.util.LinkedList;
import java.util.Queue;

/*
 * date 2025/7/9
 * Queue
 * キュー先入先出 first in first out
 */
public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<String>();
        System.out.println("最初のキュー: " + queue);

        // データを追加
        queue.offer("one");
        queue.offer("two");
        queue.offer("three");
        queue.offer("four");
        queue.offer("five");
        System.out.println("データ追加後: " + queue);

        // キューから全ての要素を取り出す
        System.out.println("===== while で取り出す =====");
        while (!queue.isEmpty()) {
            // poll()で先頭を取り出す
            queue.poll();
            // 取り出した値を表示
           
            // 残っているキューを表示
            System.out.println("残りのキュー: " + queue);
        }

        // 全部取り出した後、再確認
        System.out.println("===== 取り出し完了 =====");
        System.out.println("キューは空ですか？ " + queue.isEmpty());
    }
}
