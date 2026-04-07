package date7_15;

import java.util.LinkedList;
import java.util.Queue;



/*
 * date 2025/7/15
 * Queue
 * キュー先入先出 first in first out
 */
public class QueueRensyu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<String> queue = new LinkedList<String>();
		queue.offer("大阪");
		queue.offer("神戸");
		queue.offer("東京");
		queue.offer("京都");
		System.out.println(queue);
		
		queue.poll();
		System.out.println(queue);
		
		queue.poll();
		queue.poll();
		queue.poll();
		System.out.println(queue);
		
		queue.offer("滋賀");
		queue.offer("愛知");
		queue.offer("福島");
		System.out.println("空であるか"+queue.isEmpty());
		while(!queue.isEmpty()) {
			System.out.println(queue);
			queue.poll();
		}
		System.out.println("空であるか"+queue.isEmpty());
	}

}
