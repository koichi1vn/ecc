package date7_8;

import java.util.HashSet;
import java.util.Iterator;

public class IteratorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> set=new HashSet<String>();
		//Today write your thing you must do
		set.add("class");
		set.add("sleep");
		set.add("reading");
		set.add("eating");
		set.add("working");
		//すべて表示する。
		Iterator<String> it= set.iterator();
		//hastNext
		while(it.hasNext()) {
			String s=it.next();
			System.out.println("collection element="+s);
		}
		System.out.println("*******");
		for(String m:set) {
			System.out.println(m);
		}
	}

}
