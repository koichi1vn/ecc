package date7_1;

// DataSetクラス
class DataSet {
    int x;
    int y;
}

// メインクラス
public class SimpleTest {
    public static void main(String[] args) {
        System.out.println("メモリーのFreeサイズ= " + Runtime.getRuntime().freeMemory());

        // DataSet型の配列を作成する
        DataSet[] data = new DataSet[1000];

        // 各要素を初期化する
        for (int i = 0; i < 1000; i++) {
            data[i] = new DataSet();

            // 100個ごとにメモリサイズを表示する
            if ((i + 1) % 100 == 0) {
                System.out.println((i + 1) + "個作成後のメモリーのFreeサイズ= " + Runtime.getRuntime().freeMemory());
            }
        }
    }
}
