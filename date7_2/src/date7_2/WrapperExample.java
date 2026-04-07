package date7_2;

// ArrayListクラスをインポートする
import java.util.ArrayList;

public class WrapperExample {
    public static void main(String[] args) {
        // Double型のArrayListを作成する
        ArrayList<Double> dList = new ArrayList<Double>();

        // double型の変数を定義する
        double d12 = 1.2;

        // doubleをDoubleオブジェクトに変換する（ボクシング）
        Double dbl_12 = Double.valueOf(d12);

        // ArrayListに要素を追加する
        dList.add(dbl_12);

        // Integer型のArrayListを作成する
        ArrayList<Integer> inList = new ArrayList<Integer>();

        // 50をIntegerオブジェクトに変換して追加する
        inList.add(Integer.valueOf(50));

        // 結果を出力する
        System.out.println("dList: " + dList);
        
        System.out.println("inList: " + inList);
    }
}
