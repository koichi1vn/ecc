package date7_16;

/*
 * date 2025-7-16
 * Inner
 */

// 外部クラス
class Outer {
    // プライベートメンバ変数
    private String messageString = "Outerクラス";

    // メソッド
    void doSomthing() {
        // メソッド内ローカルクラス
        class Inner {
            // メソッド
            void print() {
                System.out.println("innerクラスのメソッドを呼び出し");
                System.out.println(messageString);
            }
        }

        // ローカルクラスのインスタンスを生成
        Inner inner = new Inner();
        // メソッド呼び出し
        inner.print();

        System.out.println("doSomthing");
    }
}

// メインクラス
public class InnerClassExample {

    public static void main(String[] args) {
        // Outerクラスのインスタンスを生成
        Outer outer = new Outer();
        // doSomthing()メソッドを呼び出す
        outer.doSomthing();
    }
}
