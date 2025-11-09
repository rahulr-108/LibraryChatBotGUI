package chatbot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;
import java.applet.AudioClip;
import java.net.URL;
import java.util.Map;
import java.util.LinkedHashMap;

public class LibraryChatbotGUI extends JFrame implements ActionListener {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton searchButton, issueButton, returnButton, clearButton, exitButton;
    private Map<String, Boolean> libraryBooks;
    private Timer gradientTimer;
    private float hue = 0f;

    public LibraryChatbotGUI() {
        // ---------- FRAME ----------
        setTitle("💎 Smart Library Chatbot | Developed by Rahul R | Roll No: 2117240050108");
        setSize(820, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.BLACK);

        // ---------- HEADER ----------
        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(800, 80));
        JLabel title = new JLabel("🤖 Interactive Library Chatbot");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Animate header background
        gradientTimer = new Timer(50, e -> {
            hue += 0.01f;
            if (hue > 1) hue = 0;
            header.setBackground(Color.getHSBColor(hue, 0.6f, 1.0f));
        });
        gradientTimer.start();

        // ---------- CHAT AREA ----------
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        chatArea.setBackground(new Color(20, 20, 30));
        chatArea.setForeground(new Color(230, 230, 250));
        chatArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        chatArea.setText("📚 Welcome to the Interactive Library Chatbot!\nType a book name and choose an action below.\n\n");
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        // ---------- INPUT PANEL ----------
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBackground(new Color(10, 10, 20));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        inputField.setForeground(Color.WHITE);
        inputField.setBackground(new Color(40, 40, 60));
        inputField.setCaretColor(Color.WHITE);
        inputField.setBorder(BorderFactory.createLineBorder(new Color(100, 180, 255), 2, true));
        inputPanel.add(inputField, BorderLayout.CENTER);

        // ---------- BUTTON PANEL ----------
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 0));
        buttonPanel.setBackground(new Color(10, 10, 20));

        searchButton = createButton("🔍 Search");
        issueButton = createButton("📘 Issue");
        returnButton = createButton("🔁 Return");
        clearButton = createButton("🧹 Clear");
        exitButton = createButton("❌ Exit");

        buttonPanel.add(searchButton);
        buttonPanel.add(issueButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        inputPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(inputPanel, BorderLayout.SOUTH);

        // ---------- LIBRARY DATABASE ----------
        libraryBooks = new LinkedHashMap<>();
        libraryBooks.put("DBMS", true);
        libraryBooks.put("Data Structures", true);
        libraryBooks.put("Operating Systems", false);
        libraryBooks.put("AI", true);
        libraryBooks.put("Java", false);
        libraryBooks.put("Digital Logic", true);
        libraryBooks.put("Python", true);
        libraryBooks.put("VLSI Design", true);

        // ---------- ACTION LISTENERS ----------
        for (JButton b : new JButton[]{searchButton, issueButton, returnButton, clearButton, exitButton})
            b.addActionListener(this);

        setVisible(true);
    }

    // ---------- CREATE BUTTONS ----------
    private JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(58, 123, 213));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(new Color(100, 180, 255), 2, true));

        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(77, 150, 255));
                playSound("hover");
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(58, 123, 213));
            }
        });
        return b;
    }

    // ---------- SOUND EFFECTS ----------
    private void playSound(String type) {
        try {
            URL url = switch (type) {
                case "click" -> new URL("https://actions.google.com/sounds/v1/cartoon/wood_plank_flicks.ogg");
                case "success" -> new URL("https://actions.google.com/sounds/v1/cartoon/clang_and_wobble.ogg");
                case "error" -> new URL("https://actions.google.com/sounds/v1/cartoon/wood_hit.ogg");
                case "hover" -> new URL("https://actions.google.com/sounds/v1/cartoon/pop.ogg");
                default -> null;
            };
            if (url != null) {
                AudioClip clip = Applet.newAudioClip(url);
                clip.play();
            }
        } catch (Exception ignored) {}
    }

    // ---------- EVENT HANDLER ----------
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton src = (JButton) e.getSource();
        String input = inputField.getText().trim();
        playSound("click");

        if (src == clearButton) {
            chatArea.setText("🧹 Chat cleared! Start fresh below.\n\n");
            return;
        }
        if (src == exitButton) {
            chatArea.append("👋 Thanks for using the Chatbot! Goodbye 🎓\n");
            playSound("success");
            JOptionPane.showMessageDialog(this, "Goodbye 👋", "Library Chatbot", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
            return;
        }
        if (input.isEmpty()) {
            chatArea.append("⚠ Please enter a book name.\n\n");
            playSound("error");
            return;
        }

        if (src == searchButton) handleSearch(input);
        else if (src == issueButton) handleIssue(input);
        else if (src == returnButton) handleReturn(input);

        inputField.setText("");
    }

    // ---------- CHATBOT LOGIC ----------
    private void handleSearch(String book) {
        if (libraryBooks.containsKey(book)) {
            if (libraryBooks.get(book)) {
                chatArea.append("🔍 " + book + " → ✅ Available in Section A3\n\n");
                playSound("success");
            } else {
                chatArea.append("❌ " + book + " is currently issued.\n\n");
                playSound("error");
            }
        } else {
            chatArea.append("📕 Sorry, " + book + " not found in catalog.\n\n");
            playSound("error");
        }
    }

    private void handleIssue(String book) {
        if (libraryBooks.containsKey(book)) {
            if (libraryBooks.get(book)) {
                libraryBooks.put(book, false);
                chatArea.append("📘 " + book + " issued successfully ✅\n\n");
                playSound("success");
            } else {
                chatArea.append("⚠ " + book + " is already issued.\n\n");
                playSound("error");
            }
        } else {
            chatArea.append("🚫 " + book + " does not exist in library.\n\n");
            playSound("error");
        }
    }

    private void handleReturn(String book) {
        if (libraryBooks.containsKey(book)) {
            if (!libraryBooks.get(book)) {
                libraryBooks.put(book, true);
                chatArea.append("🔁 " + book + " returned successfully 📗\n\n");
                playSound("success");
            } else {
                chatArea.append("⚠ " + book + " was not issued.\n\n");
                playSound("error");
            }
        } else {
            chatArea.append("🚫 " + book + " is not from this library.\n\n");
            playSound("error");
        }
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(LibraryChatbotGUI::new);
    }
}