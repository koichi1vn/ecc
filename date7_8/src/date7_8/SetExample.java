package date7_8;

import java.util.HashSet;

public class SetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> set=new HashSet<String>();
		System.out.println(set.add("reading"));
		System.out.println(set.add("dancing"));
		System.out.println(set.add("cooking"));
		System.out.println(set.add("shopping"));
        //prohibited Duplication
		System.out.println("reading ="+set.add("reading"));
		System.out.println("running ="+set.add("runningg"));
		System.out.println("All Hobby="+set);
		//contain
		System.out.println("reading="+set.contains("reading"));
		System.out.println("gaming="+set.contains("gaming"));
	}

}
