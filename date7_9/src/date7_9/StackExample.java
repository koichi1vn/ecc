package date7_9;

import java.util.LinkedList;

/*
 * ブイスアンフン
stack
LIFO
last in First Out
 * 日付　2025/7/9
 */
public class StackExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String>stackLinkedList=new LinkedList<String>();
		stackLinkedList.push("Java言語");
		stackLinkedList.push("C 言語");
		stackLinkedList.push("PHP言語");
		stackLinkedList.push("python言語");
		stackLinkedList.push("基本情報");
		System.out.println("本を重ねてコレクション⁂"+stackLinkedList);
		System.out.println("**************************************************************⁂");
		stackLinkedList.pop();
		System.out.println("本を重ねてコレクション⁂"+stackLinkedList);
		//グループ
		//isEmpty();
		// キューが空かどうか確認して、条件に応じて処理する
		System.out.println("===== while で取り出す =====");
        while (!stackLinkedList.isEmpty()) {
            // poll()で先頭を取り出す
            stackLinkedList.pop();
            
            // 残っているキューを表示
            System.out.println("残りのキュー: " + stackLinkedList);
        }

        // 全部取り出した後、再確認
        System.out.println("===== 取り出し完了 =====");
        System.out.println("キューは空ですか " + stackLinkedList.isEmpty());
		
	}

}
