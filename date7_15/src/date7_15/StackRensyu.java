package date7_15;

import java.util.LinkedList;

/*
 * date 2025/7/15
 * Stack
 *
 */
public class StackRensyu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String>linkedList=new LinkedList<String>();
		linkedList.push("りんご");
		linkedList.push("すいか");
		linkedList.push("メロン");
		System.out.println(linkedList);
		
		linkedList.pop();//メロンを抜き
		System.out.println(linkedList);
		//isEmplty check
		System.out.println("空であるか"+linkedList.isEmpty());
		linkedList.pop();
		linkedList.pop();
		System.out.println("空であるか"+linkedList.isEmpty());
		linkedList.push("バナナ");
		linkedList.push("パイナップル");
		linkedList.push("なし");
		
		while(!linkedList.isEmpty()) {
			System.out.println(linkedList);
			linkedList.pop();
		}
	}

}
