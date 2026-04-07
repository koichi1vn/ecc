package InnerClass2;

import java.security.PublicKey;

/*
 * date 2025-07-16
 * ブイスアンフン
 */

// インタフェース
interface SayHello {
    public void hello();
}

// 挨拶を呼ぶクラス
class Greeting {
    static void greeting(SayHello s) {
        s.hello();
    }
}

// mainクラス
public class InnerClassExample {
    public static void main(String[] args) {
        // メソッド内ローカルクラス
        class Person implements SayHello {
            // helloメソッド
            public void hello() {
                System.out.println("こんばんは"); // 日本語の挨拶
            }
        }
        
        // Personのインスタンスを生成
        Person person = new Person();
        
        // 挨拶を呼び出す
        Greeting.greeting(person);
        
        // 匿名クラス
        Greeting.greeting(new SayHello() {
            public void hello() {
                System.out.println("Xin chào　匿名"); // ベトナム語の挨拶
            }
        });
    }
}
