import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatBotGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Simple ChatBot");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);

        JTextField inputField = new JTextField();
        JButton sendButton = new JButton("Send");

        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        frame.add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String userInput = inputField.getText().toLowerCase();
                chatArea.append("You: " + userInput + "\n");

                String response;

                if (userInput.contains("hello") || userInput.contains("hi")) {
                    response = "Hello! How can I help you?";
                }
                else if (userInput.contains("name")) {
                    response = "My name is SimpleBot.";
                }
                else if (userInput.contains("how are you")) {
                    response = "I am fine!";
                }
                else if (userInput.contains("bye")) {
                    response = "Goodbye!";
                }
                else {
                    response = "Sorry, I don't understand.";
                }

                chatArea.append("Bot: " + response + "\n\n");
                inputField.setText("");
            }
        });

        frame.setVisible(true);
    }
}
