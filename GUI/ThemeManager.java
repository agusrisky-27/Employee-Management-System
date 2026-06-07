package GUI;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Java.conector;

public class ThemeManager {
    
    // Singleton pattern
    private static ThemeManager instance;
    private String currentTheme = "Terang";
    private String currentLanguage = "Indonesia";
    
    // Warna untuk tema Terang
    public static final Color LIGHT_BG = Color.WHITE;
    public static final Color LIGHT_PANEL = new Color(51, 255, 255);
    public static final Color LIGHT_PANEL2 = new Color(0, 255, 255);
    public static final Color LIGHT_PANEL3 = new Color(0, 204, 255);
    public static final Color LIGHT_TEXT = Color.BLACK;
    public static final Color LIGHT_INPUT = Color.WHITE;
    public static final Color LIGHT_BUTTON = new Color(204, 255, 255);
    
    // Warna untuk tema Gelap
    public static final Color DARK_BG = new Color(45, 45, 45);
    public static final Color DARK_PANEL = new Color(60, 60, 60);
    public static final Color DARK_PANEL2 = new Color(50, 50, 50);
    public static final Color DARK_PANEL3 = new Color(30, 30, 30);
    public static final Color DARK_TEXT = Color.WHITE;
    public static final Color DARK_INPUT = new Color(80, 80, 80);
    public static final Color DARK_BUTTON = new Color(70, 70, 70);
    
    private ThemeManager() {
        loadThemeFromDatabase();
    }
    
    public static ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }
    
    // Load tema dari database
    private void loadThemeFromDatabase() {
        try {
            Connection conn = conector.getConnection();
            String sql = "SELECT * FROM pengaturan_aplikasi WHERE id = 1";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                currentTheme = rs.getString("tema");
                currentLanguage = rs.getString("bahasa");
            }
            
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            System.out.println("Error loading theme: " + e.getMessage());
        }
    }
    
    // Set tema baru
    public void setTheme(String theme) {
        this.currentTheme = theme;
    }
    
    // Set bahasa baru
    public void setLanguage(String language) {
        this.currentLanguage = language;
    }
    
    // Get tema saat ini
    public String getCurrentTheme() {
        return currentTheme;
    }
    
    // Get bahasa saat ini
    public String getCurrentLanguage() {
        return currentLanguage;
    }
    
    // Cek apakah dark mode
    public boolean isDarkMode() {
        return currentTheme.equalsIgnoreCase("Gelap");
    }
    
    // Apply tema ke JFrame
    public void applyTheme(JFrame frame) {
        if (isDarkMode()) {
            applyDarkTheme(frame);
        } else {
            applyLightTheme(frame);
        }
    }
    
    // Apply tema terang
    private void applyLightTheme(JFrame frame) {
        frame.getContentPane().setBackground(LIGHT_BG);
        applyThemeToComponents(frame.getContentPane(), false);
    }
    
    // Apply tema gelap
    private void applyDarkTheme(JFrame frame) {
        frame.getContentPane().setBackground(DARK_BG);
        applyThemeToComponents(frame.getContentPane(), true);
    }
    
    // Apply tema ke semua komponen
    private void applyThemeToComponents(Container container, boolean isDark) {
        for (Component comp : container.getComponents()) {
            
            // Panel
            if (comp instanceof JPanel) {
                comp.setBackground(isDark ? DARK_PANEL : LIGHT_PANEL);
                applyThemeToComponents((Container) comp, isDark);
            }
            
            // Label
            else if (comp instanceof JLabel) {
                comp.setForeground(isDark ? DARK_TEXT : LIGHT_TEXT);
            }
            
            // TextField, PasswordField
            else if (comp instanceof JTextField || comp instanceof JPasswordField) {
                comp.setBackground(isDark ? DARK_INPUT : LIGHT_INPUT);
                comp.setForeground(isDark ? DARK_TEXT : LIGHT_TEXT);
            }
            
            // Button
            else if (comp instanceof JButton) {
                comp.setBackground(isDark ? DARK_BUTTON : LIGHT_BUTTON);
                comp.setForeground(isDark ? DARK_TEXT : LIGHT_TEXT);
            }
            
            // ComboBox
            else if (comp instanceof JComboBox) {
                comp.setBackground(isDark ? DARK_INPUT : LIGHT_INPUT);
                comp.setForeground(isDark ? DARK_TEXT : LIGHT_TEXT);
            }
            
            // Table
            else if (comp instanceof JTable) {
                JTable table = (JTable) comp;
                table.setBackground(isDark ? DARK_INPUT : LIGHT_INPUT);
                table.setForeground(isDark ? DARK_TEXT : LIGHT_TEXT);
                table.setGridColor(isDark ? DARK_TEXT : LIGHT_TEXT);
                table.getTableHeader().setBackground(isDark ? DARK_PANEL : LIGHT_PANEL);
                table.getTableHeader().setForeground(isDark ? DARK_TEXT : LIGHT_TEXT);
            }
            
            // ScrollPane
            else if (comp instanceof JScrollPane) {
                comp.setBackground(isDark ? DARK_INPUT : LIGHT_INPUT);
                applyThemeToComponents((Container) comp, isDark);
            }
        }
        
        container.repaint();
        container.revalidate();
    }
    
    // Get warna berdasarkan tema
    public Color getBackgroundColor() {
        return isDarkMode() ? DARK_BG : LIGHT_BG;
    }
    
    public Color getPanelColor() {
        return isDarkMode() ? DARK_PANEL : LIGHT_PANEL;
    }
    
    public Color getTextColor() {
        return isDarkMode() ? DARK_TEXT : LIGHT_TEXT;
    }
    
    public Color getInputColor() {
        return isDarkMode() ? DARK_INPUT : LIGHT_INPUT;
    }
    
    public Color getButtonColor() {
        return isDarkMode() ? DARK_BUTTON : LIGHT_BUTTON;
    }
}