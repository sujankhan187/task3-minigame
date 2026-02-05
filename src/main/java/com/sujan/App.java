package com.sujan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class App extends JFrame implements ActionListener {

    private JTextField input;
    private JLabel message;
    private JButton button;

    private int number;

    public App() {
        setTitle("Guess The Number Game");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        Random random = new Random();
        number = random.nextInt(100) + 1;

        JLabel title = new JLabel("Guess a number between 1 and 100");
        title.setFont(new Font("Arial", Font.BOLD, 16));

        input = new JTextField(10);

        button = new JButton("Check");
        button.addActionListener(this);

        message = new JLabel("Enter your guess!");

        add(title);
        add(input);
        add(button);
        add(message);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int guess = Integer.parseInt(input.getText());

            if (guess == number) {
                message.setText(" Correct! You won!");
            } else if (guess < number) {
                message.setText("Too Low!");
            } else {
                message.setText("Too High!");
            }

        } catch (Exception ex) {
            message.setText("Please enter a number!");
        }
    }

    public static void main(String[] args) {
        new App();
    }
}

