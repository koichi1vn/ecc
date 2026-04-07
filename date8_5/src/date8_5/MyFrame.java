package date8_5;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
 
public class MyFrame extends JFrame implements ActionListener {
    public static void main(String[] args) {
        new MyFrame();
    }
 
    MyFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JButton button = new JButton("ボタン");
 
        // Gắn ActionListener
        button.addActionListener(this);
 
        getContentPane().add(button);
        setSize(300, 200);
        setVisible(true);
    }
 
    public void actionPerformed(ActionEvent ae) {
        System.out.println("ボタンを押された");
    }
}