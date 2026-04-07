package date7_2;

// HashMapクラスをインポートする
import java.util.HashMap;

public class MapExample {

    public static void main(String[] args) {
        // HashMapを作成する（キー：文字列、値：文字列）
        HashMap<String, String> map = new HashMap<String, String>();

        // 要素を追加する
        map.put("1", "プーさん");
        map.put("2", "パオーさん");
        map.put("3", "ミーさん");

        // キーの集合を表示する
        System.out.println(map.keySet());

        // 値の集合を表示する
        System.out.println(map.values());

        // エントリ（キーと値のペア）の集合を表示する
        System.out.println(map.entrySet());

        // キー "1" に対応する値を取得して表示する
        System.out.println(map.get("1"));
    }

}
