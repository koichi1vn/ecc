package date7_30;

// 必要なクラスをインポート

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DataBaseJava {
    public static void main(String[] args) {
        int num = 1; // カウント用の変数 

        // データベースのパスを指定

        String url = "jdbc:sqlite:c:/java/ECCkadai.java.db";

        try {
            // データベースに接続

            Connection conn = DriverManager.getConnection(url);

            if (conn != null) {
                // SQL文を実行するためのStatementを作成
      
                Statement stmt = conn.createStatement();

                // "seiton" テーブルからすべてのデータを取得
       
                ResultSet rs = stmt.executeQuery("SELECT * FROM seiton");

                // 各レコードを処理
   
                while (rs.next()) {
                    // 氏名カラムから名前を取得して出力
                
    
                    System.out.println("C" + num + " " + rs.getString("氏名"));
                    num++;
                }

            
                rs.close();
                stmt.close();
                conn.close();
            }

        } catch (SQLException e) {
            // エラーが発生した場合に表示
      
            System.out.println("エラー：" + e.getMessage());
        }

        // 最後にOKを出力
     
        System.out.print("OK");
    }
}
