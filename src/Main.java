import ui.MainFrame;

import javax.swing.*;
import java.awt.Color;

public class Main {
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    
                    // Customize Nimbus for a dark theme globally
                    UIManager.put("control", new Color(37, 37, 38));
                    UIManager.put("info", new Color(37, 37, 38));
                    UIManager.put("nimbusBase", new Color(18, 30, 49));
                    UIManager.put("nimbusFocus", new Color(0, 122, 204));
                    UIManager.put("nimbusLightBackground", new Color(30, 30, 30));
                    UIManager.put("nimbusSelectionBackground", new Color(0, 122, 204));
                    UIManager.put("text", new Color(212, 212, 212));
                    UIManager.put("TextArea.background", new Color(30, 30, 30));
                    UIManager.put("TextArea.foreground", new Color(212, 212, 212));
                    UIManager.put("ComboBox.background", new Color(45, 45, 48));
                    UIManager.put("ComboBox.foreground", new Color(212, 212, 212));
                    UIManager.put("Button.background", new Color(0, 122, 204));
                    UIManager.put("Button.foreground", Color.WHITE);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
