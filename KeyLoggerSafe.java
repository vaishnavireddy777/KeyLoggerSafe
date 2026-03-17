import javax.swing.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class KeyLoggerSafe extends JFrame implements KeyListener {

    JTextArea textArea;

    public KeyLoggerSafe() {
        setTitle("Key Logger (Safe Version)");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        textArea.addKeyListener(this);

        add(new JScrollPane(textArea));
        setVisible(true);
    }

    // Save pressed key to file
    private void logKey(String key) {
        try {
            FileWriter fw = new FileWriter("keylog.txt", true);
            fw.write(key);
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        logKey(String.valueOf(c));
    }

    @Override
    public void keyPressed(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        new KeyLoggerSafe();
    }
}