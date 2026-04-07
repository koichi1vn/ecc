package date7_16;
/*
 * date 2025-7-16
 * interface インタフェース
 */

// インタフェース
interface SayHello {
    void hello();
}

// 日本語クラス
class Japanese implements SayHello {
    @Override
    public void hello() {
        System.out.println("こんばんは"); // 日本語
    }
}

// ベトナム語クラス
class Vietnamese implements SayHello {
    @Override
    public void hello() {
        System.out.println("Xin chào"); // ベトナム語
    }
}

// 中国語クラス
class Chinese implements SayHello {
    @Override
    public void hello() {
        System.out.println("你好"); // 中国語
    }
}

// Greetingクラス
class Greeting {
    // greetメソッド
    static void greet(SayHello s) {
        s.hello();
    }
}

// メインクラス
public class SimpleExample {

    public static void main(String[] args) {
        // インスタンスを作成
        Japanese jp = new Japanese();
        Vietnamese vn = new Vietnamese();
        Chinese cn = new Chinese();

        // 挨拶を呼び出す
        Greeting.greet(jp);
        Greeting.greet(vn);
        Greeting.greet(cn);
    }
}
