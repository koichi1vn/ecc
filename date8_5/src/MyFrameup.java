

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
 
public class MyFrameup extends JFrame implements ActionListener {
    public static void main(String[] args) {
        new MyFrameup();
    }
 
    MyFrameup() {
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