package Jv0503;

import java.util.HashMap;

public class Jv0503 {
	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		String [] mon= {"Jan","Feb","Mar",
				"Apr","May","Jun","Jul","Aug","Sep",
				"Oct","Nov","Dec"
		};
		//monの要素を先頭から,  
		//HashMap<Integer,String>型の変数monthsに
		//       Key     Value
		HashMap<Integer,String> map=new HashMap<Integer,String>();
		for(int i=0;i<mon.length;i++) {
			//put valueOf(int →Integer)
			//HasMapに値を挿入する(put)      
			map.put(Integer.valueOf(i+1),mon[i]);
		}
		//HashMapをすべてとりあえず出す（Debug）
		System.out.println("キーの値=値のリスト");
		System.out.println(map.entrySet());//key value
		System.out.println("キーのリスト");
		System.out.println(map.keySet());//key 
		System.out.println("値(Value)のリスト");
		System.out.println(map.values());//value
		/*すべてのvalue(値)を1つずつ出力する*/
		for(int i=1;i<=map.size();i++) {
			System.out.println(map.get(i));
			//System.out.println(map.get(Integer.valueOf(i)));
			
		}
	}
}
