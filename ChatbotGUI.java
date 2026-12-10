

import javax.swing.*;
import java.awt.*;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    public ChatbotGUI() {

        setTitle("Java AI Chatbot");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 18));
        inputField.setEditable(true);

        // Buttons
        sendButton = new JButton("Send");
        clearButton = new JButton("Clear Chat");

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 5));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        // Add components
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Welcome message
        chatArea.setText(
                "JavaBot: Welcome to Java AI Chatbot!\n" +
                        "JavaBot: Type help to see my features.\n\n"
        );

        // Send button
        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        // Clear button
        clearButton.addActionListener(e -> {
            chatArea.setText(
                    "JavaBot: Chat cleared! How can I help you?\n\n"
            );
        });

        setVisible(true);

        SwingUtilities.invokeLater(() ->
                inputField.requestFocusInWindow()
        );
    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = Main.getResponse(message);

        chatArea.append("JavaBot: " + response + "\n\n");

        inputField.setText("");
        inputField.requestFocusInWindow();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(ChatbotGUI::new);

    }
}



